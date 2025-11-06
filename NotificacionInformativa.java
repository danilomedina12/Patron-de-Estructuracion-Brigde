public class NotificacionInformativa extends Notificacion{
    
    public NotificacionInformativa(CanalEnvio canal){
        super(canal);
    }

    public void notificar(String mensaje){
        canal.enviar("Notificación Informativa: " + mensaje);
    }
}
