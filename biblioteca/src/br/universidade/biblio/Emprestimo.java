package br.universidade.biblio;


public class Emprestimo {
  private Livro livro;
  private Usuario usuario;
  private String dataEmprestimo;
  private String dataDevolucao;

  public Emprestimo(Livro livro, Usuario usuario, String dataEmprestimo, String dataDevolucao) {
    this.livro = livro;
    this.usuario = usuario;
    this.dataEmprestimo = dataEmprestimo;
    this.dataDevolucao = dataDevolucao;
  }

  public void registrarEmprestimo() {
    System.out.println("Empréstimo registrado:");
    System.out.println("Livro: " + livro.getTitulo());
    System.out.println("Usuário: " + usuario.getNome());
    System.out.println("Data de Empréstimo: " + dataEmprestimo);
    System.out.println("Data de Devolução: " + dataDevolucao);
  }

  public void registrarDevolucao() {
    System.out.println("Livro devolvido:");
    System.out.println("Livro: " + livro.getTitulo());
    System.out.println("Usuário: " + usuario.getNome());
    System.out.println("Data de Devolução: " + dataDevolucao);
  }

  public void getInfo() {
    System.out.println("Informações do Empréstimo:");
    System.out.println("Livro: " + livro.getTitulo());
    System.out.println("Usuário: " + usuario.getNome());
    System.out.println("Data de Empréstimo: " + dataEmprestimo);
    System.out.println("Data de Devolução: " + dataDevolucao);
  }

  
}
