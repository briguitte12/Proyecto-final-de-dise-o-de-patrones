package model;

public class HabitacionIndividual implements Habitacion {
    @Override
    public String getTipo() {
        return "Individual";
    }
    @Override
    public double getPrecioBaseNoche() {
        return 75.0;
    }
}
