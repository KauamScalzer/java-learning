package lista02.exercicio05;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int codigo, qntd;
		
		codigo = sc.nextInt();
		qntd = sc.nextInt();

		System.out.printf("Total: R$ %.2f ",Exercicio05.calcularTotalPedido(codigo, qntd));
		
		sc.close();
	}

}
