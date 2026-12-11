package Practica1;

public class test {
    public static void main(String[] args) {

        //  Punto

        Punto punto1 = new Punto();
        Punto punto2 = new Punto(1, 2);

        System.out.println(punto1.getUno());
        System.out.println(punto2.getUno());
        System.out.println();
        System.out.println(punto1.getDos());
        System.out.println(punto2.getDos());

        System.out.println();
        System.out.println(punto1.calcularDistanciaDesde(punto1));
        System.out.println(punto2.calcularDistanciaDesde(punto2));

        //  Circulo
        System.out.println();
        System.out.println("Circulo: ");
        System.out.println();

        Circulo circulo1 = new Circulo();
        Circulo circulo2 = new Circulo(9, 8, 7);

        Punto numero1 = circulo1.getCentro();
        System.out.println(numero1.getUno() + " y " + numero1.getDos());
        System.out.println(circulo1.getRadio());
        System.out.println(circulo1.getCentro().getUno());
        System.out.println();

        Punto numero2 = circulo2.getCentro();
        System.out.println(numero2.getUno() + " y " + numero2.getDos());
        System.out.println("titirori"+ circulo2.getCentro().toString());

        System.out.println();
        Circulo circula1 = new Circulo();
        System.out.println(circula1.calcularDistanciaDesde(numero1));
        System.out.println(circula1.calcularDistanciaDesde(numero2));
        System.out.println();
        System.out.println(circulo1.calcularArea());
        System.out.println(circulo1.calcularPerimetro());

        //  Triangulo
        System.out.println();
        System.out.println("Triangulo");
        System.out.println();

        Triangulo triangulo = new Triangulo();
        Triangulo triangula = new Triangulo(numero1, numero2, punto1);
        Triangulo trianculo = new Triangulo(1, 2, 3, 4, 5, 6);

        System.out.println(triangulo.getVerticeA());
        System.out.println(triangulo.getVerticeB());
        System.out.println(triangulo.getVerticeC());
        System.out.println();

        System.out.println(triangula.getVerticeA());
        System.out.println(triangula.getVerticeB());
        System.out.println(triangula.getVerticeC());
        System.out.println();

        System.out.println(trianculo.getVerticeA());
        System.out.println(trianculo.getVerticeB());
        System.out.println(trianculo.getVerticeC());
        System.out.println();

        System.out.println(trianculo.calcularDistanciaDesde(punto1));
        System.out.println();

        System.out.println(triangula.calcularArea());
        System.out.println();
    }
}
