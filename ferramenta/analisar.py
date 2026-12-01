"""Análise estática em lote para o experimento DOO. Python, biblioteca padrão."""
import argparse
import csv
import hashlib
import json
import os
import platform
import shutil
import statistics
import subprocess
import sys
import tempfile
from collections import Counter, defaultdict
from contextlib import contextmanager
from pathlib import Path

BASE = Path(__file__).resolve().parent
CFG = json.loads((BASE / "config.json").read_text(encoding="utf-8"))
JARS = json.loads((BASE / "dependencias.lock.json").read_text(encoding="utf-8"))
MODELOS = CFG["modelos"]
CHAVE = ["id", "titulo", "dificuldade", "modelo"]
FONTE = CHAVE + ["arquivo"]
MEDIDAS = ["encontrados", "tipos", "metodos", "construtores", "nom", "npm", "nos",
           "profundidade_max", "cyclo_media", "cyclo_max", "cognitiva_media",
           "cognitiva_max", "lcom_media", "lcom_max"]
INDICES = {"facil": range(1, 11), "medio": range(11, 21), "dificil": range(21, 31)}


def pasta_id(valor):
    return valor.lower().replace("-", "_")


def dump(obj):
    return json.dumps(obj, ensure_ascii=False, separators=(",", ":"))


def sha(path):
    return hashlib.sha256(path.read_bytes()).hexdigest()


def gravar_csv(pasta, nome, campos, linhas):
    with (pasta / (nome + ".csv")).open("w", encoding="utf-8-sig", newline="") as f:
        tabela = csv.DictWriter(f, fieldnames=campos)
        tabela.writeheader()
        tabela.writerows(linhas)


def catalogo(path, diagnosticar):
    objetos = json.loads(path.read_text(encoding="utf-8-sig"))
    if not isinstance(objetos, list):
        raise ValueError("A raiz de inputs.json deve ser um array.")
    registros = defaultdict(list)
    esperados = {f"prompt_{d}_{n:03d}" for d, numeros in INDICES.items() for n in numeros}
    for i, obj in enumerate(objetos):
        if not isinstance(obj, dict) or not isinstance(obj.get("id"), str):
            diagnosticar("metadado_invalido", f"Objeto {i + 1} sem ID textual")
            continue
        chave = pasta_id(obj["id"])
        if chave not in esperados:
            diagnosticar("id_inesperado", obj["id"])
        registros[chave].append(obj)

    for dificuldade, numeros in INDICES.items():
        for n in numeros:
            padrao = f"PROMPT-{dificuldade}-{n:03d}"
            itens = registros[pasta_id(padrao)]
            problema = ""
            if len(itens) != 1:
                problema = "id_ausente" if not itens else "id_duplicado"
                diagnosticar(problema, dump([obj["id"] for obj in itens]), id=padrao)
            obj = itens[0] if len(itens) == 1 else {}
            titulo = obj.get("titulo")
            if obj and (not isinstance(titulo, str) or not titulo.strip()):
                problema = "titulo_invalido"
                diagnosticar(problema, padrao, id=obj["id"])
            yield dict(id=obj.get("id", padrao), titulo=titulo if isinstance(titulo, str) else "",
                       dificuldade=dificuldade), problema


def subpastas(pasta, esperadas, diag, contexto):
    grupos = defaultdict(list)
    for child in sorted(pasta.iterdir()):
        if child.is_dir():
            chave = child.name.lower()
            grupos[chave].append(child)
            if chave not in esperadas:
                diag("pasta_inesperada", child.name, **contexto)
            elif child.name != chave:
                diag("caixa_divergente", child.name, **contexto)
        elif child.suffix.lower() == ".java":
            diag("java_fora_da_matriz", child.name, **contexto)
    return grupos


def fontes(pasta, root, diag, ctx, causas):
    arquivos, fragmentos = [], []

    def erro(exc):
        causas.add("inventario_incompleto")
        diag("inventario_incompleto", str(exc), **ctx)

    for pai, dirs, names in os.walk(pasta, onerror=erro):
        dirs.sort()
        for name in sorted(names):
            caminho = Path(pai, name)
            if name.lower().endswith(".java"):
                arquivos.append(caminho)
            elif name.lower() == "_fragmento_fora_de_classe.txt":
                fragmentos.append(caminho.relative_to(root).as_posix())
    return sorted(arquivos), sorted(fragmentos)


class Motor:
    def __init__(self, cp):
        self.cp = cp
        self.proc = None

    def analisar(self, path, rel):
        if self.proc is None or self.proc.poll() is not None:
            self.fechar()
            cmd = ["java", "-Dfile.encoding=UTF-8", "-Dorg.slf4j.simpleLogger.defaultLogLevel=error",
                   "-cp", self.cp, "Coletor", CFG["pmd"], CFG["java_fonte"]]
            self.proc = subprocess.Popen(cmd, stdin=subprocess.PIPE, stdout=subprocess.PIPE,
                                         encoding="utf-8")
        try:
            self.proc.stdin.write(dump(dict(path=str(path), rel=rel)) + "\n")
            self.proc.stdin.flush()
            linha = self.proc.stdout.readline()
        except (BrokenPipeError, OSError):
            linha = ""
        if not linha:
            self.fechar()
            return dict(ast=None, problemas=["Processo Java interrompido durante a análise"])
        return json.loads(linha)

    def fechar(self):
        if self.proc is not None:
            try:
                self.proc.stdin.close()
            except OSError:
                pass
            self.proc.wait()
            self.proc.stdout.close()
            self.proc = None


@contextmanager
def motor(pmd, temporarios):
    lib = pmd / "lib"
    for nome, esperado in JARS.items():
        if not (lib / nome).is_file() or sha(lib / nome) != esperado:
            raise ValueError(f"JAR ausente ou divergente: {lib / nome}. Use PMD {CFG['pmd']}.")
    with tempfile.TemporaryDirectory(dir=temporarios) as classes:
        cp_lib = os.pathsep.join(str(lib / nome) for nome in JARS)
        subprocess.run(["javac", "-proc:none", "--release", "17", "-encoding", "UTF-8", "-cp", cp_lib,
                        "-d", classes, str(BASE / "Coletor.java")], check=True)
        instancia = Motor(classes + os.pathsep + cp_lib)
        try:
            yield instancia
        finally:
            instancia.fechar()


def por_programa(ctx, arquivos, fragmentos, encontrados, analisados, tipos, metodos, causas):
    validos = [a for a in arquivos if a["ast"]]
    linha = dict(**ctx, estado="falha" if not validos else ("parcial" if causas else "valido"),
                 causas=dump(sorted(causas)), encontrados=encontrados, analisados=analisados,
                 fragmentos=dump(fragmentos), n_fragmentos=len(fragmentos),
                 arquivos_analisados=dump([a["arquivo"] for a in validos]))
    if validos:
        linha.update(tipos=len(tipos), metodos=sum(m["declaracao"] == "metodo" for m in metodos),
                     construtores=sum(m["declaracao"] != "metodo" for m in metodos),
                     nos=sum(a["nos"] for a in validos),
                     profundidade_max=max(a["profundidade"] for a in validos))
        for nome in ("nom", "npm"):
            linha[nome] = sum(t[nome] for t in tipos) if all(nome in t for t in tipos) else None
    for nome, entidades in [("cyclo", metodos), ("cognitiva", metodos), ("lcom", tipos)]:
        valores = [e[nome] for e in entidades if e.get(nome + "_estado") == "ok"]
        linha[nome + "_n"] = len(valores)
        linha[nome + "_media"] = statistics.mean(valores) if valores else None
        linha[nome + "_max"] = max(valores, default=None)
        if not validos:
            estado = "indisponivel"
        elif any(e.get(nome + "_estado") == "indisponivel" for e in entidades):
            estado = "parcial" if valores else "indisponivel"
        else:
            estado = "ok" if valores else "na"
        linha[nome + "_estado"] = estado
    elegibilidade_conhecida = validos and all("lcom_elegivel" in t for t in tipos)
    linha["lcom_classes_elegiveis"] = sum(t["lcom_elegivel"] for t in tipos) if elegibilidade_conhecida else None
    return linha


def resumir(programas):
    grupos = defaultdict(dict)
    for p in programas:
        grupos[p["dificuldade"], p["id"]][p["modelo"]] = p
    linhas, pares = [], []
    for dificuldade in INDICES:
        prompts = {id_: trio for (d, id_), trio in grupos.items() if d == dificuldade}
        for medida in MEDIDAS:
            comparaveis = []
            for id_, trio in prompts.items():
                motivos = {m: (p["estado"] if p["estado"] != "valido" else "sem_valor")
                           for m, p in trio.items() if p["estado"] != "valido" or p.get(medida) is None}
                if not motivos:
                    comparaveis.append(id_)
                pares.append(dict(id=id_, dificuldade=dificuldade, metrica=medida,
                                  comparavel=int(not motivos), exclusoes=dump(motivos)))
            for modelo in MODELOS:
                contagens = Counter(trio[modelo]["estado"] for trio in prompts.values())
                valores = [prompts[id_][modelo][medida] for id_ in comparaveis]
                linhas.append(dict(modelo=modelo, dificuldade=dificuldade, metrica=medida,
                                   validos=contagens["valido"], parciais=contagens["parcial"],
                                   falhas=contagens["falha"], prompts_comparaveis=len(valores),
                                   media=statistics.mean(valores) if valores else None,
                                   mediana=statistics.median(valores) if valores else None))
    return linhas, pares


def executar(root, metadata, saida, pmd):
    diagnosticos, arquivos, tipos, metodos, programas, distribuicoes = [], [], [], [], [], []

    def diag(codigo, detalhe, **contexto):
        diagnosticos.append(dict(codigo=codigo, detalhe=detalhe, **contexto))

    prompts = list(catalogo(metadata, diag))
    pastas = subpastas(root, {pasta_id(p["id"]) for p, _ in prompts}, diag, {})
    with motor(pmd, saida) as coletor:
        for meta, problema in prompts:
            chave = pasta_id(meta["id"])
            candidatas = pastas.get(chave, [])
            base_problema = problema
            modelos = {}
            if len(candidatas) == 1:
                try:
                    modelos = subpastas(candidatas[0], MODELOS, diag, {"id": meta["id"]})
                except OSError as ex:
                    base_problema = "pasta_ilegivel"
                    diag(base_problema, str(ex), id=meta["id"])
            else:
                base_problema = "prompt_ausente" if not candidatas else "prompt_duplicado"
                diag(base_problema, chave, id=meta["id"])
            for modelo in MODELOS:
                ctx = dict(**meta, modelo=modelo)
                causas = {base_problema} if base_problema else set()
                paths, fragmentos, af, tf, mf = [], [], [], [], []
                candidatos = modelos.get(modelo, [])
                if len(candidatos) == 1:
                    paths, fragmentos = fontes(candidatos[0], root, diag, ctx, causas)
                    if not paths:
                        causas.add("sem_java")
                        diag("sem_java", str(candidatos[0].relative_to(root)), **ctx)
                else:
                    codigo = "modelo_ausente" if not candidatos else "modelo_duplicado"
                    causas.add(codigo)
                    diag(codigo, chave + "/" + modelo, **ctx)
                if fragmentos:
                    causas.add("fragmento_externo")
                    diag("fragmento_externo", dump(fragmentos), **ctx)
                hashes = {}
                for path in paths:
                    rel = path.relative_to(root).as_posix()
                    arq = dict(**ctx, arquivo=rel)
                    try:
                        digest = sha(path)
                        resultado = coletor.analisar(path, rel)
                    except OSError as exc:
                        digest = None
                        resultado = dict(ast=None, problemas=[str(exc)])
                    if digest and digest in hashes:
                        causas.add("fonte_duplicada")
                        diag("fonte_duplicada", hashes[digest], **arq)
                    hashes[digest] = rel
                    ok = resultado["ast"] is not None
                    estado = "falha" if not ok else ("parcial" if resultado["problemas"] else "ok")
                    ast = "ast/" + rel + ".json" if ok else ""
                    if ok:
                        dest = saida / ast
                        dest.parent.mkdir(parents=True, exist_ok=True)
                        arvore = json.dumps(resultado["ast"], ensure_ascii=False, sort_keys=True,
                                            separators=(",", ":"))
                        dest.write_text(arvore, encoding="utf-8")
                        tf.extend(dict(**arq, **t) for t in resultado["tipos"])
                        mf.extend(dict(**arq, **m) for m in resultado["metodos"])
                        distribuicoes.extend(dict(**arq, no=k, quantidade=v)
                                             for k, v in resultado["distribuicao"].items())
                    if estado != "ok":
                        codigo = "arquivo_falhou" if not ok else "metrica_indisponivel"
                        causas.add(codigo)
                        for detalhe in resultado["problemas"]:
                            diag(codigo, detalhe, **arq)
                    af.append(dict(**arq, sha256=digest, estado=estado, ast=ast,
                                   nos=resultado.get("nos") if ok else None,
                                   profundidade=resultado.get("profundidade") if ok else None))
                nomes = Counter(t["nome_binario"] for t in tf if t.get("nome_binario"))
                for nome, n in nomes.items():
                    if n > 1:
                        causas.add("tipo_duplicado")
                        diag("tipo_duplicado", f"{nome} ({n})", **ctx)
                programas.append(por_programa(ctx, af, fragmentos, len(paths), sum(bool(a["ast"]) for a in af),
                                               tf, mf, causas))
                arquivos.extend(af)
                tipos.extend(tf)
                metodos.extend(mf)
    if len(arquivos) != CFG["arquivos_esperados"]:
        diag("total_java_divergente", f'{len(arquivos)} na matriz, expectativa {CFG["arquivos_esperados"]}')
    resumo, pares = resumir(programas)
    gravar_csv(saida, "arquivos", FONTE + ["sha256", "estado", "ast", "nos", "profundidade"], arquivos)
    gravar_csv(saida, "nos_por_tipo", FONTE + ["no", "quantidade"], distribuicoes)
    gravar_csv(saida, "tipos", FONTE + ["tipo_id", "nome_binario", "posicao", "especie", "nom", "npm",
               "campos_instancia", "metodos_lcom", "lcom_elegivel", "p", "q", "lcom", "lcom_estado"], tipos)
    gravar_csv(saida, "metodos", FONTE + ["tipo_id", "posicao", "assinatura", "declaracao", "visibilidade",
               "cyclo", "cyclo_estado", "cognitiva", "cognitiva_estado"], metodos)
    campos = CHAVE + ["estado", "causas", "encontrados", "analisados", "n_fragmentos", "fragmentos",
                      "arquivos_analisados", "tipos", "metodos", "construtores", "nom", "npm", "nos",
                      "profundidade_max", "lcom_classes_elegiveis"]
    campos += [nome + "_" + sufixo for nome in ("cyclo", "cognitiva", "lcom")
               for sufixo in ("n", "media", "max", "estado")]
    gravar_csv(saida, "programas", campos, programas)
    gravar_csv(saida, "resumo_pareado", list(resumo[0]), resumo)
    gravar_csv(saida, "pareamento", list(pares[0]), pares)
    gravar_csv(saida, "diagnosticos", FONTE + ["codigo", "detalhe"], diagnosticos)
    contagens = dict(programas=len(programas), estados=dict(Counter(p["estado"] for p in programas)),
                     arquivos=len(arquivos), analisados=sum(bool(a["ast"]) for a in arquivos),
                     tipos=len(tipos), metodos=sum(m["declaracao"] == "metodo" for m in metodos),
                     operacoes=len(metodos), fragmentos=sum(p["n_fragmentos"] for p in programas))
    versao = subprocess.run(["java", "-version"], capture_output=True, text=True, check=True)
    manifesto = dict(**CFG, python=platform.python_version(), runtime_java=(versao.stderr or versao.stdout).strip(),
                     inputs_sha256=sha(metadata), totais=contagens,
                     jars=JARS)
    (saida / "execucao.json").write_text(json.dumps(manifesto, ensure_ascii=False, indent=2), encoding="utf-8")
    return contagens


def main():
    cli = argparse.ArgumentParser(description=__doc__)
    for nome in ("corpus", "inputs", "saida", "pmd"):
        cli.add_argument("--" + nome, type=Path, required=True)
    args = cli.parse_args()
    root, meta, out, pmd = (getattr(args, k).resolve() for k in ("corpus", "inputs", "saida", "pmd"))
    if not root.is_dir() or not meta.is_file():
        cli.error("Informe a pasta que contém os prompts e um inputs.json existente.")
    if out.is_relative_to(root) or out.exists():
        cli.error("Use uma pasta de saída nova, fora do corpus.")
    out.parent.mkdir(parents=True, exist_ok=True)
    # Só publica o conjunto de tabelas depois que todas as saídas foram gravadas.
    temp = Path(tempfile.mkdtemp(prefix=".analise-", dir=out.parent))
    try:
        totais = executar(root, meta, temp, pmd)
        temp.rename(out)
    finally:
        if temp.exists():
            shutil.rmtree(temp)
    print(dump(totais))


if __name__ == "__main__":
    try:
        main()
    except (ValueError, OSError, subprocess.CalledProcessError) as erro:
        sys.exit(f"Erro: {erro}")

