package EjerciciosWord.Ej123.Ejercicio3;

public class Cuadrado {

    private double lado;

    public Cuadrado(){
        lado=10;
    }

    public double getLado(){
        return lado;
    }

    public double diagonal(){
        return lado*Math.sqrt(2);
    }

    public double perimetro(){
        return lado*4;
    }

    public double area(){
        return Math.pow(lado, 2);
    }

    public String toString(){
        return String.valueOf(lado);
    }
}
