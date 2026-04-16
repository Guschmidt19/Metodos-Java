package fintech;

public class ProdutoServico {
    private int id;
    private String nome;
    private String descricao;
    private double preco;
    private String tipo; // "produto" ou "servico"
    private boolean disponivel;

    public ProdutoServico() {}

    public ProdutoServico(int id, String nome, String descricao, double preco, String tipo, boolean disponivel) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.tipo = tipo;
        this.disponivel = disponivel;
    }

    public void exibir() {
        System.out.println("Executando: exibir() -> [" + id + "] " + nome + " (" + tipo + ") - R$ " + preco);
    }

    public void aplicarDesconto(double percentual) {
        System.out.println("Executando: aplicarDesconto(" + percentual + "%) no item: " + nome);
        double desconto = (percentual / 100.0) * preco;
        double novoPreco = preco - desconto;
        System.out.println("Preço antigo: R$ " + preco + " | novo preço: R$ " + novoPreco);
    }

    public void contratarServico() {
        System.out.println("Executando: contratarServico() para o serviço: " + nome);
    }

    public void atualizarDisponibilidade(boolean disponivel) {
        this.disponivel = disponivel;
        System.out.println("Executando: atualizarDisponibilidade(" + disponivel + ") para: " + nome);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
}
