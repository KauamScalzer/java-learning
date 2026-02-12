package lista03;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int correctPassord = 2002;
		int password;
		
		do {
			password = sc.nextInt();
			if (correctPassord != password) {
				System.out.println("Senha Invalida");
			}
		} while (correctPassord != password);
		
		System.out.println("Acesso Permitido");
		
		sc.close();

	}

}
