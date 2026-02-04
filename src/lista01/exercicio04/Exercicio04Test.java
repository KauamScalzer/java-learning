package lista01.exercicio04;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio04Test {

	@Test
	void DeveCalcularSalarioFuncionario25() {
		assertEquals(550.00, Exercicio04.calcularSalario(100, 5.50), 0.01);
	}
	
	@Test
	void DeveCalcularSalarioFuncionario1() {
		assertEquals(4100.00, Exercicio04.calcularSalario(200, 20.50), 0.01);
	}
	
	@Test
	void DeveCalcularSalarioFuncionario6() {
		assertEquals(2254.75, Exercicio04.calcularSalario(145, 15.55), 0.01);
	}

}
