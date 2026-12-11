package Alumnos;

public class Alumno {
    //nombre, apellidos, nif
    private String nombre;
    private String apellidos;
    private String nif;
    public static final String [] listaNombresAlumnos = {"David", "Ashley", "Deyvid", "Miguel", "Ainoa", "Sebastián", "Daniel Perez", "Julián", "Gabriel", "Hugo Coloma", "Juanjo", "Ivana", "Ayala", "Daniel Calvo", "Bruno", "Mohamed", "Daniel Sandoval", "Alex", "Cristian", "Hugo Parrón", "Iván", "Raúl", "Pablo", "Luis"};
    //constructores

    public Alumno(String nombre, String apellidos, String nif){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.nif = nif;
    }
    public Alumno(){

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
        return "Nombre: "+ nombre + "\nApellidos:" + apellidos + "\nnif:"+ nif;
    }
}
