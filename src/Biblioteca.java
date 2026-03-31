import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nome;
    private List<Livro> livros;
    private List<Emprestimo> emprestimos;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    // Agregação
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    // Empréstimo (composição)
    public void emprestarLivro(Livro livro, Leitor leitor) {
        if (livro.isEmprestado()) {
            System.out.println("Livro já está emprestado.");
            return;
        }

        Emprestimo emp = new Emprestimo(livro, leitor);
        emprestimos.add(emp);
        livro.setEmprestado(true);

        System.out.println("Empréstimo realizado com sucesso.");
    }

    public void devolverLivro(Livro livro) {
        for (Emprestimo emp : emprestimos) {
            if (emp.getLivro() == livro && emp.isAtivo()) {
                emp.devolver();
                System.out.println("Livro devolvido.");
                return;
            }
        }

        System.out.println("Empréstimo não encontrado.");
    }
}