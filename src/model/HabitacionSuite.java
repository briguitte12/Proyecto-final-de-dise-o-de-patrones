package model;

public class HabitacionSuite implements Habitacion{
    @Override
    public String getTipo() {
        return "Suite";
    }
    @Override
    public double getPrecioBaseNoche() {
        return 250.0;
    }
}
