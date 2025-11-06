import java.time.LocalDateTime;

public class Main {
   public static void main(String[] args){
      CanalEnvio canalSMS = new CanalSMS();
      CanalEnvio canalEmail = new CanalEmail();
      Notificacion notificacionUrgente = new NotificacionUrgente(canalSMS);
      Notificacion notificacionInformativa = new NotificacionInformativa(canalEmail);
      Notificacion notificacionRecordatorio = new NotificacionRecordatorio(canalEmail, LocalDateTime.now());

      System.out.println("---- Enviando Notificaciones ----");
      notificacionUrgente.notificar("CUIDE SU CEREBRO");
      notificacionInformativa.notificar("Clase virtual, asista al Meet.");
      notificacionRecordatorio.notificar("Entrega de proyecto final");
   } 
}
