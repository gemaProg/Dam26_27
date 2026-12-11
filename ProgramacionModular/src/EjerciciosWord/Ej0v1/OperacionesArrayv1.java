package EjerciciosWord.Ej0v1;

import java.util.Arrays;
import java.util.Random;

public class OperacionesArrayv1 {
    //atributos
    private int[] lista;
    //constructores
    public OperacionesArrayv1(){
        lista = new int[10];
    }
    public OperacionesArrayv1(int tamanyo){
        lista = new int[tamanyo];
    }
    //getter
    public int[] getLista(){
        return lista;
    }
    //setter
    public void setLista(int [] lista){
        this.lista = lista;
    }
    public String toString (){
        return Arrays.toString(lista);
    }
    public void cargarArray(){
        Random random = new Random();
        for (int i = 0; i < lista.length; i++) {
            lista[i] = random.nextInt(-50,50);
        }
    }
    public void imprimirArray(){
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i]+ " ");
        }
    }
}
