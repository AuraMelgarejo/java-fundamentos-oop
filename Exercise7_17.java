/*
 * Ejercicio 17 del capítulo 7 
 *
 * Descripción: El siguiente programa ordena de forma decreciente los puntajes de los alumnos,
 * también permite ingresar los nombres
 *
 */
package Chapter_7;
import java.util.Scanner;
import java.util.Arrays;
public class Exercise7_17{
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de alumnos: ");
        int cantidadAlumnos = entrada.nextInt();
        String[] nombresAlumnos = new String[cantidadAlumnos];
        int[] puntajesAlumanos = new int[cantidadAlumnos];

        System.out.println("------ Ingrese el nombre del alumno y su puntaje -----");
        for(int indice = 0; indice < cantidadAlumnos; indice++) {
            System.out.print("Nombre: ");
            nombresAlumnos[indice] = entrada.next();
            System.out.print("Puntaje: ");
            puntajesAlumanos[indice] = entrada.nextInt();
        }

        imprimirPuntajesDecreciente(nombresAlumnos, puntajesAlumanos);
        entrada.close();
        
    }

    public static void imprimirPuntajesDecreciente(String[] nombres, int[]puntajes) {
        Arrays.sort(puntajes);

        System.out.println("\n---Puntajes decreciente---");
        for(int indice = nombres.length - 1; indice >= 0; indice--) {
            System.out.printf("\nAlumno %s ---> %d", nombres[indice], puntajes[indice]);
        }
    }

}
