package calculadora.fintech;

public class Calculadora {

    private double ultimoResultado;

    // Construtor
    public Calculadora() {
        ultimoResultado = 0.0;
        System.out.println("Calculadora criada");
    }

    // Somar
    public void somar(double a, double b) {
        ultimoResultado = a + b;
        System.out.println("Somando: " + a + " + " + b + " = " + ultimoResultado);
    }

    // Subtrair
    public void subtrair(double a, double b) {
        ultimoResultado = a - b;
        System.out.println("Subtraindo: " + a + " - " + b + " = " + ultimoResultado);
    }

    // Total Geral
    public void registrarGasto(String descricao, double valor) {
        ultimoResultado += valor;
        System.out.println("Gasto registrado: " + descricao + " | R$ " + valor);
        System.out.println("O total acumulado é: " + ultimoResultado);
    }

}
