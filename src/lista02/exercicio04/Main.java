package lista02.exercicio04;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int hora1, hora2;
		
		hora1 = sc.nextInt();
		hora2 = sc.nextInt();
		
		System.out.printf("O JOGO DUROU %d HORA(S)", Exercicio04.calcularHora(hora1, hora2));
		
		sc.close();

	}

}
