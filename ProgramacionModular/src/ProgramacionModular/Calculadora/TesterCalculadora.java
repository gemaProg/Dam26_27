package ProgramacionModular.Calculadora;

public class TesterCalculadora {
    public static void main(String[] args) {
        System.out.println(Calculadora.suma(5,7));
        Calculadora.resta();
        int resultadoMultiplicacion = Calculadora.multiplicacion();
        System.out.println(resultadoMultiplicacion);
        Calculadora.division(10,2);


    }
}
