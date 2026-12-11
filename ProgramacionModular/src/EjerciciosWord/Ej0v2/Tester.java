package EjerciciosWord.Ej0v2;

public class Tester {
    public static void main(String[] args) {
        int [] lista = OperacionesArray.crearArray(10);
        OperacionesArray.cargarArray(lista);
        OperacionesArray.imprimirArray(lista);
        System.out.println();
        for (int i = 0; i <lista.length ; i++) {
            lista[i]=0;
        }
        OperacionesArray.imprimirArray(lista);
    }
}
