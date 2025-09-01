package run;

public class ejercicio5 {
    public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();
        estudiante.nombre = "MAr";
        estudiante.matricula = "1234";
        estudiante.nota = 69.9;

        System.out.println(estudiante.approve());

    }
}
