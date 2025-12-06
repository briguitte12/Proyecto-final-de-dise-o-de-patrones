package model;

public class SMSNotification implements NotificacionObserver{
    @Override
    public void actualizar(String mensaje) {
        System.out.println("OBSERVER-SMS: Enviando SMS de alerta: " + mensaje);
    }
}
