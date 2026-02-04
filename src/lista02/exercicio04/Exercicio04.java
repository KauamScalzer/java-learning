package lista02.exercicio04;

public class Exercicio04 {
	public static int calcularHora(int horaInicial, int horaFinal) {
		if (horaInicial == horaFinal) {
			return 24;
		}
		if (horaInicial > horaFinal) {
			return 24 - horaInicial + horaFinal;
		} else {
			return horaFinal - horaInicial;
		}
	}
}
