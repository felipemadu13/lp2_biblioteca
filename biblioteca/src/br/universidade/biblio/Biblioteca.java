package br.universidade.biblio;
import java.util.List;

public class Biblioteca {
  private List<Usuario> usuarios;
  private List<Livro> livros;

  public Biblioteca(List<Usuario> usuarios, List<Livro> livros) {
    this.usuarios = usuarios;
    this.livros = livros;
  }

  public void adicionarLivro(Livro livro) {
    livros.add(livro);
  }

  public void adicionarUsuario(Usuario usuario) {
    usuarios.add(usuario);
  }

  public void listarLivros() {
    for (Livro livro : livros) {
      livro.getInfo();
      System.out.println("-----");
    }
  }

  public void listarUsuarios() {
    for (Usuario usuario : usuarios) {
      usuario.getInfo();
      System.out.println("-----");
    }
  }

}
