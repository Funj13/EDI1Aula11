
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Random;

public class atv7 {

    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Random random = new Random();

       
        for (int i = 0; i < 20; i++) {
            fila.add(random.nextInt(100));
        }

        System.out.println("Fila original: " + fila);
        inverter(fila);
        System.out.println("Fila invertida: " + fila);
    }

    public static void inverter(Queue<Integer> q) {
        Stack<Integer> pilhaAux = new Stack<>();

      
        while (!q.isEmpty()) {
            pilhaAux.push(q.poll());
        }

     
        while (!pilhaAux.isEmpty()) {
            q.add(pilhaAux.pop());
        }
    }
}