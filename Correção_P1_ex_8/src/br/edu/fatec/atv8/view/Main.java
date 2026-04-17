package br.edu.fatec.atv8.view;
import br.edu.fatec.atv8.model.Farmacia;
public class Main {
	public static void main(String[] args) {
		String nm[] = {"Dipirona","Ritalina","Dorflex"};
		int dVenc[] = {15,3,2};
		double p[] = {9.99,29.58,16.55};
		Farmacia farmaciaUm = new Farmacia(nm, dVenc, p);
		
		farmaciaUm.MostrarMedicamentos();
		

		System.out.println("--------------------------------------------------");
		System.out.println("Media Vencimento: " +farmaciaUm.mediaVenc());
		System.out.println("--------------------------------------------------");
		
		farmaciaUm.proxVenc();
		
		farmaciaUm.descVenc();

		farmaciaUm.vender(1);

		farmaciaUm.MostrarMedicamentos();

		
		
	}
}
