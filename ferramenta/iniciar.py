"""Lançador da edição portátil para Windows x64."""
import json
import subprocess
import sys
from datetime import datetime
from pathlib import Path


def main():
    raiz = Path(__file__).resolve().parent.parent
    saida = raiz / "resultados"
    if saida.exists():
        saida = raiz / ("resultados-" + datetime.now().strftime("%Y%m%d-%H%M%S-%f"))

    print("Analisando os programas Java. Aguarde a conclusão...", flush=True)
    comando = [sys.executable, "-B", str(raiz / "ferramenta" / "analisar.py"),
               "--corpus", str(raiz / "dados" / "corpus"),
               "--inputs", str(raiz / "dados" / "inputs.json"),
               "--pmd", str(raiz / "runtime" / "pmd"), "--saida", str(saida)]
    processo = subprocess.run(comando, stdout=subprocess.PIPE)
    if processo.returncode:
        return processo.returncode
    totais = json.loads((saida / "execucao.json").read_text(encoding="utf-8"))["totais"]
    estados = totais["estados"]
    print(f"Análise concluída. {totais['programas']} programas. "
          f"{totais['analisados']} de {totais['arquivos']} arquivos Java analisados.")
    print(f"Válidos: {estados.get('valido', 0)}. Parciais: {estados.get('parcial', 0)}. "
          f"Com falha total: {estados.get('falha', 0)}.")
    print(f"Resultados desta execução:\n{saida}\n")
    print("Abra programas.csv para ver cada programa ou resumo_pareado.csv para comparar os modelos.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
