import java.util.Scanner;

public class SumaN {
    static int sumaNumeros(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumaNumeros(n - 1);
    }

    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        System.out.print("Ingrese un número : ");
        
        int numero = escaner.nextInt();
        int suma = sumaNumeros(numero);
        System.out.println("La suma del numero es : " + suma);
    }
}