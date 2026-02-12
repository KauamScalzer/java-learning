package lista05.exercicio02;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee employee = new Employee();
		
		System.out.printf("Name: ");
		employee.name = sc.nextLine();
		
		System.out.printf("Gross salary: ");
		employee.grossSalary = sc.nextDouble();
		
		System.out.printf("Tax: ");
		employee.tax = sc.nextDouble();
		
		System.out.printf("Employee: %s\n",employee);
		
		System.out.printf("Which percentage to increase salary? ");
		double percentage = sc.nextDouble();
		employee.increaseSalary(percentage);
		
		System.out.printf("Updated data: %s",employee);
		
		sc.close();

	}

}
