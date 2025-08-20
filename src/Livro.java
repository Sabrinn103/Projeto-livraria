public class Livro {
    String titulo;
    int numeroPaginas;
    int anoPublicacao;
    double preco;

    void cadastrar() {
        System.out.println("Cadastrando no sistema...");
    }

    double calcFrete(String cep) {
        System.out.println("Calculando frete para o CEP: " + cep);
        return 10.0;
    }
}
