

package EjerciciosWord.Ej123.Ejercicio2;

import java.util.Random;

public class Círculo {

    private double radio;

    public Círculo(){
        Random random = new Random();
        radio= random.nextInt(5,20);
    }

    public double getRadio(){
        return radio;
    }

    public double diámetro(){
        return radio*2;
    }

    public double perímetro(){
        return radio*(2*Math.PI);
    }

    public double area(){
        return Math.pow(radio, 2)*Math.PI;
    }

    public String toString(){
        return String.valueOf(radio);
    }

}
