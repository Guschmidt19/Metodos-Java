package gastos.fintech;

public class TipoGasto {
    private String nome;

    public TipoGasto(String nome) {
        this.nome = nome;
}
    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return "Nome do tipo de gasto: " + nome;
    }
}