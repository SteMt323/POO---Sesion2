package run;
import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CuentaBancaria cuenta = new CuentaBancaria("Duran", 3000);
        Validations validations = new Validations();


        while (true){
            String opcion = "";
            System.out.println("\n--- MENÚ INVENTARIO ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar saldo");
            System.out.println("3. Retirar Saldo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    System.out.println(cuenta.mostarSaldo());
                    validations.pausa(sc);
                    break;
                case "2":
                    System.out.println("Ingrese la cantidad a depositar: ");
                    double deposito = validations.inputsValidations(sc);
                    cuenta.depositar(deposito);
                    validations.pausa(sc);
                    break;
                case "3":
                    System.out.println("Ingrese la cantidad a retirar: ");
                    double cantidad = validations.inputsValidations(sc);
                    cuenta.retirar(cantidad);
                    validations.pausa(sc);
                    break;
                case "0":
                    System.out.println("Saliendo del sistema...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opcion invalida");
                    validations.pausa(sc);
                    break;
            }

        }

    }
}
