package run;

public class CuentaBancaria {
    String titular;
    double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String mostarSaldo() {
        return String.format("Titular: %s\nUsted posee de saldo: $%.2f", titular, saldo);
    }

    public void depositar(double deposito){
        this.saldo += deposito;
        System.out.println(String.format("Saldo depositado: %.2f\nSaldo actual: %.2f", deposito, this.saldo));
    }

    public void retirar(double retiro){
        double saldo_retiro = this.saldo - retiro;
        if (min_validation(saldo_retiro)){
        this.saldo -= retiro;
        System.out.println("Saldo retirado: " + retiro);
        }else{
            System.out.println("Saldo minimo alcanzado");
        }
    }

    public boolean min_validation(double saldo_actual){
        if (saldo_actual <= 3000){
            return false;
        }else{
            return true;
        }
    }
}
