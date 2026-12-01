# Avaliação de códigos Java gerados por LLMs

Apresento meu trabalho final de Desenvolvimento Orientado a Objetos, do curso de Sistemas de Informação do Instituto Federal Sudeste de Minas Gerais campus Manhuaçu. 

Comparei a complexidade, o tamanho e a coesão de programas Java gerados por CodeGemma, Code Llama e Qwen2.5-Coder, todos com tags da faixa nominal 7B no Ollama. Investiguei como essas medidas variaram entre os modelos quando resolveram os mesmos exercícios. Em cada nível de dificuldade, também conferi quantas tarefas pude comparar nos três modelos.

## Como realizei a pesquisa

1. Elaborei 30 enunciados com apoio de IA para exercitar orientação a objetos em Java. Classifiquei dez em cada nível de dificuldade conforme o número de classes e métodos que estimei serem necessários. Não revisei os prompts antes da coleta.
2. Em cada prompt, atribuí ao modelo o papel de especialista e apresentei a tarefa sem exemplos resolvidos. Pedi Java 17 ou superior, boas práticas de orientação a objetos, um método principal para demonstrar a solução e apenas código-fonte como resposta.
3. Usei o pipeline Python de `geracao/` para enviar os mesmos enunciados aos três modelos pelo Ollama local. Nos 90 registros selecionados, usei temperatura 0, semente 42 e tempo limite de 600 segundos. Consultei o status da solicitação para identificar se o modelo devolveu uma resposta.
4. Usei o Claude para separar em arquivos `.java` as classes que estavam juntas nas respostas em Markdown. Preservei as respostas originais, o corpus extraído, o índice e os cinco fragmentos externos. Para reproduzir a medição, parto dos arquivos Java e confiro seus hashes antes de analisá-los.
5. Com o PMD 7.29.0 e a gramática Java 21, obtive as árvores sintáticas abstratas (AST) e as complexidades ciclomática (CYCLO) e cognitiva. Usei o coletor Java para medir o tamanho e a profundidade das árvores, a quantidade de métodos declarados (NOM), a quantidade de métodos públicos (NPM) e a falta de coesão (LCOM1). Fiz o pareamento em Python. Na execução, usei Python 3.12.14, Temurin 25.0.5 e Gson 2.15.0.

Identifiquei a amostra pelos 90 IDs do índice de extração, um para cada combinação das 30 tarefas com os três modelos. Preservei os 112 registros históricos no CSV de geração. Das 22 linhas fora da amostra, associei 21 a outros modelos e uma a uma geração adicional de CodeGemma para a tarefa 004. Incluí `EXEC-20261112-174606-002`, presente no índice. Não encontrei evidência que comprove por que `EXEC-20261112-174159-003` ficou de fora. Arquivei os Markdown das 90 respostas selecionadas.

## Resultados e conclusão

| Indicador | CodeGemma | Code Llama | Qwen2.5-Coder | Comparação |
|---|---:|---:|---:|---|
| Programas integralmente analisados | 29/30 | 25/30 | 30/30 | Cobertura dos 90 programas |
| Nós da AST, média por programa | 237,13 | 292,25 | 315,46 | 24 prompts |
| Complexidade ciclomática média por operação | 1,293 | 1,343 | 1,497 | 24 prompts |
| Complexidade cognitiva média por operação | 0,272 | 0,300 | 0,404 | 24 prompts |
| LCOM1 médio nas classes elegíveis | 2,105 | 3,039 | 1,864 | 19 prompts |

Obtive AST para 300 dos 301 arquivos Java. Classifiquei seis programas como parciais após identificar uma falha de parsing e cinco fragmentos externos. No inventário, incluí suas partes legíveis. Nas comparações, contei uma vez cada tarefa por modelo e só incluí um trio quando os três programas estavam íntegros e a métrica estava disponível. Registrei explicitamente os métodos sem corpo e as classes inelegíveis.

No conjunto pareado, encontrei em CodeGemma as menores médias de complexidade, e em Qwen a menor média geral de LCOM1 e o maior número médio de nós. Para LCOM1, consegui comparar apenas quatro trios no nível difícil. Ao interpretar esses resultados, considero a ausência de revisão prévia dos enunciados, a extração assistida e o uso de uma única geração por par. Restrinjo minhas conclusões à estrutura dos programas. Para avaliar a correção funcional, eu precisaria testar os 90 programas contra seus requisitos.

Disponibilizo a versão compilada do meu trabalho em [Relatório em PDF](Relatorio.pdf).

## Como organizei os materiais

| Caminho | Conteúdo |
|---|---|
| `geracao/` | Notebook, script, testes, dependências e documentação originais da geração |
| `geracao/inputs.json` e `dados/inputs.json` | Cópias do mesmo conjunto de 30 prompts para as duas etapas |
| `geracao/outputs/` | 90 respostas Markdown e CSV histórico da geração |
| `dados/corpus/` | Fontes Java, fragmentos e índice de extração |
| `ferramenta/` | Coletor Java, análise e testes Python, configuração e hashes das dependências |
| `resultados/` | Execução identificada por `resultados-20261128-233513-364541.zip` |
| `tabelas/` | Comparação geral e por nível e vínculo entre execuções, Markdown e código |
| `scripts/conferir_resultados.py` | Script com que recalculo médias e medianas e confiro cada grupo resumido pelo analisador |
| `relatorio/` | Projeto LaTeX SBC com `main.tex`, arquivos de estilo e bibliografia |

Na pasta `resultados/`, uso os seguintes arquivos para conferir os cálculos.

| O que quero verificar | Arquivo que consulto |
|---|---|
| Medidas de uma solução, pelo enunciado e pelo modelo | `programas.csv` |
| Métodos declarados e públicos, pares de métodos e LCOM1 por classe | `tipos.csv` |
| Complexidade de um método ou construtor | `metodos.csv` |
| Hashes dos fontes, árvores individuais e frequências de nós | `arquivos.csv`, `ast/` e `nos_por_tipo.csv` |
| Erros de leitura e fragmentos externos às classes | `diagnosticos.csv` |
| Tarefas incluídas na comparação e estatísticas de cada grupo | `pareamento.csv` e `resumo_pareado.csv` |
| Versões das ferramentas, dependências e totais da execução | `execucao.json` |

Para abrir os CSVs da análise, seleciono UTF-8, vírgula como separador e ponto decimal.

## Como reproduzo a análise no Windows

**Para recalcular as tabelas**, executo o comando abaixo na raiz do repositório, com Python 3.10 ou superior.

```powershell
python .\scripts\conferir_resultados.py
```

Mantenho as pastas na estrutura distribuída. Com o comando acima, confiro médias, medianas e quantidades de trios por dificuldade. Na saída, verifico os 90 programas e as 90 execuções rastreadas, com 84 válidos e seis parciais.

No ZIP da entrega, incluí o analisador portátil em `release/Analisador-Windows.7z`.

**Para executar o PMD no ambiente original**, extraio `Analisador-Windows.7z` (Windows x64) e abro o PowerShell na pasta que contém `EXECUTAR.cmd` e `runtime`. Nesse pacote, encontro Python, JDK, JARs e entradas. Quando uso o lançador na raiz do repositório, copio a pasta `runtime` do pacote para o lado de `EXECUTAR.cmd` e executo os comandos abaixo.

```powershell
.\EXECUTAR.cmd --testes --sem-pausa
.\EXECUTAR.cmd --sem-pausa
```

Com o primeiro comando, executo os cinco grupos de testes do medidor. Com o segundo, inicio a análise em lote. Quando já existe uma execução, encontro os novos resultados em outra pasta. Confiro os totais de 90 programas e 300 de 301 arquivos processados. Para validar o pacote portátil, uso o SHA-256 `9efa010dbcf8708ec2cca931563a6a2b2c8d917572ce6697147be2fe69224f1a`. Para o ZIP de resultados do relatório, uso `672a5507d9ad1f39f7167fe5f7e1f85c6a6173c5a008ad2f0d968ef6d9b7dbab`.

**Para repetir a geração**, copio `geracao/` para outra pasta e uso um diretório de saída vazio. Instalo as dependências com `python -m pip install -r requirements.txt`, inicio o Ollama e confiro as três tags com `ollama list`. Abro `notebook.ipynb` com o kernel Python, verifico as tags e os parâmetros na célula de configuração e executo as células na ordem. Consulto o README original da pasta para preparar o ambiente. Para reproduzir a análise histórica, uso os Markdown arquivados, pois numa nova coleta posso obter respostas diferentes.

**Para compilar o relatório**, importo o ZIP do projeto LaTeX no Overleaf, seleciono `main.tex` e uso pdfLaTeX. Na bibliografia, uso BibTeX com o estilo `sbc.bst`. Se compilo localmente com TeX Live, executo `latexmk -pdf main.tex` na pasta do relatório.

## Como rastreio um resultado

Parto de `PROMPT-medio-011` no JSON. Em `tabelas/rastreabilidade.csv`, identifico os finais de execução `174606-022` para Qwen, `174606-023` para CodeGemma e `174606-024` para Code Llama. Recupero os Markdown em `geracao/outputs/prompt_medio_011/` e as três soluções em `dados/corpus/prompt_medio_011/`. Em `Main.java` de Qwen, encontro um menu com laço e seleção por opção. Ao filtrar `resultados/metodos.csv` por ID e modelo, obtenho CYCLO 9 e cognitiva 7 na operação principal. Em `resultados/programas.csv`, verifico que o maior valor ciclomático do programa foi 3 tanto para CodeGemma quanto para Code Llama.

## Fontes

Reuni as referências acadêmicas e as fichas dos modelos em `relatorio/referencias.bib`. Para fundamentar as medidas e a seleção dos modelos, consultei a [documentação do PMD](https://pmd.github.io/pmd/pmd_rules_java_design.html), a [especificação Java](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html) e as fichas de [CodeGemma](https://ollama.com/library/codegemma:7b), [Code Llama](https://ollama.com/library/codellama:7b) e [Qwen](https://ollama.com/library/qwen2.5-coder:7b).
