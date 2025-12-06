
package proyectodiseñopatrones;

import controller.ReservaFacade;
import model.EmailNotification;
import model.SMSNotification;
import model.Reserva;
import java.util.Scanner;

public class ProyectoDiseñoPatrones {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================================");
        System.out.println("        INICIANDO SISTEMA DE RESERVAS ROMM");
        System.out.println("==================================================");

        ReservaFacade sistemaReservas = new ReservaFacade();
        sistemaReservas.registrarObservador(new EmailNotification());
        sistemaReservas.registrarObservador(new SMSNotification());

        System.out.println("--- INGRESO DE DATOS PARA NUEVA RESERVA ---");

        System.out.print("1. Tipo de Habitación (Individual, Doble, Suite): ");
        String tipoHabitacion = scanner.nextLine();

        System.out.print("2. Número de Días de Estancia: ");
        int dias = scanner.nextInt();
        scanner.nextLine();

        System.out.print("3. Tipo de Tarifa (Estandar, FinDeSemana, Promocional): ");
        String tipoTarifa = scanner.nextLine();

        System.out.print("4. Método de Pago (Tarjeta, PayPal): ");
        String metodoPago = scanner.nextLine();

        System.out.print("5. Incluir Desayuno (Si/No): ");
        String inputDesayuno = scanner.nextLine();
        boolean conDesayuno = inputDesayuno.trim().equalsIgnoreCase("si");

        System.out.print("6. Incluir Acceso a Spa (Si/No): ");
        String inputSpa = scanner.nextLine();
        boolean conSpa = inputSpa.trim().equalsIgnoreCase("si");
        scanner.nextLine();

        System.out.println("--------------------------------------------------");
        Reserva reserva = sistemaReservas.realizarReservaCompleta(
                tipoHabitacion,
                dias,
                tipoTarifa,
                metodoPago,
                conDesayuno,
                conSpa
        );
        System.out.println("==================================================");
        if (reserva != null) {
            System.out.println(" RESERVA REALIZADA CON ÉXITO.");
            System.out.println(reserva);
        } else {
            System.out.println("ERROR: No se pudo completar la reserva. Verifique los datos.");
        }
        System.out.println("==================================================");

        scanner.close();
    }

}
