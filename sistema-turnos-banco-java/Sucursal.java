import java.util.ArrayList;
import java.util.List;

public class Sucursal {

    private String nombre;
    private List<ClienteBase> clientes;


    public Sucursal(String nombre) {

        this.nombre = nombre;
        clientes = new ArrayList<>();

    }


    public String getNombre() {

        return nombre;

    }


    public void agregarCliente(ClienteBase cliente) {

        if (cliente != null) {

            clientes.add(cliente);

        }

    }


    public List<ClienteBase> getClientes() {

        return clientes;

    }


    public void mostrarClientes() {

        System.out.println("\n--- CLIENTES DE LA SUCURSAL ---");


        for (ClienteBase cliente : clientes) {

            System.out.println(
                cliente.getNombre()
                + " | Turno: "
                + cliente.getTurno()
            );

        }

    }

}