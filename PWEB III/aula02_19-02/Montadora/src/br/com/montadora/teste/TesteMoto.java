package br.com.montadora.teste;

import br.com.montadora.model.Moto;

public class TesteMoto {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Moto moto = new Moto();
		moto.setFabricante("Honda");
		moto.setModelo("CG-160");
		moto.setAdesivo("Adesivo Original da Honda");
		moto.setTransmissão("Corrente");
		
		System.out.println("Modelo da moto é: " +  moto.getModelo() + "\nO Fabricante é: " + moto.getFabricante() + 
				"\nAdesivo: " + moto.getAdesivo() + "\nTipo de trasmissão: " + moto.getTransmissão());
	}

}
