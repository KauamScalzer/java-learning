package lista02.exercicio05;

public class Exercicio05 {
	public static double calcularTotalPedido(int codigo, int qntd) {
		switch(codigo) {
		case 1:
			return qntd * 4.00;
		case 2:
			return qntd * 4.50;
		case 3:
			return qntd * 5.00;
		case 4:
			return qntd * 2.00;
		case 5:
			return qntd * 1.50;
		default:
			return 0;
		}
	}
}
