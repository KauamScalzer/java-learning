package lista01.exercicio01;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Exercicio01Test {

	@Test
	void deveSomarDoisNumeros() {
		assertEquals(40, Exercicio01.soma(10, 30));
	}
	
	@Test
	void deveSomarPositivoComNegativo() {
		assertEquals(-20, Exercicio01.soma(-30, 10));
	}
	
	@Test
	void deveSomarZeros() {
		assertEquals(0, Exercicio01.soma(0, 0));
	}

}
