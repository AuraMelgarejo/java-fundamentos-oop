/*
 * Ejecicio 15 del capítulo 7 
 *
 * Descripción: El siguiente programa permite ingresar 10 némeros enteros e identifica los numeros que se repiten,
 * y luego imprime los némeros de forma decreciente sin repetir los números identificados
 *
 */

package Chapter_7;
import java.util.Scanner;
import java.util.Arrays;

public class Exercise7_15 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese los elementos del array (10 elementos): ");
        int[] numeros = new int[10];
        
        for(int indice = 0; indice < numeros.length; indice++) {
            numeros[indice] = entrada.nextInt();
        }

        int[] numerosSinDuplicado = eliminaDuplicados(numeros);

        System.out.println(Arrays.toString(numerosSinDuplicado));

        entrada.close();
    }   

    public static int[] eliminaDuplicados(int[] numeros) {

        int[] numerosOrdenados = new int[cantidadElementos(numeros)];

        for(int indiceNumeros = 1, indiceOrdenado = 0; indiceNumeros < numeros.length; indiceNumeros++) {
            if(numeros[indiceNumeros] != numeros[indiceNumeros-1]) {
                numerosOrdenados[indiceOrdenado] = numeros[indiceNumeros - 1];
                indiceOrdenado++;
            }
        }
        return numerosOrdenados;
    }

    public static int cantidadElementos(int[] numeros) { 
        //cuenta la cantidad de elementos sin repertir, esto para saber el tamaño del array
        //que va a contener los numeros sin duplicar
        Arrays.sort(numeros);
        int cantidad = 1;
        for(int indice = 1; indice < numeros.length; indice++) {
            if(numeros[indice] != numeros[indice - 1])
            cantidad++;
        }
        System.out.println("Array sin eliminación y ordenado: " + Arrays.toString(numeros));
        return cantidad;
    }
}
