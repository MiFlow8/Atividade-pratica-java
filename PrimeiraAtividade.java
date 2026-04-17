package atividadePratica;

import java.util.Scanner;

public class PrimeiraAtividade {

	public static void main(String[] args) {
		
		// Variaveis
		float salario;
		float abono;
		float novoSalario;
		
		// Entrada de Dados
		Scanner leia = new Scanner(System.in);
		System.out.println("Digite o Salário: ");
		salario = leia.nextFloat();
		
		System.out.println("Digite o abono:");
		abono = leia.nextFloat();
		
		// Processamento dos Dados
		novoSalario = salario + abono; 
		
		// Saída de Dados
		System.out.println("Novo Salário: " + novoSalario);

	}

}
