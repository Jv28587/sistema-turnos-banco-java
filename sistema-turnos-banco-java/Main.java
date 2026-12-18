public class Main {

    public static void main(String[] args) {

        BancoSistema banco = new BancoSistema();

        MenuBanco menu = new MenuBanco(banco);

        menu.iniciar();

    }

}