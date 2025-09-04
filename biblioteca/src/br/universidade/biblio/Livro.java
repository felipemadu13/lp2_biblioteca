package br.universidade.biblio;
public class Livro {
  private String titulo;
  private String autor;
  private int ano;
  private boolean disponivel;

  public Livro(String titulo, String autor, int ano) {
    this.titulo = titulo;
    this.autor = autor;
    this.ano = ano;
    this.disponivel = true;
  }

  public void emprestar() {
    if (disponivel) {
      disponivel = false;
      System.out.println("Livro emprestado com sucesso!");
    } else {
      System.out.println("Livro indisponível para empréstimo.");
    }
  }

  public void devolver() {
    if (!disponivel) {
      disponivel = true;
      System.out.println("Livro devolvido com sucesso!");
    } else {
      System.out.println("Livro já está disponível.");
    }
  }

  public String getTitulo() {
    return titulo;
  }

  public void getInfo() {
    System.out.println("Título: " + titulo);
    System.out.println("Autor: " + autor);
    System.out.println("Ano: " + ano);
    System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
  }

}
