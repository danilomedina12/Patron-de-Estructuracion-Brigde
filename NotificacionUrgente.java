public class NotificacionUrgente extends Notificacion{
    
    public NotificacionUrgente(CanalEnvio canal){
        super(canal);
    }

    public void notificar(String mensaje){
        canal.enviar("URGENTE: " + mensaje);
    }
}
