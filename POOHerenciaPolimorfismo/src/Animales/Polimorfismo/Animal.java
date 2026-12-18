package Animales.Polimorfismo;

import java.util.Random;

public abstract class Animal {
    //atributos son las características
    private String tipo; //raza, especie
    private String nombre;
    private Fecha fechaNacimiento;

    public static final String []nombres = {"Manchas","Bigotitos", "Garfield", "Dora"};

    //constructores
    public Animal(){
        //hacer random los tipos de los animales
        //array de tamaño 5 y que devuelva nombre aleatorio y tipo aleatorio
        Random random = new Random();
        tipo = "felino";
        nombre = nombres[random.nextInt(0,nombres.length)];
        fechaNacimiento = new Fecha();
    }

    public Animal(String tipo, String nombre, Fecha fechaNacimiento) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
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

    public abstract String hazRuido();

    @Override
    public String toString() {
        return this.getClass().getSimpleName()+"{" +
                "tipo= '" + tipo + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }
}
