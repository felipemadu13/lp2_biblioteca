package br.universidade.biblio;


public class Usuario {
  private String nome;
  private String matricula;
  private String curso; 


  public Usuario(String nome, String matricula, String curso) {
    this.nome = nome;
    this.matricula = matricula;
    this.curso = curso;
  }

  public void getInfo() {
    System.out.println("Nome: " + nome);
    System.out.println("Matrícula: " + matricula);
    System.out.println("Curso: " + curso);
  }

  public String getNome() {
    return nome;
  }
  
}
