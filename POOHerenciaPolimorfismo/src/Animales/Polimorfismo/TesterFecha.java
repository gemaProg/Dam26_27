package Animales.Polimorfismo;

import java.util.Scanner;

public class TesterFecha {
    public static void main(String[] args) {
        String texto = new String();
        Scanner scanner = new Scanner(System.in);

        Fecha fecha1 = new Fecha();
        Fecha fecha2 = new Fecha(4,12,2026);

        System.out.println(fecha2.getDia()+ "/"+fecha2.getMes()+"/"+fecha2.getAnyo());
        System.out.println(fecha1.getDia()+ "/"+fecha1.getMes()+"/"+fecha1.getAnyo());
        System.out.println(fecha2);
        System.out.println(fecha1);
        System.out.println("Introduce fecha");
        int dia = scanner.nextInt();
        int mes  = scanner.nextInt();
        int anyo = scanner.nextInt();
        //Fecha fechaUsuario = new Fecha(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());
        Fecha fechaUsuario = new Fecha(dia, mes, anyo);
        System.out.println(fechaUsuario);
        for (int i = 0; i < 100 ; i++) {
            Fecha fecha = new Fecha();
            fecha.setAnyo(2000);
            System.out.println(fecha);

        }

    }
}
