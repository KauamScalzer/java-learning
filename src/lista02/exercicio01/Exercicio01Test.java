package lista02.exercicio01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio01Test {

	@Test
	void deveRetornarNegativoQuandoForNegativo() {
		assertEquals("NEGATIVO", Exercicio01.classificarNumero(-10));
	}
	
	@Test
	void deveRetornarNaoNegativoQuandoForPositivo() {
		assertEquals("NAO NEGATIVO", Exercicio01.classificarNumero(8));
	}
	
	@Test
	void deveRetornarNaoNegativoQuandoZero() {
		assertEquals("NAO NEGATIVO", Exercicio01.classificarNumero(0));
	}

}
