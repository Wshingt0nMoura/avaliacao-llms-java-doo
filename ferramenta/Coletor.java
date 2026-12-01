import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

import net.sourceforge.pmd.*;
import net.sourceforge.pmd.lang.ast.Node;
import net.sourceforge.pmd.lang.document.FileId;
import net.sourceforge.pmd.lang.java.JavaLanguageModule;
import net.sourceforge.pmd.lang.java.ast.*;
import net.sourceforge.pmd.lang.java.ast.ASTAssignableExpr.ASTNamedReferenceExpr;
import net.sourceforge.pmd.lang.java.metrics.JavaMetrics;
import net.sourceforge.pmd.lang.java.rule.AbstractJavaRule;
import net.sourceforge.pmd.lang.java.symbols.JVariableSymbol;
import net.sourceforge.pmd.lang.metrics.Metric;
import net.sourceforge.pmd.lang.metrics.MetricsUtil;
import net.sourceforge.pmd.lang.rule.RuleSet;
import net.sourceforge.pmd.reporting.Report;

/** Regra observadora. Uma unidade de compilação por sessão, na mesma thread. */
public final class Coletor extends AbstractJavaRule {
    private static final Gson JSON = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
    private static final ThreadLocal<Dados> sessao = new ThreadLocal<>();
    private static final class Dados {
        Object ast;
        int nos, profundidade;
        final Map<String, Integer> distribuicao = new TreeMap<>();
        final List<Map<String, Object>> tipos = new ArrayList<>(), metodos = new ArrayList<>();
        final List<String> problemas = new ArrayList<>();
    }

    @Override
    public Object visit(ASTCompilationUnit raiz, Object contexto) {
        Dados dados = sessao.get();
        dados.ast = arvore(raiz, 0, dados);
        return null;
    }

    private static Map<String, Object> arvore(Node no, int nivel, Dados dados) {
        String nome = no.getXPathNodeName();
        dados.nos++;
        dados.profundidade = Math.max(nivel, dados.profundidade);
        dados.distribuicao.merge(nome, 1, Integer::sum);
        List<Object> filhos = new ArrayList<>(no.getNumChildren());
        if (no instanceof ASTTypeDeclaration tipo) {
            int primeiraOperacao = dados.metodos.size();
            try {
                medirTipo(tipo, dados);
            } catch (RuntimeException ex) {
                // Ainda é possível exportar a árvore e medir os demais tipos deste arquivo.
                dados.metodos.subList(primeiraOperacao, dados.metodos.size()).clear();
                dados.problemas.add("Declaração @ " + pos(tipo) + " " + ex);
                dados.tipos.add(Map.of("tipo_id", "tipo@" + pos(tipo), "posicao", pos(tipo),
                    "especie", nome, "lcom_estado", "indisponivel"));
            }
        }
        for (Node filho : no.children()) filhos.add(arvore(filho, nivel + 1, dados));
        var local = no.getTextDocument().toLocation(no.getTextRegion());
        return Map.of("no", nome, "inicio", List.of(local.getStartLine(), local.getStartColumn()),
                      "fim", List.of(local.getEndLine(), local.getEndColumn()), "filhos", filhos);
    }

    private static String pos(Node no) {
        return no.getBeginLine() + ":" + no.getBeginColumn();
    }

    private static String texto(Node no) {
        return no.getTextDocument().sliceOriginalText(no.getTextRegion()).toString();
    }

    private static String assinatura(ASTExecutableDeclaration op) {
        StringJoiner params = new StringJoiner(", ", op.getName() + "(", ")");
        for (ASTFormalParameter p : op.getFormalParameters()) {
            String tipo = texto(p.getTypeNode());
            ASTArrayDimensions dims = p.getVarId().getExtraDimensions();
            params.add(tipo + (dims == null ? "" : texto(dims)));
        }
        return params.toString();
    }

    private static void medirOperacao(ASTExecutableDeclaration op, String tipo, Dados dados) {
        Map<String, Object> linha = new LinkedHashMap<>();
        linha.put("tipo_id", tipo);
        linha.put("posicao", pos(op));
        linha.put("assinatura", assinatura(op));
        linha.put("declaracao", op instanceof ASTMethodDeclaration ? "metodo" : "construtor");
        linha.put("visibilidade", op.getVisibility().name());
        medir("cyclo", JavaMetrics.CYCLO, op, linha, dados);
        medir("cognitiva", JavaMetrics.COGNITIVE_COMPLEXITY, op, linha, dados);
        dados.metodos.add(linha);
    }

    private static void medir(String nome, Metric<ASTExecutableDeclaration, Integer> metrica,
                              ASTExecutableDeclaration op, Map<String, Object> linha, Dados dados) {
        if (op.getBody() == null) {
            linha.put(nome + "_estado", "na_sem_corpo");
            return;
        }
        try {
            if (!metrica.supports(op)) throw new IllegalStateException("declaração sem suporte no PMD");
            linha.put(nome, Objects.requireNonNull(MetricsUtil.computeMetric(metrica, op), "resultado ausente"));
            linha.put(nome + "_estado", "ok");
        } catch (RuntimeException ex) {
            linha.put(nome + "_estado", "indisponivel");
            dados.problemas.add(nome + " @ " + pos(op) + " " + ex);
        }
    }

    private static void medirTipo(ASTTypeDeclaration tipo, Dados dados) {
        String id = tipo.getBinaryName() + "@" + pos(tipo);
        Map<String, Object> linha = new LinkedHashMap<>();
        linha.put("tipo_id", id);
        linha.put("nome_binario", tipo.getBinaryName());
        linha.put("posicao", pos(tipo));
        linha.put("especie", tipo.isInterface() && !tipo.isAnnotation() ? "Interface" : tipo.getXPathNodeName());
        List<ASTMethodDeclaration> metodos = tipo.getDeclarations(ASTMethodDeclaration.class).toList();
        linha.put("nom", metodos.size());
        linha.put("npm", metodos.stream().filter(m -> m.hasModifiers(JModifier.PUBLIC)).count());
        for (ASTExecutableDeclaration op : tipo.getOperations()) {
            try {
                medirOperacao(op, id, dados);
            } catch (RuntimeException ex) {
                dados.problemas.add("Operação @ " + pos(op) + " " + ex);
                dados.metodos.add(Map.of("tipo_id", id, "posicao", pos(op), "declaracao",
                    op instanceof ASTMethodDeclaration ? "metodo" : "construtor",
                    "cyclo_estado", "indisponivel", "cognitiva_estado", "indisponivel"));
            }
        }
        for (ASTCompactConstructorDeclaration op : tipo.getDeclarations(ASTCompactConstructorDeclaration.class)) {
            dados.metodos.add(Map.of("tipo_id", id, "posicao", pos(op), "assinatura", tipo.getSimpleName() + "{compacto}",
                "visibilidade", op.getVisibility().name(), "declaracao", "construtor_compacto",
                "cyclo_estado", "indisponivel", "cognitiva_estado", "indisponivel"));
            dados.problemas.add("Construtor compacto fora do domínio de JavaMetrics @ " + pos(op));
        }
        try {
            medirCoesao(tipo, metodos, linha);
        } catch (RuntimeException ex) {
            linha.put("lcom_estado", "indisponivel");
            dados.problemas.add("LCOM " + id + " " + ex);
        }
        dados.tipos.add(linha);
    }

    private static void medirCoesao(ASTTypeDeclaration tipo, List<ASTMethodDeclaration> metodos,
                                    Map<String, Object> linha) {
        if (!(tipo instanceof ASTClassDeclaration) || tipo.isInterface()) {
            linha.put("lcom_elegivel", 0);
            linha.put("lcom_estado", "na_especie");
            return;
        }
        Map<String, JVariableSymbol> campos = new HashMap<>();
        for (ASTFieldDeclaration campo : tipo.getDeclarations(ASTFieldDeclaration.class)) {
            if (campo.isStatic()) continue;
            for (ASTVariableDeclarator var : campo.children(ASTVariableDeclarator.class)) {
                ASTVariableId id = var.getVarId();
                campos.put(id.getName(), id.getSymbol());
            }
        }
        List<ASTMethodDeclaration> elegiveis = metodos.stream()
            .filter(m -> !m.isStatic() && m.getBody() != null).toList();
        linha.put("campos_instancia", campos.size());
        linha.put("metodos_lcom", elegiveis.size());
        if (campos.isEmpty() || elegiveis.size() < 2) {
            linha.put("lcom_elegivel", 0);
            linha.put("lcom_estado", campos.isEmpty() ? "na_sem_campos" : "na_poucos_metodos");
            return;
        }
        linha.put("lcom_elegivel", 1);
        List<Set<String>> usos = new ArrayList<>();
        long p = 0, q = 0;
        for (ASTMethodDeclaration m : elegiveis) {
            Set<String> atual = new HashSet<>();
            usosDeCampos(m.getBody(), campos, atual);
            for (Set<String> outro : usos) {
                if (Collections.disjoint(atual, outro)) p++;
                else q++;
            }
            usos.add(atual);
        }
        linha.put("p", p);
        linha.put("q", q);
        linha.put("lcom", Math.max(p - q, 0L));
        linha.put("lcom_estado", "ok");
    }

    private static void usosDeCampos(Node no, Map<String, JVariableSymbol> campos, Set<String> usos) {
        if (no instanceof ASTTypeDeclaration) return;
        if (no instanceof ASTNamedReferenceExpr ref && campos.containsKey(ref.getName())) {
            JVariableSymbol simbolo = ref.getReferencedSym();
            if (simbolo == null) throw new IllegalStateException("referência não resolvida " + ref.getName() + " @ " + pos(no));
            if (simbolo.equals(campos.get(ref.getName()))) usos.add(ref.getName());
        }
        if (no instanceof ASTAmbiguousName amb && campos.containsKey(amb.getName().split("\\.", 2)[0])) {
            throw new IllegalStateException("nome ambíguo " + amb.getName() + " @ " + pos(no));
        }
        for (Node filho : no.children()) usosDeCampos(filho, campos, usos);
    }

    private static Dados analisar(Path path, String relativo, String nivel) throws IOException {
        String fonte = Files.readString(path, StandardCharsets.UTF_8);
        if (fonte.startsWith("\uFEFF")) fonte = fonte.substring(1);
        PMDConfiguration cfg = new PMDConfiguration();
        cfg.setThreads(0);
        cfg.setIgnoreIncrementalAnalysis(true);
        cfg.setForceLanguageVersion(JavaLanguageModule.getInstance().getVersion(nivel));
        Dados dados = new Dados();
        sessao.set(dados);
        try (PmdAnalysis analise = PmdAnalysis.create(cfg)) {
            Coletor regra = new Coletor();
            regra.setName("Inventario");
            regra.setLanguage(JavaLanguageModule.getInstance());
            analise.addRuleSet(RuleSet.forSingleRule(regra));
            analise.files().addSourceFile(FileId.fromPathLikeString(relativo), fonte);
            Report relato = analise.performAnalysisAndCollectReport();
            for (var erro : relato.getProcessingErrors()) dados.problemas.add(erro.getMsg());
            for (var erro : relato.getConfigurationErrors()) dados.problemas.add(erro.toString());
            if (dados.ast == null && dados.problemas.isEmpty()) dados.problemas.add("PMD não entregou AST");
        } finally {
            sessao.remove();
        }
        return dados;
    }

    public static void main(String[] args) throws IOException {
        if (!PMDVersion.VERSION.equals(args[0])) throw new IllegalArgumentException("PMD " + PMDVersion.VERSION);
        var entrada = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        var saida = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        for (String item; (item = entrada.readLine()) != null;) {
            JsonObject pedido = JSON.fromJson(item, JsonObject.class);
            Dados dados;
            try {
                dados = analisar(Path.of(pedido.get("path").getAsString()), pedido.get("rel").getAsString(), args[1]);
            } catch (IOException | RuntimeException ex) {
                dados = new Dados();
                dados.problemas.add(ex.toString());
            }
            saida.println(JSON.toJson(dados));
        }
    }
}
