"""Reconstitui os trios, confere os resumos por dificuldade e gera as tabelas do artigo."""
import csv
import json
import math
from collections import Counter
from pathlib import Path
from statistics import mean, median

RAIZ = Path(__file__).resolve().parents[1]
RESULTADOS = RAIZ / "resultados"
DESTINO = RAIZ / "tabelas"
MODELOS = ("codegemma_7b", "codellama_7b", "qwen2_5_coder_7b")
MEDIDAS = ("nom", "npm", "nos", "profundidade_max", "cyclo_media", "cyclo_max",
           "cognitiva_media", "cognitiva_max", "lcom_media")
NIVEIS = ("facil", "medio", "dificil")


def ler(caminho):
    with caminho.open(encoding="utf-8-sig", newline="") as entrada:
        return list(csv.DictReader(entrada))


def gravar(nome, linhas):
    with (DESTINO / nome).open("w", newline="", encoding="utf-8-sig") as saida:
        tabela = csv.DictWriter(saida, fieldnames=linhas[0].keys())
        tabela.writeheader()
        tabela.writerows(linhas)


def main():
    DESTINO.mkdir(exist_ok=True)
    programas = ler(RESULTADOS / "programas.csv")
    dados = {(r["id"], r["modelo"]): r for r in programas}
    assert len(dados) == len(programas) == 90
    resumos = ler(RESULTADOS / "resumo_pareado.csv")
    referencia = {(r["modelo"], r["dificuldade"], r["metrica"]): r for r in resumos}
    decisoes = {(r["id"], r["metrica"]): r["comparavel"] == "1"
                for r in ler(RESULTADOS / "pareamento.csv")}
    saida = []
    for metrica in MEDIDAS:
        for nivel in (*NIVEIS, "todos"):
            ids = sorted({r["id"] for r in programas if nivel == "todos" or r["dificuldade"] == nivel})
            retidos = []
            for id_prompt in ids:
                trio = [dados[id_prompt, m] for m in MODELOS]
                ok = all(r["estado"] == "valido" and r[metrica] != "" for r in trio)
                assert ok == decisoes[id_prompt, metrica]
                if ok:
                    retidos.append(id_prompt)
            for modelo in MODELOS:
                valores = [float(dados[i, modelo][metrica]) for i in retidos]
                media, mediana = mean(valores), median(valores)
                if nivel != "todos":
                    ref = referencia[modelo, nivel, metrica]
                    assert len(valores) == int(ref["prompts_comparaveis"])
                    assert math.isclose(media, float(ref["media"]), abs_tol=1e-10)
                    assert math.isclose(mediana, float(ref["mediana"]), abs_tol=1e-10)
                saida.append(dict(dificuldade=nivel, metrica=metrica, modelo=modelo,
                                  prompts=len(valores), media=media, mediana=mediana))
    gravar("comparacao.csv", saida)
    entradas = json.loads((RAIZ / "dados/inputs.json").read_text(encoding="utf-8-sig"))
    prompts = {r["id"]: r["texto"] for r in entradas}
    historico = ler(RAIZ / "geracao/outputs/resultados.csv")
    execucoes = {r["id_execucao"]: r for r in historico}
    indice = ler(RAIZ / "dados/corpus/indice_classes.csv")
    por_execucao = {}
    for row in indice:
        por_execucao.setdefault(row["id_execucao"], row)
    trilha = []
    for id_exec, row in sorted(por_execucao.items()):
        registro = execucoes[id_exec]
        id_prompt = registro["id_prompt"]
        modelo = row["modelo"]
        bruto = Path("geracao/outputs") / row["md_origem"]
        assert prompts[id_prompt] in (RAIZ / bruto).read_text(encoding="utf-8-sig")
        assert registro["arquivo_markdown"].replace("\\", "/") == row["md_origem"]
        trilha.append(dict(id=id_prompt, modelo=modelo, execucao=id_exec, resposta=bruto.as_posix(),
                           pasta_java=f"dados/corpus/{row['prompt']}/{modelo}",
                           estado=dados[id_prompt, modelo]["estado"]))
    assert len(trilha) == 90 and len({(r["id"], r["modelo"]) for r in trilha}) == 90
    gravar("rastreabilidade.csv", sorted(trilha, key=lambda r: (r["id"], r["modelo"])))
    print(f"{len(programas)} programas, {len(trilha)} execuções rastreadas.")
    print(dict(Counter(r["estado"] for r in programas)))


if __name__ == "__main__":
    main()

