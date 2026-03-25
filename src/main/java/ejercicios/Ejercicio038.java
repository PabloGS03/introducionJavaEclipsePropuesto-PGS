package ejercicios;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio038 {
	// COMPLETAR METODO: Genera numero aleatorio 1-50
    public int generarNumeroSecreto() {
    	Random rand = new Random();
        return rand.nextInt(50) + 1;
    }
    
    // COMPLETAR METODO: Compara intento con secreto y dice resultado
    public String comprobarIntento(int intento, int numeroSecreto) {
    	 if (intento < numeroSecreto) {
             return "El número es mayor.";
         } else if (intento > numeroSecreto) {
             return "El número es menor.";
         } else {
             return "¡Correcto! Has adivinado el número.";
         }
    }

    // COMPLETAR METODO: Funcion principal que usa ambos modulos
    public void adivinarNumero() {
    	Scanner sc = new Scanner(System.in);
        int numeroSecreto = generarNumeroSecreto();
        int intento;
        String mensaje;

        System.out.println("¡Adivina el número del 1 al 50!");

        do {
            System.out.print("Introduce tu intento: ");
            intento = sc.nextInt();
            mensaje = comprobarIntento(intento, numeroSecreto);
            System.out.println(mensaje);
        } while (intento != numeroSecreto);

        sc.close();
    }
    
    public static void main(String[] args) {
        Ejercicio038 ejercicio = new Ejercicio038();
        ejercicio.adivinarNumero();
    }
}
