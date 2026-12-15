package Alumnos;

import java.util.Arrays;

public class Alumnos {
    // atributo array de alumnos
    private Alumno[] dam1;
    private String aula;

    public Alumnos(){
        dam1 = new Alumno[30];
        for (int i = 0; i < dam1.length/2; i++) {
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
        boolean agregado = false;
        for (int i = 0; i < dam1.length && agregado==false; i++) { //!agregado
            if (dam1[i] == null) {
                dam1[i] = nuevo;
                agregado = true;
            }
        }

        return agregado;
    }

    /**
     * Quita a un alumno random del array
     * @return
     */
    public boolean darBajaAlumno(){
        return false;
    }

    public boolean darBajaAlumno(String nif){
        boolean respuesta = false;
        for (int i = 0; i < dam1.length && !respuesta; i++) {
            if (dam1[i]!=null && dam1[i].getNif().equalsIgnoreCase(nif)==true) { //if (dam1[i].getNif().equalsIgnoreCase(nif))
                dam1[i] = null;
                respuesta = true;
            }
        }
        return respuesta;
    }
    //Gema: Pte. explicar equals
    public boolean darBajaAlumno(Alumno alumno){
       /* boolean respuesta = false;
        for (int i = 0; i < dam1.length; i++) {
            if (dam1[i]!=null && dam1[i].getNif().equalsIgnoreCase(alumno.getNif()) && dam1[i].getNombre().equalsIgnoreCase(alumno.getNombre()) && dam1[i].getApellidos().equalsIgnoreCase(alumno.getApellidos())) { //if (dam1[i].getNif().equalsIgnoreCase(nif))
                dam1[i] = null;
                respuesta = true;
            }
        }
        return respuesta;*/
        return darBajaAlumno(alumno.getNif(),alumno.getNombre(),alumno.getApellidos());
    }
    public boolean darBajaAlumno(String nif, String nombre, String apellidos){
        boolean respuesta = false;
        for (int i = 0; i < dam1.length; i++) {
            if (dam1[i]!=null && dam1[i].getNif().equalsIgnoreCase(nif) && dam1[i].getNombre().equalsIgnoreCase(nombre) && dam1[i].getApellidos().equalsIgnoreCase(apellidos)) { //if (dam1[i].getNif().equalsIgnoreCase(nif))
                dam1[i] = null;
                respuesta = true;
            }
        }
        return respuesta;
    }

    @Override
    public String toString() {
        return Arrays.toString(dam1);
    }

    public void listarAlumnos(){
        for (int i = 0; i < dam1.length; i++) {
            if (dam1[i]!=null)
                System.out.print(dam1[i]);
        }
    }
}
