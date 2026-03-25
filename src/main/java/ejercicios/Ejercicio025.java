package ejercicios;

import java.util.Scanner;

public class Ejercicio025 {
	
	//COMPLETAR METODO
	public void numerosPrimosHastaN() {
		Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número N: ");
        int N = sc.nextInt();
        
        System.out.println("Números primos hasta " + N + ":");
        for (int i = 2; i <= N; i++) {
            if (esPrimo(i)) {
                System.out.println(i);
            }
        }
        
        sc.close();
    }
	
	//COMPLETAR METODO
	private boolean esPrimo(int n) {
		if (n <= 1) return false;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Ejercicio025 ejercicio = new Ejercicio025();
        ejercicio.numerosPrimosHastaN();
    }
}
