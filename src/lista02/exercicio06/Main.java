package lista02.exercicio06;

import java.util.Scanner;


public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double valor;
		
		valor = sc.nextDouble();
		
		System.out.println(Exercicio06.obterIntervalo(valor));
		
		sc.close();

	}

}
