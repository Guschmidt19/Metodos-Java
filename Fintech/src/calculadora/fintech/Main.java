package calculadora.fintech;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        calc.registrarGasto("Spotify", 279.90);
        calc.registrarGasto("TripleTen", 804);
        calc.registrarGasto("Bilhete Único", 250);
        calc.registrarGasto("Uber", 20);
    }
}