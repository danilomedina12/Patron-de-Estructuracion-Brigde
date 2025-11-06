public class CanalEmail implements CanalEnvio{
    public void enviar(String mensaje){
        System.out.println("Enviado email: " + mensaje);
    }
}
