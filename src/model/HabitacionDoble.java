package model;

public class HabitacionDoble implements Habitacion {
    @Override
    public String getTipo() {
        return "Doble";
    }
    @Override
    public double getPrecioBaseNoche() {
        return 120.0;
    }
}
