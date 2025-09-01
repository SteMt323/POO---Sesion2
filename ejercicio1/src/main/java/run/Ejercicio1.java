package run;

public class Ejercicio1 {

    public static void main(String[] args) {
        //Crate Object Persona
        Persona persona = new Persona();

        persona.nombre = "Gabirela";
        persona.edad = 25;

        System.out.println(persona.mostrarDatos());
    }
}
