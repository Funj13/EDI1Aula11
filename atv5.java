import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Random;

public class atv5 {
    public static void main(String[] args) {
        Queue<Integer> F = new LinkedList<>();
        Stack<Integer> P = new Stack<>();
        Random random = new Random();

        for (int i = 0; i < 1000; i++) {
            int numeroSorteado = random.nextInt(2000); 
            if (F.contains(numeroSorteado)) {
                P.push(numeroSorteado);
            } else {
                F.add(numeroSorteado);
            }
        }

        System.out.println("Fila F (números distintos): " + F);
        System.out.println("Pilha P (números repetidos): " + P);
    }
}