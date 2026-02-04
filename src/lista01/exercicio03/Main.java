package lista01.exercicio03;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a, b, c, d;
		
		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();
		d = sc.nextInt();
		
		int diferenca = Exercicio03.calcDifProdutos(a, b, c, d);
		
		System.out.println(diferenca);
		
		sc.close();

	}

}
