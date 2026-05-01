package gonzalez.yair.programaciongenerica.bobeda;

public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void mostrarDatos(){
        System.out.println("Titular: " + titular + " Saldo: " + saldo);
    }

}
