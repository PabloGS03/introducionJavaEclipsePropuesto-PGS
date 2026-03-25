package ejercicios;

import java.util.Scanner;

public class Ejercicio033 {
	
	//COMPLETAR METODO
	public void invertirArray() {
		Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números quieres introducir? ");
        int n = sc.nextInt();

        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        int[] invertido = new int[n];
        for (int i = 0; i < n; i++) {
            invertido[i] = numeros[n - 1 - i];
        }

        System.out.println("Array invertido:");
        for (int i = 0; i < n; i++) {
            System.out.print(invertido[i] + " ");
        }
        System.out.println();

        sc.close();
    }
    
    public static void main(String[] args) {
        Ejercicio033 ejercicio = new Ejercicio033();
        ejercicio.invertirArray();
    }
    
}
