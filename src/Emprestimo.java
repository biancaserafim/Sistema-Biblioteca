import java.time.LocalDate;

public class Emprestimo {
    private Livro livro;
    private Leitor leitor;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Leitor leitor) {
        this.livro = livro;
        this.leitor = leitor;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = null;
    }

    public void devolver() {
        this.dataDevolucao = LocalDate.now();
        livro.setEmprestado(false);
    }

    public Livro getLivro() {
        return livro;
    }

    public boolean isAtivo() {
        return dataDevolucao == null;
    }
}