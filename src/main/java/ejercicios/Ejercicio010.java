package ejercicios;

public class Ejercicio010 {
	
	//COMPLETAR METODO
	public void mostrarFor() {
        int n=1;
        for(int i=0; i<100 ; i++) {
        	System.out.println(n);
        	n++;
        }
    }
	
	//COMPLETAR METODO
    public void mostrarWhile() {
        int n=1;
        while(n<=100) {
        	System.out.println(n);
        	n++;
        }
    }
    
  //COMPLETAR METODO
    public void mostrarDoWhile() {
        int n = 1;
        do {
        	System.out.println(n);
        	n++;
        }while(n<=100);
    }

    public static void main(String[] args) {
    	Ejercicio010 ejercicio010 = new Ejercicio010();
    	ejercicio010.mostrarFor();
    	ejercicio010.mostrarWhile();
    	ejercicio010.mostrarDoWhile();
    }
}
