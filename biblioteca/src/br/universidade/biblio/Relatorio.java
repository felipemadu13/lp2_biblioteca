package br.universidade.biblio;
import java.util.List;

public class Relatorio {

  public void gerarRelatorioEmprestimos(List<Emprestimo> emprestimos) {
    System.out.println("Relatório de Empréstimos:");
    for (Emprestimo emprestimo : emprestimos) {
      emprestimo.getInfo();
      System.out.println("-----");
    }
  }

}
