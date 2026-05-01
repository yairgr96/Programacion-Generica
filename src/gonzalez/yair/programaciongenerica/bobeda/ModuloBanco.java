package gonzalez.yair.programaciongenerica.bobeda;

public class ModuloBanco {

    public static void main(String[] args) {

        CuentaAhorro juan = new CuentaAhorro("Juan", 124354.99);
        CuentaInversion maria = new CuentaInversion("Maria", 50000);

        GestorBancaria<CuentaAhorro> j = new GestorBancaria<>(juan);
        GestorBancaria<CuentaInversion> m = new GestorBancaria<>(maria);

        j.imprimirVoucher();
        m.imprimirVoucher();
    }
}
