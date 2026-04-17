package atividadePratica;

import java.util.Scanner;

public class SegundaAtividade {

	public static void main(String[] args) {
		
		// Variaveis 
		Float nota1;
		Float nota2;
		Float nota3;
		Float nota4;
		Float media;
		
		// Entradas de Dados
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite nota1: ");
		nota1 = leia.nextFloat();
		
		System.out.println("Digite nota2: ");
		nota2 = leia.nextFloat();
		
		System.out.println("Digite nota3: ");
		nota3 = leia.nextFloat();
		
		System.out.println("Digite nota4: ");
		nota4 = leia.nextFloat();
		
		// Processamento
		media = (nota1 + nota2 + nota3 + nota4)/4;
		
		// Saída de Dados
		System.out.println("Media Final" + media);
		
		

	}

}
