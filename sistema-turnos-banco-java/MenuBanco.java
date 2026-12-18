import java.util.Scanner;

public class MenuBanco {

    private BancoSistema banco;
    private Scanner sc;


    public MenuBanco(BancoSistema banco) {

        this.banco = banco;
        this.sc = new Scanner(System.in);

    }


    public void iniciar() {

        int opcion;


        do {

            System.out.println("\n===== BANCO =====");
            System.out.println("1. Agregar cliente");
            System.out.println("2. Atender cliente");
            System.out.println("3. Mostrar fila");
            System.out.println("4. Buscar cliente");
            System.out.println("5. Cancelar turno");
            System.out.println("6. Mostrar historial");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");


            opcion = sc.nextInt();
            sc.nextLine();


            switch (opcion) {

                case 1:

                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();

                    System.out.print(
                        "Prioridad (1 VIP, 2 Preferente, 3 Normal): "
                    );

                    int prioridad = sc.nextInt();
                    sc.nextLine();

                    banco.agregarCliente(nombre, prioridad);

                    break;


                case 2:

                    banco.atenderCliente();

                    break;


                case 3:

                    banco.mostrarFila();

                    break;


                case 4:

                    System.out.print("Nombre a buscar: ");
                    String buscar = sc.nextLine();

                    banco.buscarCliente(buscar);

                    break;


                case 5:

                    System.out.print("Nombre a cancelar: ");
                    String cancelar = sc.nextLine();

                    banco.cancelarCliente(cancelar);

                    break;


                case 6:

                    banco.mostrarHistorial();

                    break;


                case 7:

                    System.out.println("Saliendo del sistema...");

                    break;


                default:

                    System.out.println("Opcion invalida");

            }


        } while (opcion != 7);


        sc.close();

    }

}