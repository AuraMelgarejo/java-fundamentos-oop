/*
 * Ejecicio 13 del capítulo 7 
 *
 * Descripción: el siguiente programa obtiene un número random que está dentro de un argumento
 *
 */

package Chapter_7;
public class Exercise7_13 {
    public static void main(String[] args) {

        int numeroRandom = obtenerRandom(new int[]{3, 4, 65, 23, 6, 4, 6, 672, 29, 54});
        System.out.println("Número random: " + numeroRandom);
    } 

    public static int obtenerRandom(int... numbers) {

        return numbers[(int)(Math.random() * (numbers.length))];

    }
}