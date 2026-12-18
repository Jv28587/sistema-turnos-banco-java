public class ColaBanco {

    private ClienteBase frente;


    public ColaBanco() {

        frente = null;

    }


    public void insertar(ClienteBase nuevo) {

        if (nuevo == null) {
            return;
        }


        if (frente == null) {

            frente = nuevo;
            return;

        }


        if (nuevo.getPrioridad() < frente.getPrioridad()) {

            nuevo.setSiguiente(frente);
            frente = nuevo;
            return;

        }


        ClienteBase actual = frente;


        while (actual.getSiguiente() != null &&
               actual.getSiguiente().getPrioridad() <= nuevo.getPrioridad()) {

            actual = actual.getSiguiente();

        }


        nuevo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(nuevo);

    }


    public ClienteBase sacar() {

        if (frente == null) {

            return null;

        }


        ClienteBase atendido = frente;
        frente = frente.getSiguiente();
        atendido.setSiguiente(null);

        return atendido;

    }


    public boolean estaVacia() {

        return frente == null;

    }


    public ClienteBase getFrente() {

        return frente;

    }


    public void mostrar() {

        if (frente == null) {

            System.out.println("Fila vacia");
            return;

        }


        ClienteBase actual = frente;


        System.out.println("\n--- FILA DEL BANCO ---");


        while (actual != null) {

            String tipo;


            if (actual.getPrioridad() == 1) {

                tipo = "VIP";

            } else if (actual.getPrioridad() == 2) {

                tipo = "Preferente";

            } else {

                tipo = "Normal";

            }


            System.out.println(
                "Turno " + actual.getTurno()
                + " | " + actual.getNombre()
                + " | " + tipo
            );


            actual = actual.getSiguiente();

        }

    }

}