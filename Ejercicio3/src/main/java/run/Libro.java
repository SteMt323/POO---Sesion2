package run;

public class Libro {
    String titulo;
    String autor;
    int numPaginas;

    public String descriptionBook()
    {
        return String.format("Titulo: %s\nAutor: %s\nPaginas: %d", titulo, autor, numPaginas);
    }
}
