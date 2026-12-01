package ProgramacionModular.Ej2Exam;

import java.util.Random;
import java.util.Scanner;

public class Ej2 {
    //Pendiente de hacer modularmente, sería similar al tres
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int [][] partes3 = new int[3][5];
        String [] nombres = new String[3];
        String [] semana = {"Lunes","Martes","Miercoles","Jueves","Viernes"};
        for (int i = 0; i < nombres.length; i++) {
            System.out.print("Introduce el nombre del amigo nº"+(i+1)+": ");
            nombres[i] = scanner.nextLine();
        }
        System.out.println("¿Quieres introducir los partes manualmente o aleatorio? (1- Manual 2- Aleatorio): ");
        int num = scanner.nextInt();
        if (num != 1 && num != 2){
            System.out.println("Opción inválida, solo se permite escribir 1 o 2.");
        } else {
            if (num == 1){
                for (int i = 0; i < partes3.length; i++) {
                    System.out.println(nombres[i]);
                    for (int j = 0; j < partes3[i].length; j++) {
                        System.out.print(semana[j]+": ");
                        partes3[i][j] = scanner.nextInt();
                        System.out.println();
                    }
                }
            } else {
                for (int i = 0; i < partes3.length; i++) {
                    for (int j = 0; j < partes3[i].length; j++) {
                        partes3[i][j] = random.nextInt(0,7);
                    }
                }
                for (int i = 0; i < partes3.length; i++) {
                    System.out.println(nombres[i]);
                    for (int j = 0; j < partes3[i].length; j++) {
                        System.out.println(semana[j]+" "+ partes3[i][j]);
                    }
                    System.out.println();
                }
            }
            int contador = -1;
            String persona = nombres[0];
            String dia = semana[0];
            for (int i = 0; i < partes3.length; i++) {
                for (int j = 0; j < partes3[i].length; j++) {
                    if (partes3[i][j] > contador){
                        contador = partes3[i][j];
                        persona = nombres[i];
                        dia = semana[j];
                    }
                }
            }
            System.out.println("La persona que mas partes ha obtenido es "+ persona +", el "+ dia +" con un total de "+ contador +" partes!");
            System.out.print("¿De que amigo quieres ordenar sus partes de mayor a menor? (1-"+ nombres[0]+" 2-"+nombres[1]+" 3-"+nombres[2]+"): ");
            int ordenar = scanner.nextInt();
            if (ordenar == 1 || ordenar == 2 || ordenar == 3){
                int [] copia = new int[partes3[ordenar-1].length];
                String [] copiasemana = new String[semana.length];
                for (int i = 0; i < copia.length; i++) {
                    copia[i] = partes3[ordenar-1][i];
                    copiasemana[i] = semana[i];
                }
                int cambio;
                do {
                    cambio = 0;
                    for (int i = 0; i < copia.length-1; i++) {
                        if (copia[i] > copia[i+1]){
                            int aux = copia[i];
                            copia[i] = copia[i+1];
                            copia[i+1] = aux;
                            cambio = 1;
                            String aux2 = copiasemana[i];
                            copiasemana[i] = copiasemana[i+1];
                            copiasemana[i+1] = aux2;
                        }
                    }
                } while (cambio != 0);
                System.out.println("Partes ordenados: ");
                for (int i = 0; i < copia.length; i++) {
                    System.out.println(copiasemana[i]+": "+copia[i]);
                }
            } else {
                System.out.println("Error, escribe 1, 2 o 3.");
            }
        }
    }
}