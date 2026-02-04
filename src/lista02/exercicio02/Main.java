package lista02.exercicio02;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		System.out.printf(Exercicio02.ehPar(numero));
		
		sc.close();

	}

}
