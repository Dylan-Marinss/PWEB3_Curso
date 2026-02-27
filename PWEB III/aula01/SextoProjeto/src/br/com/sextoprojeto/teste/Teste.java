package br.com.sextoprojeto.teste;

import javax.swing.JOptionPane;

public class Teste {

	public static void main(String[] args) {
		int idPro = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade do seu professor"));
		System.out.println("A idade do seu professor é: " + idPro);
		int idSua = Integer.parseInt(JOptionPane.showInputDialog("Digite a idade sua idade"));
		System.out.println("Sua idade é: " + idSua);
		
		int diferenca = idPro - idSua;
		System.out.println("A diferença de idade é: " + diferenca);
		
		if(diferenca > 10)
		{
			System.out.println("A diferença é grandona eihn fi slk ");
		}
		else
		{
			System.out.println("Ta fazendo o que na escola fiot, mais de 30 anos na cara");
		}

	}

}
