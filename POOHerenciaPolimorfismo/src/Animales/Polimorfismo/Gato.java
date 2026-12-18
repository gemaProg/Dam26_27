package Animales.Polimorfismo;

public class Gato extends Animal {
    private String arenero;


    public Gato() {
        super();
        arenero ="grande";
    }

    @Override
    public String hazRuido() {
        return "Miau";
    }

    public Gato(String tipo, String nombre, Fecha fechaNacimiento, String arenero) {
        super(tipo, nombre, fechaNacimiento);
        this.arenero = arenero;
    }

    public String getArenero() {
        return arenero;
    }

    public void setArenero(String arenero) {
        this.arenero = arenero;
    }

    @Override
    public String toString() {
        return super.toString() +
                " arenero='" + arenero + '\'' +
                '}';
    }
}
