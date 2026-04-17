package br.edu.fatec.atv8.view;
import br.edu.fatec.atv8.model.Carro;
/*2. Implementação no Método Principal (main)
No ponto de entrada do seu programa, simule a chegada de um novo veículo ao estoque realizando as
seguintes etapas:
1. Instanciação: Crie um objeto da classe Carro.
2. Entrada de Dados: Atribua valores a cada um dos atributos do objeto (ex: simule a chegada de um
Ford Ka 2022 ao estoque).
3. Relatório: Exiba no console as informações completas do veículo cadastrado, garantindo que o
gerente consiga visualizar todos os dados do carro.*/
public class Main {

	public static void main(String[] args) {
		Carro carroUm = new Carro("Ford","Ka",2022);
		Carro carroDois = new Carro("Renalt","Duster",2026);
		
		
		System.out.println(carroUm.modelo);
		System.out.println(carroDois);

	}

}
