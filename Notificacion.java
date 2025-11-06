public abstract class Notificacion {
    CanalEnvio canal;

    public Notificacion(CanalEnvio canal){
        this.canal = canal;
    }

    public abstract void notificar(String mensaje);

    
}
