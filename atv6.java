import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;
import java.util.Random;
import java.util.ArrayList;

public class atv6 {
    public static void main(String[] args) {
        Queue<Integer> fila = new LinkedList<>();
        Stack<Integer> pilha = new Stack<>();
        Random random = new Random();
        List<Integer> numeros = new ArrayList<>();

    
        for (int i = 0; i < 1000; i++) {
            numeros.add(random.nextInt(1000) + 1);    
            numeros.add((random.nextInt(1000) + 1) * -1); 
        }

     
        Collections.shuffle(numeros);
        fila.addAll(numeros);

        while (!fila.isEmpty()) {
            int primeiroDaFila = fila.peek();

            if (primeiroDaFila > 0) {
               
                pilha.push(fila.poll());
            } else {
            
                fila.poll();
                if (!pilha.isEmpty()) {
                 
                    System.out.println("Número retirado da pilha: " + pilha.pop());
                } else {
                    System.out.println("Tentativa de remover da pilha, mas ela está vazia.");
                }
            }
        }
    }
}