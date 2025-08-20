public class Cliente {
    String nome;
    String cpf;
    String email;

    void cadastrar() {
        System.out.println("Cliente cadastrado: " + nome);
    }

    void comprar(String livro) {
        System.out.println(nome + " comprou o livro " + livro);
    }
}
