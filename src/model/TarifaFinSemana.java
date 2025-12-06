package model;

public class TarifaFinSemana implements TarifaStrategy{
    private static final double RECARGO = 1.15; // 15% de recargo
    @Override
    public double calcularMonto(double precioBase, int dias) {
        System.out.println("STRATEGY: Aplicando Tarifa Fin de Semana (Recargo del 15%).");
        return (precioBase * dias) * RECARGO;
    }
}
