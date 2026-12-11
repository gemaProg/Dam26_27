package EjerciciosWord.Ej0v2.Ainoa;

import java.util.Random;

public class OperacionesArray {
    public static void cargarArray(int [] array){
        for(int n=0;n<array.length;n++){
            array[n]= (int)(Math.random()*101);
        }
    }
    public static void printArray(int[]array){
        for(int n=0;n< array.length;n++){
            System.out.print(array[n]+" ");
        }
    }
    public static void ordenarArray(int []array){
        for(int n=0;n< array.length;n++){
            for(int m=n+1;m< array.length;m++){
                if(array[m]>array[n]){
                    int aux = array[n];
                    array[n]=array[m];
                    array[m]=aux;
                }
            }
        }
    }
    public static int mediaArray(int[]array){
        int suma=0;
        for(int n= 0;n<array.length;n++){
            suma=suma+array[n];
        }
        return suma/array.length;
    }
    public static int[] copiaInversa(int []array){
        int m=array.length-1;
        int[]copiaarray = new int[array.length];
        for(int n=0;n<array.length;n++,m--){
            copiaarray[n]=array[m];
        }
        return copiaarray;
    }
    public static boolean estaArray(int[]array,int busca){
        boolean esta=false;
        for (int n=0;esta==false && n<array.length;n++){
            if (array[n]==busca){
                esta=true;
            }
        }
        return esta;
    }
}
