package ProgramacionModular.ej2HugoC;

import java.util.Scanner;

public class ej2HugoC {
    public static void listarPares() {
        int num = 100;
        int count = 0;
        while (count <= num) {
            Salida.imprimeNumero(count);
            count = count + 2;
        }
    }

    public static void mostrarNumerosRango() {
        int N, M, Count;
        Salida.imprimeTexto("Introduce el valor de N: ");
        N = Entrada.dameEntero();
        Salida.imprimeTexto("Introduce el valor de M: ");
        M = Entrada.dameEntero();
        if (N < M) {
            for (Count = N + 1; Count < M; Count++) {
                Salida.imprimeTexto(Count + " ");
            }
        }
    }

    public static void mostrarNumerosRangoIntervalo(int N, int M) {
        int Count, Save;
        if (N > M) {
            Save = N;
            N = M;
            Count = M;
        }
        for (Count = M - 1; Count > N; Count--) {
            Salida.imprimeTexto(Count + " ");
        }
    }

    public static void mostrarNumerosRangoIntervalov2(int N, int M, int Y) {
        int count = 1;
        int save = 1;
        if (M < N) {
            count = M;
            while (count < N) {
                Salida.imprimeNumero(count);
                count = count + Y;
            }
        } else if (N < M) {
            save = N;
            while (save < M) {
                Salida.imprimeNumero(save);
                save = save + Y;
            }
        }
    }

    public static void mostrarNumerosRangoIntervalov2() {
        int N, M, Y;
        Scanner lector = new Scanner(System.in);
        System.out.println("Introduce el valor de N: ");
        N = lector.nextInt();
        System.out.println("Introduce el valor de M: ");
        M = lector.nextInt();
        System.out.println("Introduce el valor de Y: ");
        Y = lector.nextInt();
        mostrarNumerosRangoIntervalov2(N, M, Y);
    }

    public static void main(String[] args) {
        int opcion;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("Introduce una opción: ");
            opcion = lector.nextInt();
            System.out.println();
            switch (opcion) {
                case 1:
                    listarPares();
                    break;
                case 2:
                    mostrarNumerosRango();
                    break;
                case 3:
                    Salida.imprimeTexto("Introduce número");
                    int num1 = Entrada.dameEntero();
                    Salida.imprimeTexto("Introduce número");
                    int num2 = Entrada.dameEntero();
                    mostrarNumerosRangoIntervalo(num1, num2);
                    break;
                case 4:
                    mostrarNumerosRangoIntervalov2();
                    break;
                case 5:
                    System.out.println("Adios");
            }
        } while (opcion != 5);

    }

}
