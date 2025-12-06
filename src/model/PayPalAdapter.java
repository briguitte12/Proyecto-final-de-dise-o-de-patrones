package model;

public class PayPalAdapter implements ProveedorPago{
    private PayPalService payPalService;
    public PayPalAdapter(PayPalService payPalService) {
        this.payPalService = payPalService;
    }

    @Override
    public void procesar(double monto) {
        System.out.println("ADAPTER: Adaptando pago con PayPal...");
        payPalService.enviarTransaccion(monto);
    }
}
