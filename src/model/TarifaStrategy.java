package model;

public interface TarifaStrategy {
    double calcularMonto(double precioBase, int dias);
}
