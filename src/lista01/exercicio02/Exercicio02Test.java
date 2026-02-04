package lista01.exercicio02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio02Test {

	@Test
	void deveCalcularArea() {
		assertEquals(12.5664, Exercicio02.calcularArea(2.0), 0.0001);
	}
	
	@Test
	void deveCalcularAreaComDecimal() {
		assertEquals(31819.3103, Exercicio02.calcularArea(100.64), 0.0001);
	}
	
	@Test
	void deveCalcularAreaParaRaioCentoECinquenta() {
		assertEquals(70685.7750, Exercicio02.calcularArea(150.00), 0.0001);
	}

}
