package lista01.exercicio03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio03Test {

	@Test
	void DeveCalcularDiferencaComPositivos() {
		assertEquals(-26, Exercicio03.calcDifProdutos(5, 6, 7, 8));
	}
	
	@Test
	void DeveCalcularDiferencaComUmNumerNegativo() {
		assertEquals(-86, Exercicio03.calcDifProdutos(5, 6, -7, 8));
	}

}
