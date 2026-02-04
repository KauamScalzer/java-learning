package lista01.exercicio06;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class Exercicio06Test {

	@Nested
    class AreaTriangulo {

        @Test
        void caso1() {
            assertEquals(7.800, Exercicio06.areaTriangulo(3.0, 5.2), 0.001);
        }

        @Test
        void caso2() {
            assertEquals(96.520, Exercicio06.areaTriangulo(12.7, 15.2), 0.001);
        }
    }

    @Nested
    class AreaCirculo {

        @Test
        void caso1() {
            assertEquals(84.949, Exercicio06.areaCirculo(5.2), 0.001);
        }

        @Test
        void caso2() {
            assertEquals(725.833, Exercicio06.areaCirculo(15.2), 0.001);
        }
    }

    @Nested
    class AreaTrapezio {

        @Test
        void caso1() {
            assertEquals(18.200, Exercicio06.areaTrapezio(3.0, 4.0, 5.2), 0.001);
        }

        @Test
        void caso2() {
            assertEquals(175.560, Exercicio06.areaTrapezio(12.7, 10.4, 15.2), 0.001);
        }
    }

    @Nested
    class AreaQuadrado {

        @Test
        void caso1() {
            assertEquals(16.000, Exercicio06.areaQuadrado(4.0), 0.001);
        }

        @Test
        void caso2() {
            assertEquals(108.160, Exercicio06.areaQuadrado(10.4), 0.001);
        }
    }

    @Nested
    class AreaRetangulo {

        @Test
        void caso1() {
            assertEquals(12.000, Exercicio06.areaRetangulo(3.0, 4.0), 0.001);
        }

        @Test
        void caso2() {
            assertEquals(132.080, Exercicio06.areaRetangulo(12.7, 10.4), 0.001);
        }
    }

}
