package lista01.exercicio05;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio05Test {

	@Test
	void DeveCalcularTotal1() {
		assertEquals(15.50, Exercicio05.calcularTotal(1, 5.30, 2, 5.10));
	}
	
	@Test
	void DeveCalcularTotal2() {
		assertEquals(51.40, Exercicio05.calcularTotal(2, 15.30, 4, 5.20), 0.01);
	}
	
	@Test
	void DeveCalcularTotal3() {
		assertEquals(30.20, Exercicio05.calcularTotal(1, 15.10, 1, 15.10), 0.01);
	}

}
