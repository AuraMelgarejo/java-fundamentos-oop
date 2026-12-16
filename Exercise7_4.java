/*
 * Ejecicio 4 del capítulo 7 
 *
 * Descripción: El programa genera 100 letras minúsculas (caracteres) al azar, luego imprime la cantidad de veces que se
 * repiten cada letra.
 *
 */ 
package Chapter_7;
public class Exercise7_4 {
    public static void main(String[] args) {
        //Se crea el array con caracteres random
        char[] letras = arrayGenerado();

        System.out.println("Letras minúsculas generadas al azar son: ");
        printCaracteresRandom(letras);

        int[] contadorLetras = contabilizador(letras);

        System.out.println("\nLa repetición de cada letra es: ");
        printRepeticion(contadorLetras);
    }
    //asigna los elementos al array
    public static char[] arrayGenerado() {
        char[] a = new char[100];

        for(int i = 0; i < a.length; i++) {
            a[i] = caracterMinuRandom();
        }
        return a;
    }

    //Genera los elementos del array
    public static char caracterMinuRandom() {
        return (char)((Math.random() * ('z' - 'a' + 1)) + 'a');
    }

    //Imprime el array generado con elementos randoms
    public static void printCaracteresRandom(char[] a) {
        for(int i = 0; i < a.length; i++) {
           System.out.print(a[i] + " ");
        }
    }

    public static int[] contabilizador(char[] b) {

        int[] contador = new int[26];
        for(int i = 0; i < b.length; i++) {
            contador[b[i] - 'a'] ++;
        }
        return contador;
    }

    public static void printRepeticion(int[] c){
        
        int ascii = 'a', linea = 0;
        for(int i = 0; i < c.length; i++) {

            if(linea != 10) {
                System.out.print((char)ascii + ":" + c[i] + "\t");
            } else {
                System.out.print("\n" + (char)ascii + ":" + c[i] + "\t");
                linea = 0;
            }
            ascii++;
            linea++;
        }
    }
}