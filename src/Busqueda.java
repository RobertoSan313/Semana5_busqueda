import java.util.Arrays;
import java.util.Random;

public class Busqueda {

    // Búsqueda Lineal
    public static int busquedaLineal(int[] arr, int valor) {
        int comparaciones = 0;
        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == valor) {
                System.out.println("Búsqueda Lineal: encontrado en índice " + i +
                        " con " + comparaciones + " comparaciones.");
                return i;
            }
        }
        System.out.println("Búsqueda Lineal: valor NO encontrado tras " + comparaciones + " comparaciones.");
        return -1;
    }

    // Búsqueda Binaria
    public static int busquedaBinaria(int[] arr, int valor) {
        int inicio = 0;
        int fin = arr.length - 1;
        int comparaciones = 0;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            comparaciones++;

            if (arr[medio] == valor) {
                System.out.println("Búsqueda Binaria: encontrado en índice " + medio +
                        " con " + comparaciones + " comparaciones.");
                return medio;
            } else if (arr[medio] < valor) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }

        System.out.println("Búsqueda Binaria: valor NO encontrado tras " + comparaciones + " comparaciones.");
        return -1;
    }

    public static void main(String[] args) {
        Random rand = new Random();

        // Generar arreglo de 20 números aleatorios entre 1 y 100
        int[] arr = new int[20];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(100) + 1;
        }

        // Imprimir arreglo original
        System.out.println("Arreglo original: " + Arrays.toString(arr));

        // Ordenar para búsqueda binaria
        Arrays.sort(arr);
        System.out.println("Arreglo ordenado: " + Arrays.toString(arr));

        // Probar con un valor que sí esté
        int valorExistente = arr[5]; // tomo un valor que está en el arreglo
        System.out.println("\nBuscando el valor existente: " + valorExistente);
        busquedaLineal(arr, valorExistente);
        busquedaBinaria(arr, valorExistente);

        // Probar con un valor que no esté
        int valorNoExistente = 101; // fuera del rango
        System.out.println("\nBuscando el valor NO existente: " + valorNoExistente);
        busquedaLineal(arr, valorNoExistente);
        busquedaBinaria(arr, valorNoExistente);
    }
}