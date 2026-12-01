package ProgramacionModular.E1Exam;

import java.util.Scanner;


public class Ej1 {



    public static void main(String[] args) {
        /*Deberes finde:
            1. Aplicación que muestre un menú con 4 ejercicios de bucles con programación modular (métodos) en una sola clase
            2. Aplicación que muestre un menú con 4 ejercicios de bucles con programación modular (métodos) en varias clase
            3. Hacer los ejercicios del 1 al 3 del word Programación Modular del aula virtual tema 7.
         */
        Scanner scanner = new Scanner(System.in);
        int num;
        int n;
        do {
            System.out.print("Introduce una opción (1-2) y 3 para salir: ");
            num = scanner.nextInt();
            System.out.println();
            switch (num){
                case 1:
                    MetodosEjercicio1.ejercicio1();
                    break;
                case 2:
                    MetodosEjercicio1.ejercicio2();
                    break;
                case 3:
                    MetodosEjercicio1.ejercicio3();
                    break;
                case 4:
                    MetodosEjercicio1.ejercicio4();
                    break;
                case 5:
                    System.out.println("Adios!");
            }
        } while (num != 5);
    }
}
