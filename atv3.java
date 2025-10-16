import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;


public class atv3 {
    public static void main(String[] args) {
        Queue<Aviao> fila = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Controle de Pista ===");
            System.out.println("1) Listar número de aviões aguardando");
            System.out.println("2) Autorizar decolagem (remover primeiro)");
            System.out.println("3) Adicionar avião à fila");
            System.out.println("4) Listar todos os aviões na fila");
            System.out.println("5) Mostrar primeiro avião da fila");
            System.out.println("6) Sair");
            System.out.print("Escolha uma opção: ");

            String opc = sc.nextLine().trim();
            switch (opc) {
                case "1":
                    System.out.println("Aviões na fila: " + fila.size());
                    break;
                case "2":
                    Aviao autorizado = fila.poll();
                    if (autorizado == null) {
                        System.out.println("Fila vazia. Nenhum avião para autorizar.");
                    } else {
                        System.out.println("Decolagem autorizada: " + autorizado);
                    }
                    break;
                case "3":
                    System.out.print("Nome do avião: ");
                    String nome = sc.nextLine().trim();
                    if (nome.isEmpty()) {
                        System.out.println("Nome inválido.");
                        break;
                    }
                    System.out.print("Identificador (inteiro): ");
                    String idStr = sc.nextLine().trim();
                    try {
                        int id = Integer.parseInt(idStr);
                        fila.add(new Aviao(nome, id));
                        System.out.println("Avião adicionado à fila.");
                    } catch (NumberFormatException e) {
                        System.out.println("Identificador inválido. Deve ser um número inteiro.");
                    }
                    break;
                case "4":
                    if (fila.isEmpty()) {
                        System.out.println("Fila vazia.");
                    } else {
                        System.out.println("Aviões na fila (ordem):");
                        int i = 1;
                        for (Aviao a : fila) {
                            System.out.println(i++ + ") " + a);
                        }
                    }
                    break;
                case "5":
                    Aviao primeiro = fila.peek();
                    if (primeiro == null) {
                        System.out.println("Fila vazia.");
                    } else {
                        System.out.println("Primeiro avião: " + primeiro);
                    }
                    break;
                case "6":
                    System.out.println("Encerrando.");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}

class Aviao {
    private String nome;
    private int identificador;

    public Aviao(String nome, int identificador) {
        this.nome = nome;
        this.identificador = identificador;
    }

    @Override
    public String toString() {
        return "Aviao [Nome=" + nome + ", ID=" + identificador + "]";
    }
}