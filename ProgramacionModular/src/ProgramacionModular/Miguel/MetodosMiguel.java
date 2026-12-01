
package ProgramacionModular.Miguel;

public class MetodosMiguel {

    public static int calc(char op, int a, int b) {
        int total = 0;
        switch (op) {
            case '+':
                total = a + b;
                break;
            case '*':
                total = a * b;
                break;
            case '/':
                total = a / b;
                break;
            case '-':
                if (a>b)
                    total = a - b;
                else
                    total = b - a;
                break;
            default:
                total = -1;
        }
        return total;
    }

    public static String calcTexto(char op, int a, int b) {
        int total = 0;
        String salida="";
        switch (op) {
            case '+':
                total = a + b;
                break;
            case '*':
                total = a * b;
                break;
            case '/':
                total = a / b;
                break;
            case '-':
                if (a>b)
                    total = a - b;
                else
                    total = b - a;
                break;
            default:
                salida= "Error";
        }
        if (salida.equalsIgnoreCase(""))
            salida=String.valueOf(total);
        return salida;
    }

    public static int countSumNums(int limit){
        int sum = 0;
        for(int i = 1; i <= limit; i++){
            sum += i;
        }
        return sum;
    }
}
