package model;

public class TarjetaAPI{
    public void cobrarConTarjeta(double cantidad, String referencia) {
        System.out.println("TarjetaAPI: Procesando cargo de $" + cantidad + " con referencia: " + referencia);
        System.out.println("TarjetaAPI: Pago con tarjeta exitoso.");
    }
}
