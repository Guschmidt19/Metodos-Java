package gastos.fintech;

public class Gasto {
    private double valor;
    private TipoGasto tipo;

    public Gasto(double valor, TipoGasto tipo) {
        this.valor = valor;
        this.tipo = tipo;
    }

    public TipoGasto getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString () {
    return "Gasto: R$" + valor + " | Tipo: " + tipo.getNome();
    }
}

