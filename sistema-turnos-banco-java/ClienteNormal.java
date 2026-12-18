public class ClienteNormal extends ClienteBase {

    public ClienteNormal(String nombre, int turno) {

        super(nombre, 3, turno);

    }


    @Override
    public void atender() {

        System.out.println(
            "[Normal] Atendiendo a "
            + nombre + " (Turno " + turno + ")"
        );

    }

}