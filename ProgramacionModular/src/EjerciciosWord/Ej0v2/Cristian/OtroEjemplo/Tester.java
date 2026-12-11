package EjerciciosWord.Ej0v2.Cristian.OtroEjemplo;

import java.util.Arrays;

public class Tester {
    public static void main(String[] args) {

        OperacionesArray uno = new OperacionesArray();

        uno.cargararray();

        System.out.println("Array original:");
        uno.imprimirarray();

        System.out.println("Array ordenado:");
        uno.ordenararray();
        uno.imprimirarray();

        System.out.println("Media del array:");
        System.out.println(uno.calcularmedia());

        System.out.println("Array invertido:");
        int[] invertido = uno.invertirarray();
        System.out.println(Arrays.toString(invertido));
    }
}
