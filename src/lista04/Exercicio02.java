package lista04;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int numero = sc.nextInt();
		int qntdIn = 0, qntdOut = 0;
		
		int aux;
		for (int i = 1; i <= numero; i++) {
			aux = sc.nextInt();
			if (aux >= 10 && aux <= 20) {
				qntdIn ++;
			} else {
				qntdOut ++;
			}
		}
		
		System.out.printf("%d in\n", qntdIn);
		System.out.printf("%d out", qntdOut);
		sc.close();

	}

}
