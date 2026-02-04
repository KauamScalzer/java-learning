package lista02.exercicio01;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		
		System.out.println(Exercicio01.classificarNumero(numero));
		
		sc.close();

	}

}
