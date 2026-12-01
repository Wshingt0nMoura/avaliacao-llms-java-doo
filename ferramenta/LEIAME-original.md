# Análise estática de 90 programas Java

O par **prompt e modelo** é a unidade da comparação. Para começar o relatório, abra `resultados/programas.csv` para examinar cada resposta e `resultados/resumo_pareado.csv` para comparar os três modelos dentro de cada dificuldade. O lançador gera a pasta de resultados a partir do corpus incluído.

## Executar no Windows de 64 bits

1. Se recebeu o ZIP, use **Extrair Tudo** e abra a pasta extraída.
2. Dê dois cliques em **EXECUTAR.cmd**. A análise usa as cópias incluídas do Python 3.12.14, do JDK Temurin 25.0.5+8 e dos 20 JARs, incluindo PMD 7.29.0 e Gson 2.15.0. Também estão incluídos os 301 arquivos Java e o JSON dos prompts.
3. Ao terminar, a janela mostra onde foram gravados os CSVs. A primeira execução cria a pasta `resultados`. As seguintes criam uma pasta com data e hora, no mesmo local do lançador.

Para rodar o ensaio de validação, abra o PowerShell na pasta extraída e execute:

```powershell
.\EXECUTAR.cmd --testes
```

O lançador executa a análise estática sobre os fontes e usa a gramática Java 21. A configuração vale apenas para o processo aberto pelo lançador. A pasta do pacote precisa permitir a gravação dos resultados.

## Resultado observado

| Modelo | Programas válidos | Parciais | Com falha |
|---|---:|---:|---:|
| CodeLlama 7B | 25 | 5 | 0 |
| CodeGemma 7B | 29 | 1 | 0 |
| Qwen2.5 Coder 7B | 30 | 0 | 0 |
| **Total** | **84** | **6** | **0** |

Dos **301 arquivos Java**, 300 produziram AST. Em `prompt_facil_007/codegemma_7b/Main.java`, o PMD encontrou o fim do arquivo na linha 10, coluna 1, durante o parsing. O outro arquivo do programa, `Veiculo.java`, foi analisado. Os cinco programas restantes classificados como parciais tinham um fragmento externo ao conjunto de fontes Java. São os prompts 008, 012, 014, 026 e 028 do CodeLlama.

Nas árvores obtidas há **25.353 nós, 300 tipos, 731 métodos declarados e 199 construtores**. A soma de NPM é 727. Dos 731 métodos, 39 não têm corpo. As duas complexidades têm 891 observações cada, correspondentes a 692 métodos com corpo e 199 construtores. Há valor de LCOM para 141 classes. Estes totais de inventário incluem a parte legível dos programas parciais.

| Prompts comparáveis nos três modelos | Fácil, de 10 | Médio, de 10 | Difícil, de 10 |
|---|---:|---:|---:|
| NOM, NPM, tamanho da AST e complexidades | 8 | 8 | 8 |
| LCOM médio ou máximo | 7 | 8 | 4 |

## Metodologia

A etapa 5 das orientações de DOO pede uma análise estática fundamentada. Aqui os prompts, modelos e respostas já estão definidos. O campo `texto` permanece dado do experimento. O programa usa apenas `id` e `titulo` como metadados. O arquivo auxiliar `indice_classes.csv` não participa das contagens.

| Medida | Unidade | Definição e implementação | Justificativa e fonte |
|---|---|---|---|
| AST | Arquivo | A regra recebe a árvore Java pós-processada do PMD. O coletor exporta filhos em ordem, tipo XPath e intervalo do nó. Conta os nós, a frequência por tipo e a maior distância em arestas à raiz. | Quantifica tamanho e profundidade sintática e permite auditar a contagem. [Regras Java do PMD](https://docs.pmd-code.org/pmd-doc-7.29.0/pmd_userdocs_extending_writing_java_rules.html) |
| Complexidade ciclomática | Operação com corpo | Valor inteiro de `JavaMetrics.CYCLO` por `MetricsUtil.computeMetric`. Base 1. A definição do PMD inclui decisões e operadores de curto-circuito em condições. | Descreve a ramificação do fluxo de controle. [McCabe, 1976](https://doi.org/10.1109/TSE.1976.233837) · [API JavaMetrics 7.29.0](https://docs.pmd-code.org/apidocs/pmd-java/7.29.0/net/sourceforge/pmd/lang/java/metrics/JavaMetrics.html#CYCLO) |
| Complexidade cognitiva | Operação com corpo | Valor inteiro de `JavaMetrics.COGNITIVE_COMPLEXITY` pela mesma API. Um fluxo linear simples vale 0. Estruturas que interrompem o fluxo e seu aninhamento contribuem para a medida. | Caracteriza o esforço estrutural para acompanhar o fluxo. [Campbell, Cognitive Complexity](https://www.sonarsource.com/docs/CognitiveComplexity.pdf) · [API JavaMetrics 7.29.0](https://docs.pmd-code.org/apidocs/pmd-java/7.29.0/net/sourceforge/pmd/lang/java/metrics/JavaMetrics.html#COGNITIVE_COMPLEXITY) |
| NOM | Tipo declarado | Contagem própria dos membros diretos `ASTMethodDeclaration`, incluindo sobrecargas, membros estáticos e métodos sem corpo. | Descreve o tamanho do repertório declarado pelo tipo. [JLS 21, §8.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4) |
| NPM | Tipo declarado | Subconjunto de NOM com o modificador público reconhecido pelo PMD. Um método de interface sem modificador de acesso conta como público. Um método privado de interface fica fora de NPM. | Descreve a parcela de métodos declarada pública, independentemente da visibilidade do tipo que os contém. [JLS 21, §9.4](https://docs.oracle.com/javase/specs/jls/se21/html/jls-9.html#jls-9.4) |
| LCOM1 por pares | Classe ordinária nomeada elegível | Implementação própria sobre AST e símbolos do PMD. Para cada par não ordenado de métodos, P acumula os pares com conjuntos de campos disjuntos e Q os pares com interseção. O valor é `max(P − Q, 0)`. | Descreve quanto os métodos se separam no uso do estado declarado pela classe. [Chidamber e Kemerer, 1994](https://doi.org/10.1109/32.295895) |

**Árvore e identidade.** A raiz `CompilationUnit` tem profundidade 0. Os intervalos usam as coordenadas de início e fim convertidas pelo PMD a partir de `getTextRegion()`, com linha e coluna a partir de 1. O exportador percorre as arestas reais de `Node.children()`. Comentários e Javadoc mantidos como tokens ou metadados não recebem nós extras. Todo nó estrutural presente na árvore, inclusive contêineres implícitos criados pelo PMD, entra na contagem. As posições `posicao` das declarações são as posições de identificação reportadas pelo PMD. A chave de tipo combina caminho relativo, nome binário qualificado e posição. A chave de operação acrescenta a posição e a assinatura com os tipos dos parâmetros. Assim é possível localizar sobrecargas, classes locais e tipos aninhados.

**Métodos e construtores.** Cada tipo recebe seus próprios métodos. Membros herdados e métodos gerados pelo compilador não entram em NOM/NPM. Getters escritos explicitamente contam. Uma classe aninhada tem sua própria linha. As complexidades usam as opções padrão do PMD, sem limiar de alerta. Entram métodos e construtores ordinários declarados com corpo, inclusive os de valor baixo. Métodos abstratos ou nativos sem corpo têm estado `na_sem_corpo`. Construtores ficam fora de NOM, NPM e LCOM. Um construtor compacto de record é registrado como operação com complexidades indisponíveis porque o PMD o representa com um nó fora de `ASTExecutableDeclaration`. Lambdas e inicializadores não criam linhas de método. [Métricas e resolução de símbolos no PMD](https://docs.pmd-code.org/pmd-doc-7.29.0/pmd_languages_java.html)

**Coesão.** A população de LCOM inclui classes ordinárias, inclusive abstratas, locais e de membro, com pelo menos dois métodos de instância declarados com corpo e um campo de instância próprio. Interfaces, anotações, enums, records e classes anônimas ficam fora desta definição operacional. Os estados `na_especie`, `na_sem_campos` e `na_poucos_metodos` explicam as exclusões. Métodos com conjunto vazio de usos podem formar pares disjuntos. Acesso de leitura e escrita contam igualmente. Só entram acessos diretos cujo símbolo é o mesmo da declaração de campo da classe, inclusive via outra instância da mesma classe. Uma variável local homônima, um campo herdado ou um campo estático fica fora. O corpo de uma lambda pertence ao método que a contém. A visita encerra ao encontrar uma declaração de tipo aninhado. Chamadas de métodos não propagam usos de campos transitivamente.

Cada arquivo é analisado isoladamente, sem classpath auxiliar do corpus. O PMD tem o runtime Java e as declarações do próprio arquivo para resolver símbolos. Esta escolha evita misturar classes homônimas de respostas diferentes e limita a resolução de referências externas. Quando um acesso com nome candidato a campo próprio não pode ser resolvido, LCOM fica indisponível e o diagnóstico identifica a classe. Não há tentativa de adivinhar o campo pelo nome. A análise não constitui uma verificação de compilabilidade.

## Cobertura e comparação

O inventário constrói as 30 posições numeradas e as cruza com os três modelos configurados. Faz a junção pela transformação do ID em minúsculas e pela troca de hífen por sublinhado. O ID exportado preserva a grafia do JSON quando há uma correspondência única. Se o registro estiver ausente ou for ambíguo, conserva-se a posição com o ID esperado e título vazio. As faixas são 001–010, 011–020 e 021–030. A referência de 301 fontes é uma verificação global para os anexos. Não é exigido que os programas tenham o mesmo número de arquivos.

A ferramenta procura fontes recursivamente, registra pastas e IDs inesperados, ausentes ou duplicados, variações de caixa e divergência no total de fontes. Dentro de um programa, identifica arquivos idênticos pelo SHA-256 e tipos com nome binário repetido. Preserva as observações e sinaliza o programa. Pastas ambíguas ficam sem combinação automática. O diagnóstico de uma pasta externa à matriz não invalida os pares esperados que puderam ser identificados.

| Estado do programa | Interpretação |
|---|---|
| `valido` | Ao menos um fonte analisado, inventário do par identificado e todas as medidas aplicáveis disponíveis. |
| `parcial` | Há uma AST aproveitável e alguma perda ou ambiguidade. A regra conservadora também marca parcial quando há `_fragmento_fora_de_classe.txt`, mesmo se todos os arquivos Java do par passaram no parser. |
| `falha` | Nenhum arquivo do par produziu AST. Abrange pasta ausente, vazia, ambígua ou falha em todos os arquivos. |

Um zero numérico é um resultado observado. Uma célula numérica vazia é interpretada junto ao estado. `na_*` ou `na` indica que a definição não se aplica. `indisponivel` indica que faltou resultado. Nos agregados, `parcial` na coluna de uma métrica indica mistura de valores disponíveis e indisponíveis em entidades observadas. O **estado do programa** registra também a cobertura de arquivos e fragmentos. Portanto, leia ambos mesmo quando a métrica individual aparece como `ok`.

1. **Dentro do programa.** NOM e NPM são somados por tipo. `metodos` conta métodos declarados e `construtores` é separado. Nós somam as árvores produzidas e profundidade é o máximo entre arquivos. A média de cada complexidade divide a soma pela quantidade de operações medidas (`cyclo_n` ou `cognitiva_n`). Para LCOM há média, máximo, quantidade de classes elegíveis e quantidade efetivamente medida (`lcom_n`). Quando o denominador é 0, média e máximo ficam vazios. Valores de programas parciais descrevem a parte observada.
2. **Entre modelos.** Para cada medida e dificuldade, entram somente IDs com três programas válidos e três valores numéricos. Uma classe inelegível não impede o uso da complexidade do programa. Um programa sem nenhuma classe com LCOM medido sai do trio daquela medida. Programas parciais ficam fora do resumo principal. A tabela de pareamento informa a exclusão por ID, medida e modelo.
3. **Peso e denominador.** Para cada modelo, média e mediana são calculadas sobre um único valor de cada programa dos mesmos IDs. O denominador da média é `prompts_comparaveis`. Para um número par de programas, a mediana é a média dos dois valores centrais. Os totais de válidos, parciais e falhas referem-se aos dez programas do modelo na dificuldade e se repetem por medida.

Leia tamanho, denominadores e cobertura ao interpretar os valores. Um programa com mais métodos pode ter NOM e NPM maiores, mais pares possíveis em LCOM e mais oportunidades de observar um máximo elevado. Uma média baixa pode incluir muitos getters simples. Uma árvore parcial pode perder justamente o método mais complexo. Compare os programas do mesmo enunciado e mostre o número de trios retidos. Quatro trios difíceis para LCOM representam uma parcela menor da amostra que os oito disponíveis para complexidade. Correção funcional e aderência ao enunciado exigem testes e critérios próprios.

## Arquivos para auditoria

| Arquivo | Conteúdo |
|---|---|
| `programas.csv` | Uma linha por par, metadados, cobertura, nomes dos arquivos analisados e fragmentos, causas, métricas e denominadores. |
| `metodos.csv` e `tipos.csv` | Operações identificáveis e medidas individuais. A tabela de tipos inclui P, Q e elegibilidade para LCOM. |
| `arquivos.csv` | Todos os fontes encontrados na matriz, SHA-256 quando legível, estado, caminho da AST, total de nós e profundidade. |
| `ast/**/*.json` e `nos_por_tipo.csv` | Uma árvore por fonte analisado e histograma por arquivo. |
| `resumo_pareado.csv` e `pareamento.csv` | Média, mediana e cobertura por grupo e medida, com a decisão de inclusão de cada prompt. |
| `diagnosticos.csv` | Escopo, arquivo quando aplicável, código e detalhe do problema. A mensagem do parser pode ocupar várias linhas na mesma célula CSV. |
| `execucao.json` | Versão da ferramenta, PMD, Gson, nível de fonte, runtimes, configuração da matriz, SHA-256 dos JARs e do JSON de entrada, totais observados. |

Os CSVs usam UTF-8 com BOM, vírgula como separador e ponto decimal. Campos com listas ou motivos de exclusão usam JSON dentro da célula. No Excel em português, importe pelo menu **Dados → De Texto/CSV**, selecionando vírgula e UTF-8. Os arquivos JSON usam UTF-8.

## Validação executada

O ensaio de integração em `testar.py` passou pelos mesmos argumentos e pelo mesmo coletor usados no lote. Os cinco grupos de testes verificam a matriz, as contagens e LCOM, as operações, as árvores e o pareamento.

| Caso pequeno | Valor esperado e conferido |
|---|---|
| ID, título e pasta recursiva | `PROMPT-facil-001` encontra `prompt_facil_001`, conserva o título “Ação” e encontra `sub/Bom.java`. As 90 linhas continuam presentes com prompts ausentes ou duplicados. |
| Público, privado e tipo aninhado | Dois métodos sobrecarregados, um público, dão NOM 2 e NPM 1. O método da classe interna é contado à parte. A interface com método implícito público, default e privado dá NOM 3 e NPM 2. |
| LCOM1 | Dois métodos que usam o mesmo campo dão P=0, Q=1 e LCOM=0. Campos distintos dão P=1, Q=0 e LCOM=1. Três métodos que usam x, x e y dão P=2, Q=1 e LCOM=1. |
| Escopo e elegibilidade | Parâmetro homônimo e leitura dentro de classe local não são atribuídos ao método externo. Classe sem campo ou com só um método elegível tem LCOM não aplicável. Acessores gerados de record ficam fora de NOM. |
| Complexidades | Operação linear e construtor vazio têm CYCLO 1 e cognitiva 0. Dois `if` aninhados têm 3 e 3. Método abstrato tem célula vazia e motivo. A assinatura varargs preserva `int...`. |
| Continuidade e árvore | Um arquivo truncado e outro com bytes inválidos não impedem a análise do arquivo seguinte. A travessia independente dos JSONs confirma contagem, profundidade, posições e histograma. |
| Pareamento | Médias de programas iguais a 1 e 9, com denominadores internos 3 e 27, produzem média e mediana 5. Um terceiro trio com programa parcial fica fora para os três modelos. |

Para os anexos reais, uma conferência independente leu os CSVs, verificou os 301 hashes contra o ZIP original, percorreu as 300 ASTs e recalculou os agregados a partir das linhas individuais. Foram verificadas 126 linhas de resumo e 420 decisões de pareamento. Duas execuções com o mesmo ambiente produziram arquivos de resultados idênticos byte a byte.

Para repetir essa conferência, defina $saida como o caminho da segunda execução e $zip como o caminho do arquivo java_separado.zip original. A comparação integral inclui o manifesto de versões. Em outro ambiente, use como primeiro argumento a saída de uma primeira execução local e como segundo argumento a de uma segunda execução local.

```powershell
.\runtime\python\python.exe -B .\ferramenta\conferir_anexos.py .\resultados $saida $zip
```

O SHA-256 do ZIP de fontes usado na execução de referência é `770cb5088455e652645f5de4f3d99db112c863a51093a178b61da25418d5ec70`. O hash individual de cada fonte permite comparar extrações do corpus.

