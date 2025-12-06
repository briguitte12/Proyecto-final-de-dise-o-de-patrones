package model;

import java.util.UUID;

public class Reserva {
    private final String idReserva;
    private final String tipoHabitacion;
    private final int dias;
    private final double costoTotal;
    private final String metodoPago;
    private final boolean incluyeDesayuno;
    private final boolean incluyeSpa;

    private Reserva(Builder builder) {
        this.idReserva = UUID.randomUUID().toString();
        this.tipoHabitacion = builder.tipoHabitacion;
        this.dias = builder.dias;
        this.costoTotal = builder.costoTotal;
        this.metodoPago = builder.metodoPago;
        this.incluyeDesayuno = builder.incluyeDesayuno;
        this.incluyeSpa = builder.incluyeSpa;
    }

    public String getIdReserva() { return idReserva; }
    public String getMetodoPago() { return metodoPago; }
    public double getCostoTotal() { return costoTotal; }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva: " + idReserva.substring(0,8)+ '\'' +
                ", Habitacion:" + tipoHabitacion + '\'' +
                ", Dias: " + dias +
                ", costoTotal: " + String.format("%s", costoTotal) +
                ", metodoPago:'" + metodoPago + '\'' +
                ", Otros servicios: Desayuno (" + (incluyeDesayuno ? "si":"No") +
                ") Spa(" + (incluyeSpa ? "Si": "No") + ")}";
    }

    public static class Builder {
        private final String tipoHabitacion;
        private final int dias;
        private final double costoTotal;
        private final String metodoPago;

        private boolean incluyeDesayuno = false;
        private boolean incluyeSpa = false;

        public Builder(String tipoHabitacion, int dias, double costoTotal, String metodoPago) {
            this.tipoHabitacion = tipoHabitacion;
            this.dias = dias;
            this.costoTotal = costoTotal;
            this.metodoPago = metodoPago;
        }
        public Builder conDesayuno() {
            this.incluyeDesayuno = true;
            return this;
        }
        public Builder conSpa() {
            this.incluyeSpa = true;
            return this;
        }
        public Reserva build() {
            return new Reserva(this);
        }
    }
}
