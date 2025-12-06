package model;

public class TarifaPromocional implements TarifaStrategy{
    private static final double DESCUENTO = 0.80; // 20% de descuento
    @Override
    public double calcularMonto(double precioBase, int dias) {
        System.out.println("STRATEGY: Aplicando Tarifa Promocional (Descuento del 20%).");
        return (precioBase * dias) * DESCUENTO;
    }
}
