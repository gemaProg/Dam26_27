package EjerciciosWord.Ej0v2.Cristian;

import java.util.Arrays;
import java.util.Scanner;

public class OperacionesArrays {
    public static void cargararray(int[] array) {
        Scanner teclado = new Scanner(System.in);
        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un numero: ");
            array[i] = teclado.nextInt();
        }
    }

    public static void listararray(int[] array) {
        //System.out.println(Arrays.toString(array));
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    public static void ordenarray(int[] array) {
        //Arrays.sort(array);
        boolean intercambio = true;
        while (intercambio) {
            intercambio = false;
            for (int j = 0; j < array.length - 1; j++) {
                if (array[j] > array[j + 1]) {
                    intercambio = true;
                    int aux = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = aux;
                }
            }
        }
    }

    public static double mediaarray(int[] array) {
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            suma = suma + array[i];
        }
        double media = (double) suma / array.length;
        return media;
    }

    public static int[] arrayinvert(int[] array) {
        int[] copia = new int[array.length];
        /*for (int i = 0; i < array.length; i++) {
            copia[i] = array[array.length - 1 - i];
        }*/
        for (int i = 0, j= array.length-1; i < array.length; i++, j--) {
            copia[i] = array[j];
        }
        return copia;
    }

    public static boolean buscarnum(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            if (num == array[i]) {
                return true;
            }
        }
        return false;
    }

    public static boolean buscarnum2(int[] array, int num) {
        boolean respuesta = false;
        for (int i = 0; i < array.length && !respuesta; i++) {
            if (num == array[i]) {
                respuesta = true;
            }
        }
        return respuesta;
    }
}


