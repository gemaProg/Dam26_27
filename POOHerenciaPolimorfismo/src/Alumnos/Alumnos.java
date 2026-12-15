package Alumnos;

import java.util.Arrays;

public class Alumnos {
    // atributo array de alumnos
    private Alumno[] dam1;
    private String aula;

    public Alumnos(){
        dam1 = new Alumno[30];
        for (int i = 0; i < dam1.length; i++) {
            dam1[i] = new Alumno();
        }
        aula= "B004";
    }

    /**
     *
     * @return
     */
    public Alumno[] getDam1(){
        return dam1;
    }

    /**
     * Buscar un hueco en el array e introducir al alumno
     * @param nuevo es el nuevo Alumno que debe ser agregado al array
     * @return true si hay hueco y han metido
     */
    public boolean agregarAlumno(Alumno nuevo){
        return false;
    }

    /**
     * Quita a un alumno random del array
     * @return
     */
    public boolean darBajaAlumnoRandom(){
        return false;
    }


    @Override
    public String toString() {
        return Arrays.toString(dam1);
    }
}
