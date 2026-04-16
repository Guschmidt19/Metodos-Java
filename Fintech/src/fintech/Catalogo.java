package fintech;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<ProdutoServico> itens;

    public Catalogo() {
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ProdutoServico p) {
        itens.add(p);
        System.out.println("Executando: adicionarItem() -> " + p.getNome());
    }

    public void removerItemPorId(int id) {
        itens.removeIf(i -> i.getId() == id);
        System.out.println("Executando: removerItemPorId(" + id + ")");
    }

    public void listarTodos() {
        System.out.println("Executando: listarTodos() - itens no catálogo:");
        for (ProdutoServico p : itens) {
            p.exibir();
        }
    }

    public ProdutoServico buscarPorNome(String nome) {
        System.out.println("Executando: buscarPorNome(\"" + nome + "\")");
        for (ProdutoServico p : itens) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                System.out.println("Item encontrado: " + p.getNome());
                return p;
            }
        }
        System.out.println("Item não encontrado: " + nome);
        return null;
    }

    public void mostrarDetalhes(int id) {
        System.out.println("Executando: mostrarDetalhes(" + id + ")");
        for (ProdutoServico p : itens) {
            if (p.getId() == id) {
                System.out.println("Detalhes -> ID: " + p.getId() + ", Nome: " + p.getNome() + ", Descrição: " + p.getDescricao() + ", Preço: R$ " + p.getPreco() + ", Tipo: " + p.getTipo() + ", Disponível: " + p.isDisponivel());
                return;
            }
        }
        System.out.println("Item com ID " + id + " não encontrado.");
    }
}
