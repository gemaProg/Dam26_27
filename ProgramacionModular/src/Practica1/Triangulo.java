package Practica1;

public class Triangulo {

    private Punto verticeA;
    private Punto verticeB;
    private Punto verticeC;

    public Triangulo(){
        verticeA = new Punto(1 ,5);
        verticeB = new Punto(9, 7);
        verticeC = new Punto(5, 2);
    }

    public Triangulo(Punto vertice1, Punto vertice2, Punto vertice3){
        verticeA = vertice1;
        verticeB = vertice2;
        verticeC = vertice3;
    }

    public Triangulo(double t1, double t2, double t3, double t4, double t5, double t6){
        verticeA = new Punto(t1, t2);
        verticeB = new Punto(t3, t4);
        verticeC = new Punto(t5, t6);
    }

    public Punto getVerticeA() {
        return verticeA;
    }
    public Punto getVerticeB() {
        return verticeB;
    }
    public Punto getVerticeC() {
        return verticeC;
    }

    public double calcularDistanciaDesde(Punto trincalo){
        return verticeA.calcularDistanciaDesde(trincalo);
    }

    public double calcularArea(){
        double ab = verticeA.calcularDistanciaDesde(verticeB);
        double bc = verticeB.calcularDistanciaDesde(verticeC);
        double ca = verticeC.calcularDistanciaDesde(verticeA);

        double sp = calcularPerimetro()/2;
        return Math.sqrt(sp*(sp-ab)*(sp-bc)*(sp-ca));
    }

    public double calcularPerimetro(){
        return verticeA.calcularDistanciaDesde(verticeB)+ verticeB.calcularDistanciaDesde(verticeC)+ verticeC.calcularDistanciaDesde(verticeA);
    }


}
