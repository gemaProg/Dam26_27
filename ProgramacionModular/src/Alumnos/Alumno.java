package Alumnos;

import java.util.Random;

public class Alumno {
    //nombre, apellidos, nif
    private String nombre;
    private String apellidos;
    private String nif;
    public static final String [] listaNombresAlumnos = {"David", "Ashley", "Deyvid", "Miguel", "Ainoa", "Sebastián", "Daniel Perez", "Julián", "Gabriel", "Hugo Coloma", "Juanjo", "Ivana", "Ayala", "Daniel Calvo", "Bruno", "Mohamed", "Daniel Sandoval", "Alex", "Cristian", "Hugo Parrón", "Iván", "Raúl", "Pablo", "Luis"};
    public static final String [] listaApellidosAlumnos = {"uno", "dos", "tres", "cuatro"};
    //constructores

    public Alumno(String nombre, String apellidos, String nif){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nif = nif;
    }
    public Alumno(){
        Random random = new Random();
        this.nombre = listaNombresAlumnos[random.nextInt(0,listaNombresAlumnos.length)];
        this.apellidos = listaApellidosAlumnos[random.nextInt(0, listaApellidosAlumnos.length)];
        long nifAuxiliar = random.nextInt(1000000, 999999999);
        char letra = (char)(random.nextInt('A','Z'+1));
        nif = String.valueOf(nifAuxiliar) + letra;


    }
    //getter
    public String getNombre(){
        return nombre;
    }
    public String getApellidos(){
        return apellidos;
    }
    public String getNif(){
        return nif;
    }
    //setter
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String toString(){
        return "Nombre: "+ nombre + "-Apellidos:" + apellidos + "-nif:"+ nif+"\n";
    }
}
