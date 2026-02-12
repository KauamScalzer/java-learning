package lista04;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		double numero1, numero2, numero3;
	
		for (int i = 1; i <= numero; i++) {
			numero1 = sc.nextDouble();
			numero2 = sc.nextDouble();
			numero3 = sc.nextDouble();
			double mediaPonderada = (numero1 * 2 + numero2 * 3 + numero3 * 5) / 10;
			System.out.printf("%.1f\n", mediaPonderada);
		}
		
		sc.close();

	}

}
