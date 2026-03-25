package ejercicios;

import java.util.Scanner;

public class Ejercicio037 {
	
	//COMPLETAR METODO
	public void contarRepeticiones() {
		Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números quieres introducir? ");
        int n = sc.nextInt();

        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        boolean[] yaContado = new boolean[n];

        System.out.println("Repeticiones de cada número:");
        for (int i = 0; i < n; i++) {
            if (!yaContado[i]) {
                int contador = 1;
                for (int j = i + 1; j < n; j++) {
                    if (numeros[i] == numeros[j]) {
                        contador++;
                        yaContado[j] = true;
                    }
                }
                System.out.println(numeros[i] + " se repite " + contador + " veces");
            }
        }

        sc.close();
    }
    
    public static void main(String[] args) {
        Ejercicio037 ejercicio = new Ejercicio037();
        ejercicio.contarRepeticiones();
    }
}
