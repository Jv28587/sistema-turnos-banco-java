public abstract class ClienteBase implements Atendible {

    protected String nombre;
    protected int prioridad;
    protected int turno;
    protected ClienteBase siguiente;


    public ClienteBase(String nombre, int prioridad, int turno) {

        this.nombre = nombre;
        this.prioridad = prioridad;
        this.turno = turno;
        this.siguiente = null;

    }


    public String getNombre() {
        return nombre;
    }


    public int getPrioridad() {
        return prioridad;
    }


    public int getTurno() {
        return turno;
    }


    public ClienteBase getSiguiente() {
        return siguiente;
    }


    public void setSiguiente(ClienteBase siguiente) {
        this.siguiente = siguiente;
    }


    public abstract void atender();

}