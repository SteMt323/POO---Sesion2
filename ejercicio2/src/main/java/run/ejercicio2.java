package run;

public class ejercicio2 {
    public static void main(String[] args) {
        Car car = new Car();
        car.marca = "BMW";
        car.modelo = "M8-Competition";
        car.anio = 2021;

        System.out.println(car.mostrarDatos());
    }
}
