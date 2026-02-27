package br.com.primeiroprojetocadastropessoa.teste;

import br.com.primeiroprojetocadastropessoa.model.Aluno;

public class TesteAluno {

	public static void main(String[] args) {

		Aluno aluno = new Aluno();
		aluno.setNome("Dylan");
		aluno.setIdade(19);
		aluno.setRm(251167);
		
		System.out.println("Nome do aluno: " + aluno.getNome() + "\nIdade do aluno é: " + aluno.getIdade() + "\nSeu Rm é: " + aluno.getRm());
		
		
	}

}
