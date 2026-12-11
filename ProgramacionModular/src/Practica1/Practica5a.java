package Practica1;

public class Practica5a {
    public static void main(String[] args) {

        Punto punto = new Punto();
        Punto punta = new Punto(1, 3);
        Circulo culo = new Circulo(4, 7, 3);
        Triangulo angulo = new Triangulo();
        System.out.println();
        System.out.println("La distancia entre "+punto.getUno()+" y "+punto.getDos()+" es: "+punto.calcularDistanciaDesde(punto));

        System.out.println();
        System.out.println("Area circulo: "+culo.calcularArea());
        System.out.println("Perimetro circulo: "+culo.calcularPerimetro());
        System.out.println("Distancia desde circulo: "+culo.calcularDistanciaDesde(punta));

        System.out.println();
        System.out.println("Area triangulo: "+angulo.calcularArea());
        System.out.println("Perimetro triangulo: "+angulo.calcularPerimetro());
        System.out.println("Distancia desde triangulo: "+angulo.calcularDistanciaDesde(punto));


    }
}
