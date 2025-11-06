import java.time.LocalDateTime;

public class NotificacionRecordatorio extends Notificacion{
    LocalDateTime fecha;

    public NotificacionRecordatorio(CanalEnvio canal, LocalDateTime fecha){
        super(canal);
        this.fecha = fecha;
    }

    public void notificar(String mensaje){
        canal.enviar("Notificación Recordatorio de la fecha " + fecha.toString() +" : " + mensaje);
    }
}
