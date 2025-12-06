package model;

public class PayPalService {
    public void enviarTransaccion(double importe) {
        System.out.println("PayPalService: Iniciando transacción por importe de $" + importe);
        System.out.println("PayPalService: Transacción PayPal completada.");
    }
}
