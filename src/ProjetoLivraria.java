public class ProjetoLivraria {
    public static void main(String[] args) {
        Livro l1 = new Livro();
        Livro l2 = new Livro();

        l1.titulo = "Harry Potter";
        l1.numeroPaginas = 304;
        l1.anoPublicacao = 1997;
        l1.preco = 25.90;

        l2.titulo = "Senhor dos Aneis";
        l2.numeroPaginas = 500;
        l2.anoPublicacao = 1954;
        l2.preco = 59.90;

        System.out.println("Livro 1: " + l1.titulo + " - " + l1.preco);
        System.out.println("Livro 2: " + l2.titulo + " - " + l2.preco);

        l1.cadastrar();
        double frete = l2.calcFrete("66097-055");
        System.out.println("Frete: " + frete);
    }
}
