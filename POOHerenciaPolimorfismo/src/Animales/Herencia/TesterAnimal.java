package Animales.Herencia;

public class TesterAnimal {
    public static void main(String[] args) {
        Animal animal = new Animal();
        System.out.println(animal.getFecha());
        System.out.println(animal);
        /*Tarea:
        1. Crear gatos con arenero random (grande/mediano/pequeño)
        2. Desarrollar clase León
        3. Desarrollar otra clase que represente otro animal
        4. Probar en el tester a crear gatos, leones, y una lista de ellos

        */
        Gato gato = new Gato();
        System.out.println(gato);


    }
}
