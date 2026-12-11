package Practica1;

public class Circulo {

    private Punto centro;
    private double radio;

    public Circulo(){
        centro = new Punto(6, 7);
        radio= 33;
    }

    public Circulo(Punto centro, double radio){
        this.centro = centro;
        this.radio = radio;
    }

    public Circulo(double one, double two, double three){
        centro = new Punto(one, two);
        radio = three;
    }

    public Punto getCentro() {
        return centro;
    }

    public void setCentro(Punto centro) {
        this.centro = centro;
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }

    public double calcularDistanciaDesde(Punto punto) {
        return centro.calcularDistanciaDesde(punto);
    }

    public double calcularArea(){
        return Math.PI*(Math.pow(radio, 2));
    }

    public double calcularPerimetro(){
        return 2*Math.PI*radio;
    }

    @Override
    public String toString() {
        return "Circulo{" +
                "centro=" + centro +
                ", radio=" + radio +
                '}';
    }
}
