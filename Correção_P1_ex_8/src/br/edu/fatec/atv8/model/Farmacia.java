package br.edu.fatec.atv8.model;
/*1. Estrutura de Dados (A Classe Farmacia)
A classe deve gerenciar três vetores sincronizados por índice:
• Um array de String chamado nomesMedicamentos;
• Um array de int chamado diasParaVencimento;
• Um array de double chamado precos.
2. Funcionalidades de Gestão (Métodos)
Você deve implementar os seguintes processos operacionais:
7. Mostrar todos os medicamentos, seus preços e dias restantes para vencimento.
8. Calcular a média de dias para vencimento de todos os medicamentos.
9. Identificar quais medicamentos estão próximos de vencer (ex.: menos de 5 dias).
10. Aplicar automaticamente um desconto de 50% para medicamentos que estão próximos de vencer.
11. Vender um medicamento, removendo-o do array.*/
public class Farmacia {
	private String nomesMedicamentos[];
	private int diasParaVencimento[];
	private double precos[];
	
	public Farmacia(String nm[], int dVen[], double p[]) {
		this.nomesMedicamentos = nm;
		this.diasParaVencimento = dVen;
		this.precos = p;
		
	}
	
	public void MostrarMedicamentos(){
		for(int i = 0 ; i < nomesMedicamentos.length; i++) {
			if (nomesMedicamentos[i] != "") {
				this.MostrarMedicamento(i);
			}

		}
		
	}
	
	public void MostrarMedicamento(int i){
		System.out.println("--------------------------------------------------");
		System.out.println("Indice: " + i);
		System.out.println("Nome: " + this.nomesMedicamentos[i]);
		System.out.println("Vencimento em " + this.diasParaVencimento[i] + " Dias");
		System.out.println("Preço: " + this.precos[i]);
		System.out.println("--------------------------------------------------");
	}
	
	public int mediaVenc() {
		int total = 0;
		
		for(int i = 0 ; i < nomesMedicamentos.length; i++) {
			total += this.diasParaVencimento[i];
		}
		return total/this.diasParaVencimento.length;
	}
	
	public void proxVenc() {
		System.out.println("=+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+=");
		System.out.println("Estão próximos de vencer: ");
		
		for(int i = 0 ; i < nomesMedicamentos.length; i++) {	
			if(this.diasParaVencimento[i] < 5 ) {
				this.MostrarMedicamento(i);
			}
				
		}
		System.out.println("=+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+==+=+=");
		
	}
	
	public void descVenc() {
		for(int i = 0 ; i < nomesMedicamentos.length; i++) {	
			if(this.diasParaVencimento[i] < 5 )
				this.precos[i] *= 0.5;
		}
	} 
	

	
	public void vender(int idx) {
		this.nomesMedicamentos[idx] += " - Indisponivel";
		}
	} 
	
	
