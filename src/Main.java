public class Main {
    public static void main(String[] args) {

        Autor autor = new Autor("Machado de Assis", "machado@email.com", "Autor clássico");
        Livro livro = new Livro("Dom Casmurro", autor, 1899);
        Leitor leitor = new Leitor("Maria", "maria@email.com", "001");

        Biblioteca biblioteca = new Biblioteca("Central");

        biblioteca.adicionarLivro(livro);

        biblioteca.emprestarLivro(livro, leitor);
        biblioteca.devolverLivro(livro);
    }
}