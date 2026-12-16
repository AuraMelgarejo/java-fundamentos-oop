/*
 * Ejecicio 10 del capítulo 7 
 *
 * Descripción: El programa permite ingresar 10 numeros enteros, y luego identifica e imprime cual es el número
 * mayor y en que posición se encuentra según el orden que se le entregó
 *
 */ 
package Chapter_7;
import java.util.Scanner;
public class Exercise7_10 {
    public static void main(String[] args) {
        
        int[] numeros = ingresoDeNumeros();
        System.out.printf("Índice del mayor número: %d\nNúmero Mayor: %d",
                          indiceDelNumeroMayor(numeros), numeros[indiceDelNumeroMayor(numeros)]);
    }

    public static int[] ingresoDeNumeros() {
        Scanner entrada = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números: ");
        for(int i = 0; i < numeros.length; i++)
            numeros[i] = entrada.nextInt();
        entrada.close();
        return numeros;
    }

    public static int indiceDelNumeroMayor(int[] numeros) {
        int indiceMayor = 0, numeroMayor = 0;
        for(int i = 0; i < numeros.length; i++) {

            if(numeros[i] >= numeroMayor) {
                numeroMayor = numeros[i];
                indiceMayor = i;
            }
        }
        return indiceMayor;
    }

}