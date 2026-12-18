public class ClientePreferente extends ClienteBase {

    public ClientePreferente(String nombre, int turno) {

        super(nombre, 2, turno);

    }


    @Override
    public void atender() {

        System.out.println(
            "[Preferente] Atendiendo a "
            + nombre + " (Turno " + turno + ")"
        );

    }

}