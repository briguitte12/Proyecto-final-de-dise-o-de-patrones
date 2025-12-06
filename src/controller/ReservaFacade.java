package controller;
import model.*;
import java.util.ArrayList;
import java.util.List;
public class ReservaFacade {
    private List<NotificacionObserver> observadores = new ArrayList<>();

    public ReservaFacade() {
        System.out.println("FACHADA: Sistema de Reservas listo.");
    }

    public void registrarObservador(NotificacionObserver observer) {
        observadores.add(observer);
        System.out.println("FACHADA: Nuevo observador registrado.");
    }

    private void notificarObservadores(String mensaje) {
        for (NotificacionObserver obs : observadores) {
            obs.actualizar(mensaje);
        }
        System.out.println("FACHADA: Notificación enviada a todos los observadores.");
    }

    public Reserva realizarReservaCompleta(String tipoHabitacion, int dias, String tipoTarifa, String metodoPago, boolean conDesayuno, boolean conSpa) {
        System.out.println("\n--- INICIANDO PROCESO DE RESERVA COMPLETA (FACADE) ---");

        Habitacion habitacion = HabitacionFactory.crearHabitacion(tipoHabitacion);
        System.out.println("FACHADA: Habitacion '" + habitacion.getTipo() + "' creada.");
        double precioBase = habitacion.getPrecioBaseNoche();

        TarifaStrategy estrategia;
        switch (tipoTarifa.toLowerCase()) {
            case "findesemana":
                estrategia = new TarifaFinSemana();
                break;
            case "promocional":
                estrategia = new TarifaPromocional();
                break;
            case "estandar":
            default:
                estrategia = new TarifaEstandar();
                break;
        }
        double costoTotal = estrategia.calcularMonto(precioBase, dias);
        System.out.println("FACHADA: Costo total calculado: $" + String.format("%.2f", costoTotal));

        ProveedorPago proveedor;
        if (metodoPago.equalsIgnoreCase("tarjeta")) {
            proveedor = new TarjetaAdapter(new TarjetaAPI());
        } else if (metodoPago.equalsIgnoreCase("paypal")) {
            proveedor = new PayPalAdapter(new PayPalService());
        } else {
            System.err.println("Método de pago no soportado por el Adapter.");
            return null;
        }
        proveedor.procesar(costoTotal);
        System.out.println("FACHADA: Pago procesado.");

        Reserva.Builder builder = new Reserva.Builder(habitacion.getTipo(), dias, costoTotal, metodoPago);
        if (conDesayuno) {
            builder.conDesayuno();
        }
        if (conSpa) {
            builder.conSpa();
        }
        Reserva reserva = builder.build();
        System.out.println("FACHADA: Objeto Reserva construido con Builder.");

        String mensajeNotificacion = "Reserva #" + reserva.getIdReserva().substring(0, 8) + " completada. Total: $" + String.format("%.2f", costoTotal);
        notificarObservadores(mensajeNotificacion);

        System.out.println("--- PROCESO DE RESERVA FINALIZADO ---");
        return reserva;
    }
}
