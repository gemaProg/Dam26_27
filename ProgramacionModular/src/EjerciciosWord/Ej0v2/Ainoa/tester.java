package EjerciciosWord.Ej0v2.Ainoa;

public class tester {
    public static void main(String[] args) {
        int[]lista=new int[10];
        OperacionesArray.cargarArray(lista);
        OperacionesArray.printArray(lista);
        OperacionesArray.ordenarArray(lista);
        System.out.println();
        OperacionesArray.printArray(lista);
        System.out.println();
        System.out.println("la media de los numeros de tu array es "+OperacionesArray.mediaArray(lista));
        int[]listainversa=OperacionesArray.copiaInversa(lista);
        OperacionesArray.printArray(listainversa);
        int num=50;
        System.out.println("esta el numero "+num+" en la lista?"+(OperacionesArray.estaArray(lista,num)? "\nsí":"\nno"));
    }
}
