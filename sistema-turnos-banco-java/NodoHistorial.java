public class NodoHistorial {

    private String nombre;
    private int turno;
    private NodoHistorial abajo;


    public NodoHistorial(String nombre, int turno) {

        this.nombre = nombre;
        this.turno = turno;
        this.abajo = null;

    }


    public String getNombre() {

        return nombre;

    }


    public int getTurno() {

        return turno;

    }


    public NodoHistorial getAbajo() {

        return abajo;

    }


    public void setAbajo(NodoHistorial abajo) {

        this.abajo = abajo;

    }

}