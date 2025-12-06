package model;

public class TarjetaAdapter implements ProveedorPago{
    private TarjetaAPI tarjetaAPI;

    public TarjetaAdapter(TarjetaAPI tarjetaAPI) {
        this.tarjetaAPI = tarjetaAPI;
    }

    @Override
    public void procesar(double monto) {
        System.out.println("ADAPTER: Adaptando pago con Tarjeta...");
        tarjetaAPI.cobrarConTarjeta(monto, "Reserva_Sheraton_" + System.currentTimeMillis());
    }
}
