package fintech;

public class Conta {
    private String numero;
    private double saldo;
    private Cliente titular;

    public Conta() {}

    public Conta(String numero, double saldo, Cliente titular) {
        this.numero = numero;
        this.saldo = saldo;
        this.titular = titular;
    }

    public void depositar(double valor) {
        System.out.println("Executando: depositar(" + valor + ") na conta " + numero);
    }

    public void sacar(double valor) {
        System.out.println("Executando: sacar(" + valor + ") da conta " + numero);
    }

    public void consultarSaldo() {
        System.out.println("Executando: consultarSaldo() da conta " + numero + ". Saldo atual: R$ " + saldo);
    }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public Cliente getTitular() { return titular; }
    public void setTitular(Cliente titular) { this.titular = titular; }
}
