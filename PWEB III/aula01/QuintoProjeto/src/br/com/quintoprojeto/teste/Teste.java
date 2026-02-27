package br.com.quintoprojeto.teste;

import javax.swing.JOptionPane;

public class Teste {

	public static void main(String[] args) {
		
		String nome = JOptionPane.showInputDialog("Digite seu nome");
		
		System.out.println(nome);
		
		//int idade = JOptionPane.showInputDialog(idade); //Não vai dar certo por ser uma caixa de texto
		int idade = Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade"));
		
		System.out.println(idade);
		

	}

}
