package atividadePratica;

import java.util.Scanner;

public class TerceiraAtividade {

	public static void main(String[] args) {
		
		// Variaveis 
		Float SalarioBruto;
		Float AdicionalNoturno;
		Float HorasExtras;
		Float Descontos;
		Float SalárioLíquido;
		
		// Entrada de Dados
		Scanner leia = new Scanner(System.in);
		
		System.out.println("Digite o Salário Bruto: ");
		SalarioBruto = leia.nextFloat();
		
		System.out.println("Digite o Adicional Noturno: ");
		AdicionalNoturno = leia.nextFloat();
		
		System.out.println("Digite a Hora Extra: ");
		HorasExtras = leia.nextFloat();
		
		System.out.println("Digite o Desconto: ");
		Descontos = leia.nextFloat();
		
		// Processamento
		SalárioLíquido = (SalarioBruto + AdicionalNoturno + HorasExtras* 5) - Descontos;
		
		// Saída de Dados
		System.out.println("Salário Líquido"+ SalárioLíquido);
		
		
		

	}

}
