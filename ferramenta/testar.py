"""Ensaio de ponta a ponta com um corpus controlado. Uso: python testar.py --pmd PASTA"""
import argparse
import csv
import json
import subprocess
import sys
import tempfile
import unittest
from collections import Counter
from pathlib import Path

from analisar import BASE, MODELOS, pasta_id, resumir

FONTE = """
package teste;
class Compartilha {
    private int x;
    Compartilha() {}
    public int ler() { return x; }
    private int ler(int x) { return this.x + x; }
    class Interior { int ler() { return x; } }
}
class Separada {
    private int x, y;
    int a() { return x; }
    int b() { return y; }
}
class Mista {
    int x, y;
    int a() { return x; }
    int b() { return x; }
    int c() { return y; }
}
class Sombra {
    int x;
    int a(int x) { class Local { int ler() { return Sombra.this.x; } } return x; }
    int b() { return x; }
}
interface Contrato {
    void executar();
    private void auxiliar() {}
    default void pronto() { auxiliar(); }
}
class Fluxo {
    int simples(int x) { if (x > 0) { if (x < 4) return 1; } return 0; }
    int soma(int... itens) { return itens.length; }
}
class Unico { int x; int ler() { return x; } }
record Coordenada(int x, int y) {}
"""


def tabela(raiz, nome):
    with (raiz / (nome + ".csv")).open(encoding="utf-8-sig", newline="") as f:
        return list(csv.DictReader(f))


class Ensaio(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.temp = tempfile.TemporaryDirectory(dir=Path.cwd())
        cls.addClassCleanup(cls.temp.cleanup)
        raiz = Path(cls.temp.name)
        corpus = raiz / "corpus"
        facil = corpus / "prompt_facil_001"
        for m in MODELOS:
            (facil / m / "sub").mkdir(parents=True)
            (facil / m / "sub" / "Bom.java").write_text(FONTE, encoding="utf-8")
        (facil / MODELOS[0] / "A.java").write_text("class Quebrada {", encoding="utf-8")
        (facil / MODELOS[0] / "B.java").write_bytes(bytes([255, 254, 255]))
        (facil / MODELOS[1] / "_fragmento_fora_de_classe.txt").write_text("}", encoding="utf-8")
        inputs = raiz / "entradas.json"
        prompts = [dict(id="PROMPT-facil-001", titulo="Ação", texto="dado"),
                   dict(id="PROMPT-facil-002", titulo="x"), dict(id="prompt-FACIL-002", titulo="y")]
        inputs.write_text(json.dumps(prompts), encoding="utf-8")
        cls.saida = raiz / "resultados"
        subprocess.run([sys.executable, "-B", str(BASE / "analisar.py"), "--pmd", str(PMD),
                        "--corpus", str(corpus), "--inputs", str(inputs), "--saida", str(cls.saida)],
                       check=True, capture_output=True)

    def test_matriz(self):
        self.assertEqual(pasta_id("PROMPT-facil-001"), "prompt_facil_001")
        linhas = tabela(self.saida, "programas")
        self.assertEqual(len(linhas), 90)
        self.assertEqual(len({(p["id"], p["modelo"]) for p in linhas}), 90)
        self.assertEqual([p["estado"] for p in linhas[:3]], ["parcial", "parcial", "valido"])
        self.assertEqual(linhas[0]["titulo"], "Ação")
        self.assertEqual((linhas[0]["encontrados"], linhas[0]["analisados"]), ("3", "1"))
        self.assertEqual(linhas[1]["n_fragmentos"], "1")
        self.assertTrue(all(p["estado"] == "falha" and p["nom"] == "" for p in linhas[3:]))
        codigos = {d["codigo"] for d in tabela(self.saida, "diagnosticos")}
        self.assertTrue({"id_ausente", "id_duplicado", "arquivo_falhou"} <= codigos)

    def test_tipos_e_lcom(self):
        tipos = {t["nome_binario"].split(".")[-1]: t for t in tabela(self.saida, "tipos")}
        for nome, nom, npm in [("Compartilha", "2", "1"), ("Contrato", "3", "2"),
                                ("Compartilha$Interior", "1", "0")]:
            self.assertEqual((tipos[nome]["nom"], tipos[nome]["npm"]), (nom, npm))
        for nome, valores in [("Compartilha", ("0", "1", "0")), ("Separada", ("1", "0", "1")),
                               ("Mista", ("2", "1", "1")), ("Sombra", ("1", "0", "1"))]:
            self.assertEqual(tuple(tipos[nome][k] for k in ("p", "q", "lcom")), valores)
        self.assertEqual(tipos["Fluxo"]["lcom_estado"], "na_sem_campos")
        self.assertEqual(tipos["Unico"]["lcom_estado"], "na_poucos_metodos")
        self.assertEqual(tipos["Coordenada"]["nom"], "0")

    def test_operacoes(self):
        ops = {m["assinatura"]: m for m in tabela(self.saida, "metodos")}
        for assinatura, cyclo, cog in [("ler(int)", "1", "0"), ("Compartilha()", "1", "0"),
                                       ("simples(int)", "3", "3"), ("soma(int...)", "1", "0")]:
            self.assertEqual((ops[assinatura]["cyclo"], ops[assinatura]["cognitiva"]), (cyclo, cog))
        self.assertEqual(ops["executar()"]["cyclo_estado"], "na_sem_corpo")
        self.assertEqual(ops["executar()"]["cyclo"], "")

    def test_arvores(self):
        distrib = tabela(self.saida, "nos_por_tipo")
        for a in tabela(self.saida, "arquivos"):
            if a["estado"] == "falha":
                self.assertEqual(a["ast"], "")
                continue
            raiz = json.loads((self.saida / a["ast"]).read_text(encoding="utf-8"))
            self.assertEqual(raiz["no"], "CompilationUnit")
            pilha = [(raiz, 0)]
            hist = Counter()
            profundidade = 0
            while pilha:
                no, nivel = pilha.pop()
                hist[no["no"]] += 1
                profundidade = max(nivel, profundidade)
                self.assertLessEqual(no["inicio"], no["fim"])
                pilha.extend((f, nivel + 1) for f in no["filhos"])
            self.assertEqual(hist, {d["no"]: int(d["quantidade"]) for d in distrib if d["arquivo"] == a["arquivo"]})
            self.assertEqual((sum(hist.values()), profundidade), (int(a["nos"]), int(a["profundidade"])))

    def test_pareamento(self):
        # Nove programas, dois trios completos. O terceiro perde uma observação.
        programas = [dict(id=str(n), dificuldade="facil", modelo=m, estado="valido",
                          cyclo_media=valor + i, cyclo_n=denom)
                     for n, (valor, denom) in enumerate([(1, 3), (9, 27), (100, 1)])
                     for i, m in enumerate(MODELOS)]
        programas[-1]["estado"] = "parcial"
        resumo, _ = resumir(programas)
        for i, m in enumerate(MODELOS):
            linha = next(r for r in resumo if r["modelo"] == m and r["dificuldade"] == "facil"
                         and r["metrica"] == "cyclo_media")
            self.assertEqual(linha["prompts_comparaveis"], 2)
            self.assertEqual((linha["media"], linha["mediana"]), (5 + i, 5 + i))


if __name__ == "__main__":
    cli = argparse.ArgumentParser(description=__doc__)
    cli.add_argument("--pmd", required=True, type=Path)
    PMD = cli.parse_args().pmd.resolve()
    unittest.main(argv=[sys.argv[0]], verbosity=2)

