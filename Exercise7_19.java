/*
 * Ejecicio 19 del capítulo 7 
 *
 * Descripción: el siguiente programa permite al usuario ingresar una X cantidad de numeros enteros
 * y luego imprime si la lista de numeros ingresados esta o no en orden decreciente
 *
 */
package Chapter_7;
import java.util.Scanner;
public class Exercise7_19 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de elementos: ");
        int[] listaDeNumeros = new int[entrada.nextInt()];

        System.out.println("-----Ingrese los elementos de la lista -----");
        for(int indice = 0; indice < listaDeNumeros.length; indice++) {
            listaDeNumeros[indice] = entrada.nextInt();
        }

        System.out.println("La lista " + ((estaOrdenado(listaDeNumeros) == true)? "esta ordenada" : 
                            "no esta ordenada") +" decrecientemente");

        entrada.close();
        
    }

    public static boolean estaOrdenado(int[] listaDeNumeros) {

        boolean ordenado = true;
            for(int indice1 = 0, indice2 = 1; indice2 < listaDeNumeros.length; indice1++, indice2++) {

                if(listaDeNumeros[indice1] > listaDeNumeros[indice2]) {
                    continue;
                } else { 
                    ordenado = false;
                    break;
                }
                
            }
        return ordenado;
    }
}