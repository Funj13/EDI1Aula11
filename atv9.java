
import java.util.Arrays;
import java.util.List;

public class atv9 {

    public static void main(String[] args) {
        List<Integer> lista = Arrays.asList(1, 2, 3, 4);
        int resultado = somaRecursiva(lista);
        System.out.println("A soma dos elementos da lista " + lista + " é: " + resultado);
    }

    public static int somaRecursiva(List<Integer> lista) {
    
        if (lista.isEmpty()) {
            return 0;
        } else {
        
            int primeiroElemento = lista.get(0);
            List<Integer> restoDaLista = lista.subList(1, lista.size());
            return primeiroElemento + somaRecursiva(restoDaLista);
        }
    }
}