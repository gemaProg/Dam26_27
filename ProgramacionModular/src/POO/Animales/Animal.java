package POO.Animales;

import java.util.Random;

public class Animal {
    //atributos son las características
    private String tipo; //raza, especie
    private String nombre;
    private Fecha fechaNacimiento;
    public static String []nombres = {"Manchas","Bigotitos", "Garfield", "Dora"};

    //constructores
    public Animal(){
        //hacer random los tipos de los animales
        //array de tamaño 5 y que devuelva nombre aleatorio y tipo aleatorio
        Random random = new Random();
        tipo = "felino";
        nombre = nombres[random.nextInt(0,nombres.length)];
        fechaNacimiento = new Fecha();
    }
    //getter
    public String getNombre(){
        return nombre;
    }
    public String getTipo(){
        return tipo;
    }
    public Fecha getFecha(){
        return fechaNacimiento;
    }
    //setter-deberes

    //toString
    public String toString(){
        //Hacer un StringBuilder - deberes
        return tipo+ " "+ nombre + " "+ fechaNacimiento;
    }
}
