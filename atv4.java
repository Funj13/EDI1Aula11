
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Random;

public class atv4 {
    public static void main(String[] args) {
        Queue<Integer> f1 = new LinkedList<>();
        Random random = new Random();

       
        for (int i = 0; i < 100; i++) {
            f1.add(random.nextInt(1000)); 
        }
        System.out.println("Fila F1 (original): " + f1);

        Queue<Integer> f2 = inverterFila(f1);
        System.out.println("Fila F2 (invertida): " + f2);
    }

    public static Queue<Integer> inverterFila(Queue<Integer> filaOriginal) {
        Stack<Integer> pilhaAuxiliar = new Stack<>();
        
        
        while (!filaOriginal.isEmpty()) {
            pilhaAuxiliar.push(filaOriginal.poll());
        }

        Queue<Integer> filaInvertida = new LinkedList<>();
       
        while (!pilhaAuxiliar.isEmpty()) {
            filaInvertida.add(pilhaAuxiliar.pop());
        }

        return filaInvertida;
    }
}