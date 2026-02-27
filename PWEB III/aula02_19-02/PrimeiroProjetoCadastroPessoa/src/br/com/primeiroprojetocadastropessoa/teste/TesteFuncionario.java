package br.com.primeiroprojetocadastropessoa.teste;

import javax.swing.JOptionPane;

import br.com.primeiroprojetocadastropessoa.model.Funcionario;

public class TesteFuncionario {
	public static void main(String[] args) {
		
		Funcionario funcionario = new Funcionario();
		funcionario.setSalario(Double.parseDouble(JOptionPane.showInputDialog("Digite seu salario: ")));
		funcionario.setCargo(JOptionPane.showInputDialog("Digite o seu cargo:"));
		funcionario.setNome(JOptionPane.showInputDialog("Digite o seu nome:"));
		funcionario.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade: ")));
		
		System.out.println("O nome do funcionario é: " + funcionario.getNome());
		System.out.println("O Salario do Funcionario é: " + funcionario.getSalario());
		System.out.println("O cargo do funcionario é: " + funcionario.getCargo());
		System.out.println("A idade do funcionario é: " + funcionario.getIdade());
		
	}
}
