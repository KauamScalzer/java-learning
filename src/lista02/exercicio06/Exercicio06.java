package lista02.exercicio06;

public class Exercicio06 {
	public static String obterIntervalo(double numero) {
		if (numero >= 0 && numero <= 25) {
			 return "Intervalo (0,25]";
		} else if (numero >= 0 && numero <= 50) {
			return "Intervalo (25,50]";
		} else if (numero >= 0 && numero <= 75) {
			return "Intervalo (50,75]";
		} else if (numero >= 0 && numero <= 100) {
			return "Intervalo (75,100]";
		}
		return "Fora de intervalo";
	}
}
