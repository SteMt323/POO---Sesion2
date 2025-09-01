package run;

public class Estudiante {
    String nombre;
    String matricula;
    double nota;

    public String approve(){
        String estado = "";
        if (nota >= 70){
            estado = "APPROVED";
        }else{
            estado = "REJECTED";
        }
        return String.format("Estudiante: %s\nMatricula: %s\nEstado: %s", nombre, matricula, estado);
    }
}
