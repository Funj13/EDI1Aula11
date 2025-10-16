
import java.util.Random;
import java.util.Stack;

public class atv8 {
    private Stack<Integer> P = new Stack<>(); 
    private Stack<Integer> N = new Stack<>();
    public void processarNumeros() {
        Random random = new Random();

        for (int i = 0; i < 1000; i++) {
            int numero = random.nextInt(201) - 100;

            if (numero > 0) {
                P.push(numero); 
            } else if (numero < 0) {
                N.push(numero); 
            } else { 
               
                if (!P.isEmpty() && !N.isEmpty()) {
                    System.out.println("Retirado da Pilha P: " + P.pop());
                    System.out.println("Retirado da Pilha N: " + N.pop());
                }
            }
        }

        System.out.println("\nPilha P (positivos) final: " + P);
        System.out.println("Pilha N (negativos) final: " + N);
    }

    public static void main(String[] args) {
        atv8 teste = new atv8();
        teste.processarNumeros();
    }
}