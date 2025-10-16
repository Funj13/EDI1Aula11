public class atv10 {

    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        long resultado = potenciaRecursiva(a, b);
        System.out.println(a + " elevado a " + b + " é: " + resultado); 
    }

    public static long potenciaRecursiva(int a, int b) {
      
        if (b == 0) {
            return 1;
        }
     
        else {
            return a * potenciaRecursiva(a, b - 1);
        }
    }
}