public class PilaHistorial {

    private NodoHistorial tope;


    public PilaHistorial() {

        tope = null;

    }


    public void push(NodoHistorial nuevo) {

        if (nuevo == null) {
            return;
        }


        nuevo.setAbajo(tope);
        tope = nuevo;

    }


    public NodoHistorial pop() {

        if (tope == null) {

            return null;

        }


        NodoHistorial eliminado = tope;
        tope = tope.getAbajo();

        eliminado.setAbajo(null);

        return eliminado;

    }


    public boolean estaVacia() {

        return tope == null;

    }


    public void mostrar() {

        if (tope == null) {

            System.out.println("No hay clientes atendidos");
            return;

        }


        System.out.println(
            "\n--- HISTORIAL DE ATENDIDOS ---"
        );


        NodoHistorial actual = tope;


        while (actual != null) {

            System.out.println(
                "Turno: " + actual.getTurno()
                + " | Nombre: " + actual.getNombre()
            );


            actual = actual.getAbajo();

        }

    }

}