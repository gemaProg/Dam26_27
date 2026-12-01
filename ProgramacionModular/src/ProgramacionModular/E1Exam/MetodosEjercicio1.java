package ProgramacionModular.E1Exam;

import java.util.Random;
import java.util.Scanner;

public class MetodosEjercicio1 {
    public static void ejercicio1(){
        Scanner scanner = new Scanner(System.in);
        int n;
        int abundante = 0;
        do {
            System.out.println("Introduce algún número (0 para terminar): ");
            n = scanner.nextInt();
            if (n != 0) {
                int suma = 0;
                for (int i = n/2; i >= 1; i--) {
                    if (n % i == 0){
                        suma+=i;
                    }
                }
                if (n < suma) {
                    abundante++;
                }
            }
        } while (n != 0);
        System.out.println();
        System.out.println("Has introducido "+ abundante +" abundantes.");
    }
    public static void ejercicio3(){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Introduce cuántos números random quieres que genere");
        int cantidad = scanner.nextInt();
        System.out.println("Introduce límite inferior");
        int limInferior = scanner.nextInt();
        System.out.println("Introduce límite superior");
        int limSuperior = scanner.nextInt();
        int contador=0;
        for (int i = 0; i < cantidad; i++) {
            int aleatorio = random.nextInt(0,100);
            System.out.println(aleatorio+ " ");
            if (aleatorio>=limInferior && aleatorio<=limSuperior)
                contador++;
        }
        System.out.println("El cociente "+ contador+ "/" +cantidad+ "="+ (float)contador/cantidad);
    }
    public static void ejercicio4(){
        Random random= new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce cuántas letras random quieres que genere");
        int cantidad = scanner.nextInt();
        int vocal=0;
        for (int i = 0; i < cantidad; i++) {
            char aleatorio = (char)random.nextInt('A', 'Z');
            System.out.println((char) aleatorio + " ");
            if (aleatorio=='A' || aleatorio=='E')//...
                vocal++;
        }
        System.out.println("Hay tantas vocales"+vocal);
    }
    public static void ejercicio2(){
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Introduce un número: ");
        n = scanner.nextInt();
        char suma = 'A';
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(suma);
                suma++;
                if (suma == 'D'){
                    suma = 'A';
                }
            }
            suma = 'A';
            System.out.println();
        }

    }

}
