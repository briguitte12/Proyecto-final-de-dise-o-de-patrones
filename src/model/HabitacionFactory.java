package model;

public class HabitacionFactory {
    public static Habitacion crearHabitacion(String tipo) {
        switch (tipo.toLowerCase()) {
            case "individual":
                return new HabitacionIndividual();
            case "doble":
                return new HabitacionDoble();
            case "suite":
                return new HabitacionSuite();
            default:
                throw new IllegalArgumentException("Tipo de habitación no soportado: " + tipo);
        }
    }
}
