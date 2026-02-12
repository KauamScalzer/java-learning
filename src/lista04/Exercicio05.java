package lista04;

import java.util.Scanner;

public class Exercicio05 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		int total = 1;
		for (int i = 0; i < numero; i++) {
			if (numero == 0) {
				break;
			}
		
			total = total * (numero - i);
		}
		
		System.out.println(total);
		
		sc.close();

	}

}
