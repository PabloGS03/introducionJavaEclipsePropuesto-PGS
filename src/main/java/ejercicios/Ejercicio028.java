package ejercicios;

import java.util.Scanner;

public class Ejercicio028 {
	
	private double saldo = 1000.0;  // Saldo inicial
	
	//COMPLETAR METODO
    public void cajeroAutomatico() {
    	Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== CAJERO AUTOMÁTICO ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    consultarSaldo();
                    break;
                case 2:
                    ingresarDinero(sc);
                    break;
                case 3:
                    retirarDinero(sc);
                    break;
                case 0:
                    System.out.println("Saliendo del cajero...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 0);

        sc.close();
    }
    
    //COMPLETAR METODO
    private void consultarSaldo() {
    	System.out.println("Saldo actual: " + saldo + " €");
    }
    
    //COMPLETAR METODO
    private void ingresarDinero(Scanner scanner) {
    	 System.out.print("Introduce cantidad a ingresar: ");
         double cantidad = scanner.nextDouble();
         if (cantidad > 0) {
             saldo += cantidad;
             System.out.println("Dinero ingresado. Nuevo saldo: " + saldo + " €");
         } else {
             System.out.println("Cantidad no válida.");
         }
    }
    
    //COMPLETAR METODO
    private void retirarDinero(Scanner scanner) {
    	 System.out.print("Introduce cantidad a retirar: ");
         double cantidad = scanner.nextDouble();
         if (cantidad > 0 && cantidad <= saldo) {
             saldo -= cantidad;
             System.out.println("Dinero retirado. Nuevo saldo: " + saldo + " €");
         } else {
             System.out.println("Cantidad no válida o saldo insuficiente.");
         }
    }

    public static void main(String[] args) {
        Ejercicio028 ejercicio = new Ejercicio028();
        ejercicio.cajeroAutomatico();
    }
    
}
