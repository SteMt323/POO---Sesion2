package run;

public class ejercicio3 {
    public static void main(String[] args) {
        Libro libro = new Libro();
        libro.autor = "Mario";
        libro.titulo = "Orbital Scale";
        libro.numPaginas = 100;

        System.out.println(libro.descriptionBook());
    }
}
