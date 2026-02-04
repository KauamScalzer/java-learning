package lista02.exercicio02;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio02Test {

	@Test
	void deveRetornarPar() {
		assertEquals("PAR", Exercicio02.ehPar(12));
	}
	
	@Test
	void deveRetornarImpar() {
		assertEquals("IMPAR", Exercicio02.ehPar(-27));
	}
	
	@Test
	void deveRetornarImparQuandoForZero() {
		assertEquals("PAR", Exercicio02.ehPar(0));
	}

}
