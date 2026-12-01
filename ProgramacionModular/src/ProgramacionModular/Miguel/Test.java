package ProgramacionModular.Miguel;



public class Test {
    public static void main(String[] args) {
        int salida = MetodosMiguel.calc('?',10,10);
        if (salida==-1)
            System.out.println("Error");
        else
            System.out.println(salida);

        System.out.println(MetodosMiguel.calcTexto('+',20,30));

        /*System.out.println(fn.isNumber("A"));

        System.out.println(fn.isNumber(fn.calc('+', 2, 4)));

        System.out.println(fn.countSumNums(3));*/
    }
}
