package ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Ejercicio026 {
	
	//COMPLETAR METODO
	public void gestorUsuarios() {
		Scanner sc = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
        String nombre;

        do {
            System.out.print("Introduce un nombre (o 'fin' para terminar): ");
            nombre = sc.nextLine();
            if (!nombre.equalsIgnoreCase("fin")) {
                nombres.add(nombre);
            }
        } while (!nombre.equalsIgnoreCase("fin"));

        if (nombres.isEmpty()) {
            System.out.println("No se introdujeron nombres.");
        } else {
            String nombreMasLargo = nombres.get(0);
            String nombreMasCorto = nombres.get(0);

            for (String n : nombres) {
                if (n.length() > nombreMasLargo.length()) nombreMasLargo = n;
                if (n.length() < nombreMasCorto.length()) nombreMasCorto = n;
            }

            System.out.println("Cantidad de nombres introducidos: " + nombres.size());
            System.out.println("Nombre más largo: " + nombreMasLargo);
            System.out.println("Nombre más corto: " + nombreMasCorto);
        }

        sc.close();
    }

    public static void main(String[] args) {
        Ejercicio026 ejercicio = new Ejercicio026();
        ejercicio.gestorUsuarios();
    }
}
