import java.util.Scanner;
import java.util.Stack;

public class atv1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma sequência de caracteres:");
        String texto = scanner.nextLine();

   
        imprimirInverso(texto);

        verificarPalindromo(texto);

        scanner.close();
    }

    public static void imprimirInverso(String texto) {
        Stack<Character> pilha = new Stack<>();
        for (char c : texto.toCharArray()) {
            pilha.push(c);
        }

        System.out.print("Texto invertido: ");
        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop());
        }
        System.out.println();
    }

    public static void verificarPalindromo(String texto) {

        String textoTratado = texto.replaceAll("[ .]", "").toLowerCase();

        Stack<Character> pilha = new Stack<>();
        for (char c : textoTratado.toCharArray()) {
            pilha.push(c);
        }

        StringBuilder textoInvertido = new StringBuilder();
        while (!pilha.isEmpty()) {
            textoInvertido.append(pilha.pop());
        }

        if (textoTratado.equals(textoInvertido.toString())) {
            System.out.println("O texto é um palíndromo.");
        } else {
            System.out.println("O texto não é um palíndromo.");
        }
    }
}