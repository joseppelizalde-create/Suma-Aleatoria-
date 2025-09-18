package Suma;

import java.util.Random;

class Hilo {
    private int min;
    private int max;
    private int numero;
    private int suma;
    private String nombre;
    
 // Constructor de la clase Hilo
    public Hilo(String nombre, int min, int max) {
        this.nombre = nombre;//nom del hilo
        this.min = min;
        this.max = max;
        this.suma = 0;
    }
    
 // Metodo para numero aleatorio y suma 
    public void aleatorio() {
        // Crea un objeto para generar numeros           genera un numero ale 
        Random rand = new Random();
        numero = rand.nextInt(max - min + 1) + min;
        System.out.println(nombre + " genero el numero: " + numero);

        System.out.print(nombre + " sumatoria: ");
        // h1: sumar desde 1 hasta numero
        if (min == 0) { 
            for (int i = 1; i <= numero; i++) {
                suma += i;
                System.out.print(i + (i < numero ? " + " : ""));
            }
            // h2: sumar desde 100 hasta un numero generado
        } else { 
            for (int i = min; i <= numero; i++) {
                suma += i;
                System.out.print(i + (i < numero ? " + " : ""));
            }
        }
        System.out.println(" = " + suma + "\n");
    }
   // Metodo para la  suma final del hilo 
    public int getSuma() {
        return suma;
    }
}
// Clase principal 
public class SumaAleatoria {
    public static void main(String[] args) {
    // Crear los "hilos" con sus rangos
    // H1 de 0 a 100
     Hilo h1 = new Hilo("h1", 0, 100);
     // H2 de 100 a 150
     Hilo h2 = new Hilo("h2", 100, 150);

  // ejecutar secuencialmente para que no se mezclen las sumatorias
   h1.aleatorio();
   h2.aleatorio();

    // mumar resultados 
    int total = h1.getSuma() + h2.getSuma();
    
    //mostara a pantalla 

    System.out.println("--- Suma final de h1 y h2  ---");
    System.out.println("Suma h1: " + h1.getSuma());
    System.out.println("Suma h2: " + h2.getSuma());
    System.out.println("Suma Total de h1 + h2: " + total);
    }
}
