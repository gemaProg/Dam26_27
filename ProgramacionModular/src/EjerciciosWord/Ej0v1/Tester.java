package EjerciciosWord.Ej0v1;

import EjerciciosWord.Ej0v2.OperacionesArray;

public class Tester {
    public static void main(String[] args) {
        OperacionesArrayv1 uno = new OperacionesArrayv1();
        OperacionesArrayv1 dos = new OperacionesArrayv1(5);
        OperacionesArrayv1 tres = new OperacionesArrayv1(20);
        uno.cargarArray();
        uno.imprimirArray();
        System.out.println();
        dos.imprimirArray();

    }
}
