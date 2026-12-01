package ProgramacionModular.ej2HugoC;

import java.util.Scanner;

public class Entrada {

    public static int dameEntero(){
        Scanner lector = new Scanner(System.in);
        return lector.nextInt();
      //  int numero = lector.nextInt();
      //  return numero;
    }

    public static String dameTexto(){
        Scanner lector = new Scanner(System.in);
        return lector.nextLine();
        //String texto = lector.nextLine();
        //return texto;

    }



}
