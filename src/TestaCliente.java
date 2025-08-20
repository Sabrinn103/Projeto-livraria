public class TestaCliente {
    public static void main(String[] args) {
        Cliente c = new Cliente();
        c.nome = "Ana";
        c.cpf = "123.456.789-00";
        c.email = "ana@email.com";

        c.cadastrar();
        c.comprar("Dom Casmurro");
    }
}
