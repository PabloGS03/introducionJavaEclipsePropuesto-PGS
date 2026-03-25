package ejercicios;

import java.util.Scanner;

public class Ejercicio034 {
	
	//COMPLETAR METODO
	public void buscarNumeroArray() {
		 Scanner sc = new Scanner(System.in);

	        System.out.print("¿Cuántos números quieres introducir? ");
	        int n = sc.nextInt();

	        int[] numeros = new int[n];
	        for (int i = 0; i < n; i++) {
	            System.out.print("Introduce el número " + (i + 1) + ": ");
	            numeros[i] = sc.nextInt();
	        }

	        System.out.print("Introduce el número a buscar: ");
	        int busqueda = sc.nextInt();

	        boolean encontrado = false;
	        for (int i = 0; i < numeros.length; i++) {
	            if (numeros[i] == busqueda) {
	                encontrado = true;
	                break;
	            }
	        }

	        if (encontrado) {
	            System.out.println("El número " + busqueda + " existe en el array.");
	        } else {
	            System.out.println("El número " + busqueda + " no existe en el array.");
	        }

	        sc.close();
    }
    
    public static void main(String[] args) {
        Ejercicio034 ejercicio = new Ejercicio034();
        ejercicio.buscarNumeroArray();
    }
    
}
