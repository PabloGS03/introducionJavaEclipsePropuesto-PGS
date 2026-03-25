package ejercicios;

import java.util.Scanner;

public class Ejercicio027 {
	
	//COMPLETAR METODO
	public void decimalABinario() {
		Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número decimal: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println("Binario: 0");
        } else {
            String binario = "";
            int numero = n;
            while (numero > 0) {
                int residuo = numero % 2;
                binario = residuo + binario;
                numero = numero / 2;
            }
            System.out.println("Binario: " + binario);
        }

        sc.close();
    }

    public static void main(String[] args) {
        Ejercicio027 ejercicio = new Ejercicio027();
        ejercicio.decimalABinario();
    }
}
