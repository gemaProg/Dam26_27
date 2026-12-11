package EjerciciosWord.Ej0v2.Cristian.OtroEjemplo;
import java.util.Arrays;
import java.util.Random;

public class OperacionesArray {
    private int[] numeros;

    public OperacionesArray(){
        numeros = new int[10];
    }

    public OperacionesArray(int tamanyo){
        numeros = new int[tamanyo];
    }

    public int[] getNumeros(){
        return numeros;
    }

    public void setNumeros(int[] numeros){
        this.numeros = numeros;
    }

    public String toString(){
        return Arrays.toString(numeros);
    }

    public void cargararray(){
        Random random = new Random();
        for (int i = 0; i < numeros.length ; i++) {
            numeros[i] = random.nextInt(-50, 50);
        }
    }

    public void imprimirarray(){
        for (int i = 0; i < numeros.length ; i++)
            System.out.println(numeros[i] + " ");
    }

    public void ordenararray(){
        Arrays.sort(numeros);
    }

    public double calcularmedia(){
        double suma = 0;
        for (int i = 0; i < numeros.length; i++){
            suma = suma + numeros[i];
        }
        return suma / numeros.length;
    }

    public int[] invertirarray(){
        int[] invertido = new int[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            invertido[i] = numeros[numeros.length - 1 - i];
        }
        return  invertido;
    }
}


