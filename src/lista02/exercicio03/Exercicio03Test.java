package lista02.exercicio03;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio03Test {

	@Test
	void deveRetornarMultiplos() {
		assertEquals("Sao Multiplos", Exercicio03.saoMultiplos(6, 24));
	}
	
	@Test
	void deveRetornarNaoMultiplos() {
		assertEquals("Nao sao Multiplos", Exercicio03.saoMultiplos(6, 25));
	}
	
	@Test
	void deveRetornarSaoMultiplosQuandoInseridosOrdemContraria() {
		assertEquals("Sao Multiplos", Exercicio03.saoMultiplos(24, 6));
	}

}
