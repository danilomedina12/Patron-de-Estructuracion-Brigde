public class CanalSMS  implements CanalEnvio{
    
    public void enviar(String mensaje){
        System.out.println("Enviando SMS: " + mensaje);
    }
}
