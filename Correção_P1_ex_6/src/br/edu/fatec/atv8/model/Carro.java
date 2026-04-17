package br.edu.fatec.atv8.model;

/*Crie uma classe chamada Carro. Para este protótipo inicial, utilize modificadores de acesso públicos para os
seguintes atributos: marca (ex: Toyota, Ford), modelo (ex: Corolla, Fiesta), ano (ano de fabricação).*/
public class Carro {


	public String marca;
	public String modelo;
	public int ano;
	
	public Carro(String ma, String mo, int an) {
		this.marca = ma;
		this.modelo = mo;
		this.ano = an;
	}
	
	
	@Override
	public String toString() {
		return "Marca:" + marca + ", Modelo:" + modelo + ", Ano:" + ano ;
	}
	
}
