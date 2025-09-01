package run;

import java.util.Scanner;

public class Validations {
    public void pausa(Scanner sc) {
        System.out.println("Presiona Enter 2 veces para continuar...");
        sc.nextLine();
        sc.nextLine();
    }

    public double inputsValidations(Scanner sc) {
        if (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.println("Entrada invalida. Se asumira 0.");
            return 0;
        }
        double valor = sc.nextDouble();
        return valor;
    }
}
