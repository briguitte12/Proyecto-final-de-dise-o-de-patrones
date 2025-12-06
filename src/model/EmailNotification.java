package model;

public class EmailNotification implements NotificacionObserver{
    @Override
    public void actualizar(String mensaje) {
        System.out.println("OBSERVER-EMAIL: Enviando correo de confirmación: " + mensaje);
    }
}
