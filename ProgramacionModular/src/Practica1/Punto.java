package Practica1;

public class Punto {

    private double uno;
    private double dos;

    public Punto(){
        uno=10;
        dos=20;
    }

    public Punto(double otrouno, double otrodos){
        uno=otrouno;
        dos=otrodos;
    }

    public double getUno() {
        return uno;
    }
    public double getDos() {
        return dos;
    }

    public double calcularDistanciaDesde (Punto otroPunto){
        return Math.sqrt(Math.pow(otroPunto.uno-this.uno,2) + Math.pow(otroPunto.dos-this.dos,2));
    }

    @Override
    public String toString() {
        return uno + " y " + dos;
    }

}
