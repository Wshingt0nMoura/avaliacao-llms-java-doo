class Vendedor {
    private String nome;
    private List<Venda> historicoDeVendas;

    public Vendedor(String nome) {
        this.nome = nome;
        this.historicoDeVendas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<Venda> getHistoricoDeVendas() {
        return historicoDeVendas;
    }

    public void adicionarVenda(Venda venda) {
        historicoDeVendas.add(venda);
    }
}
