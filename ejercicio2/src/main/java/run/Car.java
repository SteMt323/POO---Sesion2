package run;

public class Car {
    String marca;
    String modelo;
    int anio;

    public String mostrarDatos()
    {
        return String.format("Marca: %s\nModelo: %s\nAño: %d.", marca, modelo, anio);
    }
}
