package br.universidade.biblio;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeDados {
  private List<Usuario> usuarios;
  private List<Livro> livros;
  private List<Emprestimo> emprestimos;

  public GerenciadorDeDados() {
    this.usuarios = new ArrayList<>();
    this.livros = new ArrayList<>();
    this.emprestimos = new ArrayList<>();
  }
  
  public void salvarLivro(Livro livro) {
    livros.add(livro);
  }

  public void salvarUsuario(Usuario usuario) {
    usuarios.add(usuario);
  }

  public void salvarEmprestimo(Emprestimo emprestimo) {
    emprestimos.add(emprestimo);
  }



  public List<Usuario> getUsuarios() {
    return usuarios;
  }

  public List<Livro> getLivros() {
    return livros;
  }

  public List<Emprestimo> getEmprestimos() {
    return emprestimos;
  }

  
}
