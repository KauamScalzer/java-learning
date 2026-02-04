package lista01.exercicio06;

public class Exercicio06 {
	public static final double PI = 3.14159;
	public static double areaTriangulo(double base, double altura) {
		return (base * altura) / 2;
	}
	
	public static double areaCirculo(double raio) {
		return PI * (raio * raio); 
	}
	
	public static double areaTrapezio(double base1, double base2, double altura) {
		return ((base1 + base2) * altura ) / 2; 
	}
	
	public static double areaQuadrado(double lado) {
		return lado * lado; 
	}
	
	public static double areaRetangulo(double lado, double altura) {
		return lado * altura; 
	}
}
