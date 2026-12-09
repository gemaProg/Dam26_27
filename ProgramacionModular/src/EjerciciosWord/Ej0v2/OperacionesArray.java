package EjerciciosWord.Ej0v2;

import java.util.Arrays;
import java.util.Random;

public class OperacionesArray {

    public static int[] crearArray(int tamanyo){
        //return new int[tamanyo];
        int [] lista = new int[tamanyo];
        return lista;
    }
    public static void cargarArray(int [] lista){
        Random random = new Random();
        for (int i = 0; i < lista.length; i++) {
            lista[i] = random.nextInt(-50,50);
        }
    }

    public static void imprimirArray(int[] lista){
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i]+ " ");
        }
    }
}
