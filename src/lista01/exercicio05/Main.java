package lista01.exercicio05;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int codigoPeca1, qntdPecas1;
		int codigoPeca2, qntdPecas2;
		
		double valorUnitPecas1, valorUnitPecas2;
		
		codigoPeca1 = sc.nextInt();
		qntdPecas1 = sc.nextInt();
		valorUnitPecas1 = sc.nextDouble();
		
		codigoPeca2 = sc.nextInt();
		qntdPecas2 = sc.nextInt();
		valorUnitPecas2 = sc.nextDouble();
		
		double valorAPagar = Exercicio05.calcularTotal(qntdPecas1, valorUnitPecas1, qntdPecas2, valorUnitPecas2);
		
		System.out.printf("VALOR A PAGAR: R$ %.2f", valorAPagar);
		
		sc.close();

	}

}
