package model;

public class TarifaEstandar implements TarifaStrategy{
    @Override
    public double calcularMonto(double precioBase, int dias) {
        System.out.println("STRATEGY: Aplicando Tarifa Estándar.");
        return precioBase * dias;
    }
}
