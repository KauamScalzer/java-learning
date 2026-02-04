package lista02.exercicio03;

public class Exercicio03 {
	public static String saoMultiplos(int numero1, int numero2) {
		boolean ehMultiplo;
		
		if (numero1 > numero2) {
			ehMultiplo = numero1 % numero2 == 0; 
		} else {
			ehMultiplo = numero2 % numero1 == 0; 
		}
		return ehMultiplo ? "Sao Multiplos" : "Nao sao Multiplos";
	}
}
