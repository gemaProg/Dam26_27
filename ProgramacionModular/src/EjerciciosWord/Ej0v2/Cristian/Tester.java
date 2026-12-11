package EjerciciosWord.Ej0v2.Cristian;

import java.util.Scanner;
public class Tester {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el tamaño del array: ");
        int tam = teclado.nextInt();
        int[] array = new int[tam];
        OperacionesArrays.cargararray(array);
        OperacionesArrays.listararray(array);
        OperacionesArrays.ordenarray(array);
        System.out.println("ARRAY ORDENADO");
        OperacionesArrays.listararray(array);
        double media = OperacionesArrays.mediaarray(array);
        System.out.println("La media es: " + media);
        int[] copia = OperacionesArrays.arrayinvert(array);
        System.out.println("ARRAY INVERTIDO: ");
        OperacionesArrays.listararray(copia);
        System.out.println("Introduce el numero que quieres buscar: ");
        int num = teclado.nextInt();
        System.out.println(OperacionesArrays.buscarnum(array, num));
    }
}
