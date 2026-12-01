package ProgramacionModular.Calculadora;

import java.util.Scanner;

public class Calculadora {

    public static int suma(int num1, int num2){
        /*int resultado = num1 + num2;
        return resultado;*/
        return num1+num2;
    }
    public static void resta(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce dos números");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        System.out.println(num1-num2);
    }
    public static int multiplicacion(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce dos números");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        return num1*num2;
    }
    public static void division(int num1, int num2){
        System.out.println(num1/num2);

    }

}
