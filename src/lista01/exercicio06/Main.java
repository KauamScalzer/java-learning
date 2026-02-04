package lista01.exercicio06;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double a, b, c;
		
		a = sc.nextDouble();
		b = sc.nextDouble();
		c = sc.nextDouble();
		
		System.out.printf("TRIANGULO: %.3f\n", Exercicio06.areaTriangulo(a, c));
		System.out.printf("CIRCULO: %.3f\n", Exercicio06.areaCirculo(c));
		System.out.printf("TRAPEZIO: %.3f\n", Exercicio06.areaTrapezio(a, b, c));
		System.out.printf("QUADRADO: %.3f\n", Exercicio06.areaQuadrado(b));
		System.out.printf("RETANGULO: %.3f\n", Exercicio06.areaRetangulo(a, b));

		sc.close();
	}

}
