package br.edu.fatec.atv8.model;
/*Especificações do Projeto1. A Classe de Modelo (Aluno)
A classe deve representar um aluno e proteger seus dados contra acessos externos diretos: Atributos
Privados: nome (String), matricula (int) e notaFinal (double). Métodos de Acesso: Implemente os métodos
para permitir a leitura e escrita controlada desses campos.*/
public class Aluno {
	private String nome;
	private int matricula;
	private double notaFinal;
	
	public Aluno(String nm, int ma, double nf){
		this.nome = nm;
		this.matricula = ma;
		this.notaFinal = nf;

	}
	
	public void setNome(String nome) {
		if(nome.length() >= 4) {
			this.nome = nome;
		}
		else {
			System.out.println("Não foi possivel alterar/definir o nome ");
		}
	}
	public void setMatricula(int matricula) {
		if(matricula >= 1) {
			this.matricula = matricula;
		}
		else {
			System.out.println("Não foi possivel alterar/definir a Matricula ");
		}
	}
	
	public void setNotaFinal(double notaFinal) {
		if(notaFinal >= 0 && notaFinal <= 10 ) {
			this.notaFinal = notaFinal;
		}
		else {
			System.out.println("Não foi possivel alterar/definir a Nota Final ");
		}
	}
	
	public String getNome() {
		return this.nome;
	}
	public int getMatricula() {
		return this.matricula;
	}
	public double getNotaFinal() {
		return this.notaFinal;
	}
	
	
}
