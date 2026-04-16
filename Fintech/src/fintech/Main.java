package fintech;

public class Main {
    public static void main(String[] args) {
        Cliente c = new Cliente("João Silva", "123.456.789-00", "joao@email.com", "(11)99999-9999");
        c.cadastrarCliente();

        Conta conta = new Conta("0001-01", 1500.0, c);
        conta.consultarSaldo();
        conta.depositar(250.0);
        conta.sacar(100.0);

        ProdutoServico p1 = new ProdutoServico(1, "Cartão Black", "Cartão de crédito com benefícios premium", 499.90, "produto", true);
        ProdutoServico p2 = new ProdutoServico(2, "Consultoria Financeira", "Sessão de 1 hora com especialista", 199.90, "servico", true);

        Catalogo catalogo = new Catalogo();
        catalogo.adicionarItem(p1);
        catalogo.adicionarItem(p2);

        catalogo.listarTodos();
        catalogo.mostrarDetalhes(2);

        ProdutoServico encontrado = catalogo.buscarPorNome("Cartão Black");
        if (encontrado != null) {
            encontrado.aplicarDesconto(10.0);
        }

        p2.contratarServico();
    }
}
