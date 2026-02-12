package lista04;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		int numerador, denominador;
		double resultado;
		for (int i = 1; i <= numero; i++) {
			numerador = sc.nextInt();
			denominador = sc.nextInt();
			
			if (denominador == 0) {
				System.out.println("divisao impossivel");
			} else {
				resultado = (double) numerador / denominador;
				System.out.println(resultado);
			}
		}
		
		sc.close();

	}

}
