package br.edu.fatec.atv8.view;
import br.edu.fatec.atv8.model.Aluno;
/*2. Implementação do Sistema (Main)
No método principal, simule o cadastro de um aluno no sistema:
4. Instanciação: Crie um objeto da classe Aluno.
5. Configuração Segura: Utilize os métodos Setters para definir o nome, a matrícula e a nota final do
aluno.
6. Consulta de Dados: Utilize os métodos Getters para recuperar e exibir as informações no console de
forma organizada, como em um boletim escolar.*/
public class Main {
	
	public static void main(String[] args) {		
		Aluno alunoUm = new Aluno("Abner",1,1);

		alunoUm.setNome("Eduardo");
		alunoUm.setNotaFinal(7.5);
		
		System.out.println(alunoUm.getNome());
		System.out.println(alunoUm.getMatricula());
		System.out.println(alunoUm.getNotaFinal());
	}
	
	
	
	

}
