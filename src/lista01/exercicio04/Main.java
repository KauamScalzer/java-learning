package lista01.exercicio04;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numeroFuncionario, horasTrabalhadas;
		double salarioPorHoras;
		
		numeroFuncionario = sc.nextInt();
		horasTrabalhadas = sc.nextInt();
		salarioPorHoras = sc.nextDouble();
		
		double salario = Exercicio04.calcularSalario(horasTrabalhadas, salarioPorHoras);
		
		System.out.printf("NUMBER = %d \n", numeroFuncionario);
		System.out.printf("SALARY = U$ %.2f", salario);

		sc.close();
	}

}
