package Alumnos;

public class Tester {
    public static void main(String[] args) {
        Alumno alumno = new Alumno();
        Alumno alumno1 = new Alumno("Juan", "Tobos", "112341234x");
        System.out.println(alumno);
        System.out.println(alumno1);
        alumno1.setNombre("Juana");
        System.out.println(alumno1);

    }
}
