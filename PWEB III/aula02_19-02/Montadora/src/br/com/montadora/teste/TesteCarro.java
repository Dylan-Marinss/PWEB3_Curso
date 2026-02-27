package br.com.montadora.teste;

import br.com.montadora.model.Carro;

public class TesteCarro {

	public static void main(String[] args) {
		
		Carro carro = new Carro();
		carro.setFabricante("Toyota");
		carro.setModelo("Corolla");
		carro.setModeloVolante("Volante bimassa");
		carro.setTipoCarro("Sedan");
		carro.setPreco(148.322);
		
		System.out.println("Fabricante do carro: " + carro.getFabricante() + "\nO Modelo do carro: " + carro.getModelo() + 
				"\nO Modelo do volante é: " + carro.getModeloVolante());
		System.out.println("O Tipo do carro é: " + carro.getTipoCarro());
		System.out.println("O Preço do carro é: " + carro.getPreco());

	}

}
