public class BancoSistema {
    private ColaBanco cola;
    private PilaHistorial historial;

    private int contadorTurnos;


    public BancoSistema() {

        cola = new ColaBanco();
        historial = new PilaHistorial();
        contadorTurnos = 1;

    }


    public void agregarCliente(String nombre, int prioridad) {

        ClienteBase cliente = crearCliente(nombre, prioridad);

        if (cliente != null) {

            cola.insertar(cliente);

            System.out.println(
                "Cliente agregado correctamente. Turno: "
                + cliente.getTurno()
            );

        }

    }


    private ClienteBase crearCliente(String nombre, int prioridad) {

        int turno = contadorTurnos++;


        switch (prioridad) {

            case 1:
                return new ClienteVIP(nombre, turno);

            case 2:
                return new ClientePreferente(nombre, turno);

            case 3:
                return new ClienteNormal(nombre, turno);

            default:
                System.out.println("Prioridad invalida");
                return null;

        }

    }


    public void atenderCliente() {

        ClienteBase cliente = cola.sacar();


        if (cliente == null) {

            System.out.println("No hay clientes en espera");
            return;

        }


        cliente.atender();


        NodoHistorial registro =
                new NodoHistorial(
                    cliente.getNombre(),
                    cliente.getTurno()
                );


        historial.push(registro);

    }


    public void mostrarFila() {

        cola.mostrar();

    }


    public void mostrarHistorial() {

        historial.mostrar();

    }


    public void buscarCliente(String nombre) {

        ClienteBase actual = cola.getFrente();


        while (actual != null) {


            if (actual.getNombre()
                    .equalsIgnoreCase(nombre)) {


                System.out.println(
                    "Cliente encontrado"
                );

                System.out.println(
                    "Nombre: " + actual.getNombre()
                );

                System.out.println(
                    "Turno: " + actual.getTurno()
                );

                return;

            }


            actual = actual.getSiguiente();

        }


        System.out.println(
            "Cliente no encontrado"
        );

    }


    public void cancelarCliente(String nombre) {

        ClienteBase actual = cola.getFrente();
        ClienteBase anterior = null;


        while (actual != null) {


            if (actual.getNombre()
                    .equalsIgnoreCase(nombre)) {


                if (anterior == null) {

                    cola.sacar();

                } else {

                    anterior.setSiguiente(
                        actual.getSiguiente()
                    );

                }


                System.out.println(
                    "Cliente cancelado"
                );

                return;

            }


            anterior = actual;
            actual = actual.getSiguiente();

        }


        System.out.println(
            "Cliente no encontrado"
        );

    }

}