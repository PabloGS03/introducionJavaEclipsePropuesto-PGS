package ejercicios;

import java.util.Scanner;

public class Ejercicio022 {
	
	//COMPLETAR METODO
	 void mostrarMenu() {
	        Scanner sc = new Scanner(System.in);
	        int opcion;
	        do {
	            System.out.println("=== MENÚ ===");
	            System.out.println("1. Sumar dos números");
	            System.out.println("2. Restar");
	            System.out.println("3. Multiplicar");
	            System.out.println("4. Dividir");
	            System.out.println("0. Salir");
	            System.out.print("Elige una opción: ");
	            opcion = sc.nextInt();

	            switch(opcion) {
	                case 1:
	                    procesarSuma(sc);
	                    break;
	                case 2:
	                    procesarResta(sc);
	                    break;
	                case 3:
	                    procesarMultiplicacion(sc);
	                    break;
	                case 4:
	                    procesarDivision(sc);
	                    break;
	                case 0:
	                    System.out.println("Saliendo...");
	                    break;
	                default:
	                    System.out.println("Número no válido");
	            }

	        } while(opcion != 0);

	        sc.close();
	    }
	 	
	 	//COMPLETAR METODO
	    private void procesarSuma(Scanner sc) {
	        System.out.print("Introduce el primer número: ");
	        int a = sc.nextInt();
	        System.out.print("Introduce el segundo número: ");
	        int b = sc.nextInt();
	        System.out.println("Resultado: " + (a + b));
	    }
	    
	    //COMPLETAR METODO
	    private void procesarResta(Scanner sc) {
	        System.out.print("Introduce el primer número: ");
	        int a = sc.nextInt();
	        System.out.print("Introduce el segundo número: ");
	        int b = sc.nextInt();
	        System.out.println("Resultado: " + (a - b));
	    }
	    
	    //COMPLETAR METODO
	    private void procesarMultiplicacion(Scanner sc) {
	        System.out.print("Introduce el primer número: ");
	        int a = sc.nextInt();
	        System.out.print("Introduce el segundo número: ");
	        int b = sc.nextInt();
	        System.out.println("Resultado: " + (a * b));
	    }
	    
	    //COMPLETAR METODO
	    private void procesarDivision(Scanner sc) {
	        System.out.print("Introduce el primer número: ");
	        int a = sc.nextInt();
	        System.out.print("Introduce el segundo número: ");
	        int b = sc.nextInt();
	        if(b != 0) {
	            System.out.println("Resultado: " + ((double)a / b));
	        } else {
	            System.out.println("Error: división entre 0");
	        }
	    }
    
    public static void main(String[] args) {
        Ejercicio022 ejercicio = new Ejercicio022();
        ejercicio.mostrarMenu();
    }
}
