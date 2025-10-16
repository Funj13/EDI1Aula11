
import java.util.Stack;
import java.util.Scanner;

public class atv2 {

    public static void main(String[] args) {
        Stack<Integer> pilhaOriginal = new Stack<>();
        pilhaOriginal.push(10);
        pilhaOriginal.push(20);
        pilhaOriginal.push(30);
        pilhaOriginal.push(40);
        pilhaOriginal.push(50);

        System.out.println("Pilha original: " + pilhaOriginal);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o item (chave c) a ser removido: ");
        int chaveParaRemover = scanner.nextInt();

        removerItemDaPilha(pilhaOriginal, chaveParaRemover);

        System.out.println("Pilha final: " + pilhaOriginal);
        scanner.close();
    }

    public static void removerItemDaPilha(Stack<Integer> pilha, int chave) {
        Stack<Integer> pilhaAuxiliar = new Stack<>();

       
        while (!pilha.isEmpty()) {
            int item = pilha.pop();
            if (item != chave) {
                pilhaAuxiliar.push(item);
            }
        }

     
        while (!pilhaAuxiliar.isEmpty()) {
            pilha.push(pilhaAuxiliar.pop());
        }
    }
}