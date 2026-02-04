package lista01.exercicio01;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, soma;
		
		a = sc.nextInt();
		b = sc.nextInt();
		
		soma = Exercicio01.soma(a, b);
		
		System.out.println(soma);
		
		sc.close();
	}

}
