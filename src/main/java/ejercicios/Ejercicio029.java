package ejercicios;

import java.util.Scanner;

public class Ejercicio029 {
	
	//COMPLETAR METODO
	public void secuenciaFibonacci() {
		Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el número de términos (N): ");
        int N = sc.nextInt();

        if (N <= 0) {
            System.out.println("Número de términos debe ser mayor que 0.");
        } else {
            int a = 0, b = 1;
            System.out.println("Secuencia Fibonacci:");
            for (int i = 1; i <= N; i++) {
                System.out.print(a + " ");
                int siguiente = a + b;
                a = b;
                b = siguiente;
            }
            System.out.println();
        }

        sc.close();
    }

    public static void main(String[] args) {
        Ejercicio029 ejercicio = new Ejercicio029();
        ejercicio.secuenciaFibonacci();
    }
}
