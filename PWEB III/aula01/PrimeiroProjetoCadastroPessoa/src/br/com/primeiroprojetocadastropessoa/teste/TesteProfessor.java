package br.com.primeiroprojetocadastropessoa.teste;

import br.com.primeiroprojetocadastropessoa.model.Professor;

public class TesteProfessor {

	public static void main(String[] args) {
		//System.out.println("oi");
		Professor professor = new Professor ();
		professor.setNome("Valtin zero bala");
		professor.setIdade(89);
		professor.setSalario(5.00);
		
		System.out.println("O nome do professor é: " + professor.getNome() + "\nA idade do professor é: " + 
		professor.getIdade() + "\nO salario dele é: " + professor.getSalario());
		
		
	}

}
