package run;

public class CuentaBancaria {
    private String titular;
    private double monto;

    public CuentaBancaria() {
    }

    public CuentaBancaria(double monto, String titular) {
        this.monto = monto;
        this.titular = titular;
    }

    public void depositar ( double amountToDeposit) {
        if ( monto < 0 ) {
            System.out.println("El monto a depositar debe ser positivo");
        }
        this.monto += amountToDeposit;
    }

    public void retirar ( double amountToWithdraw) {
        if ( this.monto < amountToWithdraw ) {
            System.out.println("No hay suficiente fondos disponibles");
        }
        this.monto -= amountToWithdraw;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }
}
