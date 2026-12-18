public class ClienteVIP extends ClienteBase {

    public ClienteVIP(String nombre, int turno) {

        super(nombre, 1, turno);

    }


    @Override
    public void atender() {

        System.out.println(
            "[VIP] Atendiendo con prioridad alta a "
            + nombre + " (Turno " + turno + ")"
        );

    }

}