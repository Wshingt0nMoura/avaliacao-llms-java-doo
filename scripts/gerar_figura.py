"""Gera a figura de complexidade a partir da tabela verificada. Requer reportlab."""
from pathlib import Path
import csv
from reportlab.pdfgen.canvas import Canvas
from reportlab.lib.colors import HexColor

repo = Path(__file__).resolve().parents[1]
with (repo / "tabelas/comparacao.csv").open(encoding="utf-8-sig", newline="") as f:
    valores = {(r["dificuldade"], r["metrica"], r["modelo"]): float(r["media"]) for r in csv.DictReader(f)}
alvo = repo / "relatorio/complexidade.pdf"
c = Canvas(str(alvo), pagesize=(452, 186), invariant=1)
c.setTitle("Complexidade média por operação segundo a dificuldade")
modelos = [("codegemma_7b", "CodeGemma", "#377078"), ("codellama_7b", "Code Llama", "#93511f"),
           ("qwen2_5_coder_7b", "Qwen", "#4c477d")]
for i, (_, nome, cor) in enumerate(modelos):
    x = 110 + 89*i
    c.setFillColor(HexColor(cor))
    c.rect(x, 172, 7, 7, fill=1, stroke=0)
    c.setFillColor(HexColor("#202020"))
    c.setFont("Helvetica", 9)
    c.drawString(x + 11, 172, nome)
for x, metrica, titulo, limite in [(38, "cyclo_media", "Ciclomática", 2), (270, "cognitiva_media", "Cognitiva", 0.6)]:
    c.setFont("Helvetica-Bold", 11)
    c.drawString(x, 149, titulo)
    for j, (nivel, rotulo) in enumerate([("facil","Fácil"),("medio","Médio"),("dificil","Difícil")]):
        y = 127 - 40*j
        c.setFont("Helvetica", 8)
        c.setFillColor(HexColor("#202020"))
        c.drawRightString(x-4, y-6, rotulo)
        for k, (modelo, _, cor) in enumerate(modelos):
            v = valores[nivel, metrica, modelo]
            largura = 140*v/limite
            c.setFillColor(HexColor(cor))
            c.rect(x, y-9*k, largura, 5, stroke=0,fill=1)
            c.setFont("Helvetica", 7)
            c.drawString(x+largura+3,y-9*k, f"{v:.3f}".replace(".",","))
    c.setStrokeColor(HexColor("#999999"))
    c.line(x, 21, x+140, 21)
    c.setFont("Helvetica", 8)
    c.setFillColor(HexColor("#333333"))
    c.drawCentredString(x, 10, "0")
    c.drawCentredString(x+140, 10, str(limite).replace(".",","))
c.save()
