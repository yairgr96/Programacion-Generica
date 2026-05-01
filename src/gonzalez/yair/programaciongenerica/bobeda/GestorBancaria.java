package gonzalez.yair.programaciongenerica.bobeda;

public class GestorBancaria <T extends CuentaBancaria>{

    private T cuentaGestionada;

    public GestorBancaria(T cuentaGestionada) {
        this.cuentaGestionada = cuentaGestionada;
    }

    public void imprimirVoucher(){
        cuentaGestionada.mostrarDatos();
    }
}

