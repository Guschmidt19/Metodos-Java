package gastos.fintech;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        TipoGasto[] tiposdegasto = new TipoGasto[100];
         int quantidade = 0;
         int opcao;

         Gasto[] valordegasto = new Gasto[100];
         int newGasto = 0;

         do {
             System.out.println("\nMenu de opções");
             System.out.println("1 - Criar novo tipo de gasto");
             System.out.println("2 - Exibir tipo de gasto");
             System.out.println("3 - Registrar novo gasto");
             System.out.println("4 - Listar gastos efetuados");
             System.out.println("0 - Sair");
             System.out.println("Escolha uma opção:");

             opcao = sc.nextInt();
             sc.nextLine();

             switch (opcao) {
                 case 1:
                     if (quantidade < tiposdegasto.length) {
                         System.out.print("Digite o nome do novo gasto: ");
                         String nome = sc.nextLine();
                         tiposdegasto[quantidade] = new TipoGasto(nome);
                         quantidade++;
                         System.out.println("Tipo de gasto criado com sucesso!");
                     } else {
                         System.out.println("Limite excedido!");
                     }
                     break;

                 case 2:
                     System.out.println("\n---Lista de gastos---");
                     for (int i = 0; i < quantidade; i++) {
                         System.out.println(tiposdegasto[i]);
                     }
                     break;

                 case 3:
                     if (quantidade == 0) {
                         System.out.println("Nenhum tipo de gasto registrado ainda!");
                     } else if (quantidade < valordegasto.length) {
                         System.out.print("\nEscolha o tipo de gasto registrado:");
                         for (int i = 0; i < quantidade; i++) {
                             System.out.println((i + 1) + " - " + tiposdegasto[i].getNome());
                         }
                     }
                     System.out.println("Opção: ");
                     int escolha = sc.nextInt();
                     sc.nextLine();

                     if (escolha >= 1 && escolha <= quantidade) {
                         System.out.print("Digite o valor do gasto: ");
                         double valor = sc.nextDouble();
                         sc.nextLine();

                         valordegasto[newGasto] = new Gasto(valor, tiposdegasto[escolha - 1]);
                         newGasto++;
                         System.out.println("Gasto registrado com sucesso!");
                     } else {
                         System.out.println("Opção inválida.");
                         break;
                      }
                 case 4:
                     System.out.println("\n--- Gastos registrados ---");
                     for (int i = 0; i < newGasto; i++) {
                         System.out.println(valordegasto[i]);
                     }
                     break;

                 case 0:
                     System.out.print("Saindo...");
                     break;

                 default:
                     System.out.print("Opção inválida!.");
             }
         } while (opcao !=0);
         sc.close();
    }
}