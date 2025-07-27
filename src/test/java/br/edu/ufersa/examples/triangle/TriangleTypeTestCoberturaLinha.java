package br.edu.ufersa.examples.triangle;
/*
 * script: https://g.co/gemini/share/7a0c5ee163bd
 * automatizado: https://g.co/gemini/share/7c821ed9c0f2
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTypeTestCoberturaLinha {
    /**
     * ID do Teste: TT_001
     * Objetivo: Testar condição de lados não positivos (s1 <= 0)
     * Entrada: (0, 5, 5)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_001_s1NonPositive() {
        assertEquals("TT_001 - s1 <= 0", Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    /**
     * ID do Teste: TT_002
     * Objetivo: Testar condição de lados não positivos (s2 <= 0)
     * Entrada: (5, 0, 5)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_002_s2NonPositive() {
        assertEquals("TT_002 - s2 <= 0", Triangle.INVALID, TriangleType.triangle(5, 0, 5));
    }

    /**
     * ID do Teste: TT_003
     * Objetivo: Testar condição de lados não positivos (s3 <= 0)
     * Entrada: (5, 5, 0)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_003_s3NonPositive() {
        assertEquals("TT_003 - s3 <= 0", Triangle.INVALID, TriangleType.triangle(5, 5, 0));
    }

    /**
     * ID do Teste: TT_004
     * Objetivo: Testar condição de desigualdade triangular (s1+s2 <= s3)
     * Entrada: (1, 2, 5)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_004_triangleInequalityS1S2() {
        assertEquals("TT_004 - s1+s2 <= s3", Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }

    /**
     * ID do Teste: TT_005
     * Objetivo: Testar condição de desigualdade triangular (s2+s3 <= s1)
     * Entrada: (5, 1, 2)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_005_triangleInequalityS2S3() {
        assertEquals("TT_005 - s2+s3 <= s1", Triangle.INVALID, TriangleType.triangle(5, 1, 2));
    }

    /**
     * ID do Teste: TT_006
     * Objetivo: Testar condição de desigualdade triangular (s1+s3 <= s2)
     * Entrada: (1, 5, 2)
     * Saída Esperada: Triangle.INVALID
     */
    @Test
    public void testTT_006_triangleInequalityS1S3() {
        assertEquals("TT_006 - s1+s3 <= s2", Triangle.INVALID, TriangleType.triangle(1, 5, 2));
    }

    /**
     * ID do Teste: TT_007
     * Objetivo: Testar um triângulo equilátero (todos os lados iguais)
     * Entrada: (5, 5, 5)
     * Saída Esperada: Triangle.EQUILATERAL
     */
    @Test
    public void testTT_007_equilateralTriangle() {
        assertEquals("TT_007 - Equilateral Triangle", Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    /**
     * ID do Teste: TT_008
     * Objetivo: Testar um triângulo isósceles (s1 == s2)
     * Entrada: (5, 5, 3)
     * Saída Esperada: Triangle.ISOSCELES
     */
    @Test
    public void testTT_008_isoscelesS1S2() {
        assertEquals("TT_008 - Isosceles Triangle (s1 == s2)", Triangle.ISOSCELES, TriangleType.triangle(5, 5, 3));
    }

    /**
     * ID do Teste: TT_009
     * Objetivo: Testar um triângulo isósceles (s2 == s3)
     * Entrada: (3, 5, 5)
     * Saída Esperada: Triangle.ISOSCELES
     */
    @Test
    public void testTT_009_isoscelesS2S3() {
        assertEquals("TT_009 - Isosceles Triangle (s2 == s3)", Triangle.ISOSCELES, TriangleType.triangle(3, 5, 5));
    }

    /**
     * ID do Teste: TT_010
     * Objetivo: Testar um triângulo isósceles (s1 == s3)
     * Entrada: (5, 3, 5)
     * Saída Esperada: Triangle.ISOSCELES
     */
    @Test
    public void testTT_010_isoscelesS1S3() {
        assertEquals("TT_010 - Isosceles Triangle (s1 == s3)", Triangle.ISOSCELES, TriangleType.triangle(5, 3, 5));
    }

    /**
     * ID do Teste: TT_011
     * Objetivo: Testar um triângulo escaleno (todos os lados diferentes)
     * Entrada: (3, 4, 5)
     * Saída Esperada: Triangle.SCALENE
     */
    @Test
    public void testTT_011_scaleneTriangle() {
        assertEquals("TT_011 - Scalene Triangle", Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }
}
