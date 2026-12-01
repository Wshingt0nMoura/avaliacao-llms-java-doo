import csv
import hashlib
import json
import math
import statistics
import sys
from pathlib import Path
from collections import Counter, defaultdict
from zipfile import ZipFile

base = Path(sys.argv[1])
repeticao = Path(sys.argv[2])
zipfontes = Path(sys.argv[3])
def linhas(nome):
    with (base / (nome + ".csv")).open(encoding="utf-8-sig", newline="") as arquivo:
        return list(csv.DictReader(arquivo))

def igual(txt, valor):
    if valor is None:
        assert txt == "", txt
    else:
        assert math.isclose(float(txt), valor), (txt, valor)

a, t, m, p = [linhas(nome) for nome in ("arquivos", "tipos", "metodos", "programas")]
resumo, pareamento = linhas("resumo_pareado"), linhas("pareamento")
assert len({(item["id"], item["modelo"]) for item in p}) == len(p) == 90
assert len({(item["arquivo"], item["tipo_id"], item["posicao"]) for item in m}) == len(m)
assert len({(item["arquivo"], item["tipo_id"]) for item in t}) == len(t)
distrib = defaultdict(dict)
for d in linhas("nos_por_tipo"):
    distrib[d["arquivo"]][d["no"]] = int(d["quantidade"])
with ZipFile(zipfontes) as z:
    assert Counter(f for f in z.namelist() if f.lower().endswith(".java")) == Counter(x["arquivo"] for x in a)
    for arq in a:
        nome = arq["arquivo"]
        assert hashlib.sha256(z.read(nome)).hexdigest() == arq["sha256"]
        if not arq["ast"]:
            assert nome not in distrib and arq["estado"] == "falha"
            continue
        pilha = [(json.loads((base / arq["ast"]).read_text(encoding="utf-8")), 0)]
        h = Counter()
        profundidade = 0
        while pilha:
            item, d = pilha.pop()
            h[item["no"]] += 1
            assert item["inicio"] <= item["fim"]
            profundidade = max(profundidade, d)
            pilha.extend((f, d + 1) for f in item["filhos"])
        assert h == distrib[nome] and sum(h.values()) == int(arq["nos"]) and profundidade == int(arq["profundidade"])
for estado in p:
    def grupo(rows):
        return [r for r in rows if (r["id"], r["modelo"]) == (estado["id"], estado["modelo"])]
    mf, tf, af = grupo(m), grupo(t), grupo(a)
    assert {x["arquivo"] for x in af if x["ast"]} == set(json.loads(estado["arquivos_analisados"]))
    igual(estado["encontrados"], len(af))
    igual(estado["analisados"], sum(bool(x["ast"]) for x in af))
    igual(estado["nom"], sum(int(x["nom"]) for x in tf))
    igual(estado["npm"], sum(int(x["npm"]) for x in tf))
    igual(estado["tipos"], len(tf))
    igual(estado["metodos"], sum(x["declaracao"] == "metodo" for x in mf))
    for tipo in tf:
        do_tipo = [x for x in mf if (x["arquivo"], x["tipo_id"]) == (tipo["arquivo"], tipo["tipo_id"]) and x["declaracao"] == "metodo"]
        igual(tipo["nom"], len(do_tipo))
        igual(tipo["npm"], sum(x["visibilidade"] == "V_PUBLIC" for x in do_tipo))
        if tipo["lcom_estado"] == "ok":
            pp, qq = int(tipo["p"]), int(tipo["q"])
            assert pp + qq == math.comb(int(tipo["metodos_lcom"]), 2)
            igual(tipo["lcom"], max(pp - qq, 0))
    for k, rows in (("cyclo", mf), ("cognitiva", mf), ("lcom", tf)):
        vals = [int(r[k]) for r in rows if r[k] != ""]
        igual(estado[k + "_n"], len(vals))
        igual(estado[k + "_media"], statistics.mean(vals) if vals else None)
        igual(estado[k + "_max"], max(vals, default=None))
for r in resumo:
    k, d, modelo = r["metrica"], r["dificuldade"], r["modelo"]
    grupos = defaultdict(list)
    for obs in p:
        if obs["dificuldade"] == d: grupos[obs["id"]].append(obs)
    escolhidos = {i for i, g in grupos.items() if len(g) == 3 and all(x["estado"] == "valido" and x[k] != "" for x in g)}
    assert escolhidos == {x["id"] for x in pareamento if x["metrica"] == k and x["dificuldade"] == d and x["comparavel"] == "1"}
    valores = [float(x[k]) for i in escolhidos for x in grupos[i] if x["modelo"] == modelo]
    igual(r["prompts_comparaveis"], len(valores))
    igual(r["media"], statistics.mean(valores) if valores else None)
    igual(r["mediana"], statistics.median(valores) if valores else None)
def hash_tree(raiz):
    return {x.relative_to(raiz).as_posix(): hashlib.sha256(x.read_bytes()).digest() for x in raiz.rglob("*") if x.is_file()}
assert hash_tree(base) == hash_tree(repeticao)
print(f"Conferidos {len(a)} hashes, {len(distrib)} ASTs, {len(t)} tipos, {len(m)} operações e {len(p)} programas.")
print(f"Conferidos {len(resumo)} resumos e {len(pareamento)} decisões de pareamento. Duas execuções idênticas byte a byte.")

