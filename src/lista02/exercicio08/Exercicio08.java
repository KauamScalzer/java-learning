package lista02.exercicio08;

import java.util.Scanner;

public class Exercicio08 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double salario = sc.nextDouble();
		double imposto = 0;
		
		if (salario <= 2000) {
			System.out.println("Isento");
		} else if (salario <= 3000) {
			imposto = (salario - 2000) * 0.08;
			System.out.println(imposto);
		} else if (salario <= 4500) {
			imposto = 1000 * 0.08 + (salario - 3000) * 0.18; 
			System.out.println(imposto);
		} else {
			imposto = 1000 * 0.08 + 1500 * 0.18 + (salario - 4500) * 0.28; 
			System.out.println(imposto);
		}
		
		sc.close();

	}

}
