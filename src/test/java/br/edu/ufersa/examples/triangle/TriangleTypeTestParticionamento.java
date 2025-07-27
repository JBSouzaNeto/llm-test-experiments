package br.edu.ufersa.examples.triangle;
/*
 * script: https://g.co/gemini/share/1762e623ffa5
 * automatizado: https://g.co/gemini/share/6284140dc364
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTypeTestParticionamento {

    // Ambiente de Teste: Java Development Kit (JDK) 8 ou superior, JUnit 4.x

    /**
     * TC001: Testar um triângulo equilátero com lados inteiros positivos.
     * Entrada: (5, 5, 5)
     * Saída Esperada: EQUILATERAL
     */
    @Test
    public void TC001_EquilateralPositiveIntegers() {
        assertEquals("TC001: Deve ser EQUILATERAL", Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    /**
     * TC002: Testar um triângulo equilátero com lados inteiros positivos maiores.
     * Entrada: (100, 100, 100)
     * Saída Esperada: EQUILATERAL
     */
    @Test
    public void TC002_EquilateralLargerPositiveIntegers() {
        assertEquals("TC002: Deve ser EQUILATERAL", Triangle.EQUILATERAL, TriangleType.triangle(100, 100, 100));
    }

    /**
     * TC003: Testar um triângulo isósceles (s1=s2).
     * Entrada: (5, 5, 2)
     * Saída Esperada: ISOSCELES
     */
    @Test
    public void TC003_IsoscelesS1EqualsS2() {
        assertEquals("TC003: Deve ser ISOSCELES", Triangle.ISOSCELES, TriangleType.triangle(5, 5, 2));
    }

    /**
     * TC004: Testar um triângulo isósceles (s1=s3).
     * Entrada: (5, 3, 5)
     * Saída Esperada: ISOSCELES
     */
    @Test
    public void TC004_IsoscelesS1EqualsS3() {
        assertEquals("TC004: Deve ser ISOSCELES", Triangle.ISOSCELES, TriangleType.triangle(5, 3, 5));
    }

    /**
     * TC005: Testar um triângulo isósceles (s2=s3).
     * Entrada: (3, 5, 5)
     * Saída Esperada: ISOSCELES
     */
    @Test
    public void TC005_IsoscelesS2EqualsS3() {
        assertEquals("TC005: Deve ser ISOSCELES", Triangle.ISOSCELES, TriangleType.triangle(3, 5, 5));
    }

    /**
     * TC006: Testar um triângulo isósceles com lados maiores.
     * Entrada: (20, 20, 15)
     * Saída Esperada: ISOSCELES
     */
    @Test
    public void TC006_IsoscelesLargerSides() {
        assertEquals("TC006: Deve ser ISOSCELES", Triangle.ISOSCELES, TriangleType.triangle(20, 20, 15));
    }

    /**
     * TC007: Testar um triângulo escaleno com lados distintos.
     * Entrada: (3, 4, 5)
     * Saída Esperada: SCALENE
     */
    @Test
    public void TC007_ScaleneDistinctSides() {
        assertEquals("TC007: Deve ser SCALENE", Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    /**
     * TC008: Testar um triângulo escaleno com lados maiores e distintos.
     * Entrada: (7, 8, 9)
     * Saída Esperada: SCALENE
     */
    @Test
    public void TC008_ScaleneLargerDistinctSides() {
        assertEquals("TC008: Deve ser SCALENE", Triangle.SCALENE, TriangleType.triangle(7, 8, 9));
    }

    /**
     * TC009: Testar com um lado negativo (s1).
     * Entrada: (-1, 5, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC009_NegativeSideS1() {
        assertEquals("TC009: Deve ser INVALID devido a lado negativo", Triangle.INVALID, TriangleType.triangle(-1, 5, 5));
    }

    /**
     * TC010: Testar com um lado negativo (s2).
     * Entrada: (5, -1, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC010_NegativeSideS2() {
        assertEquals("TC010: Deve ser INVALID devido a lado negativo", Triangle.INVALID, TriangleType.triangle(5, -1, 5));
    }

    /**
     * TC011: Testar com um lado negativo (s3).
     * Entrada: (5, 5, -1)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC011_NegativeSideS3() {
        assertEquals("TC011: Deve ser INVALID devido a lado negativo", Triangle.INVALID, TriangleType.triangle(5, 5, -1));
    }

    /**
     * TC012: Testar com múltiplos lados negativos.
     * Entrada: (-1, -5, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC012_MultipleNegativeSides() {
        assertEquals("TC012: Deve ser INVALID devido a múltiplos lados negativos", Triangle.INVALID, TriangleType.triangle(-1, -5, 5));
    }

    /**
     * TC013: Testar com todos os lados negativos.
     * Entrada: (-1, -1, -1)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC013_AllNegativeSides() {
        assertEquals("TC013: Deve ser INVALID devido a todos os lados negativos", Triangle.INVALID, TriangleType.triangle(-1, -1, -1));
    }

    /**
     * TC014: Testar com um lado zero.
     * Entrada: (0, 5, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC014_ZeroSide() {
        assertEquals("TC014: Deve ser INVALID devido a lado zero", Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    /**
     * TC015: Testar com s1+s2 <= s3.
     * Entrada: (1, 2, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC015_TriangleInequalityS1PlusS2Violated() {
        assertEquals("TC015: Deve ser INVALID devido à desigualdade triangular (s1+s2 <= s3)", Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }

    /**
     * TC016: Testar com s1+s3 <= s2.
     * Entrada: (1, 5, 2)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC016_TriangleInequalityS1PlusS3Violated() {
        assertEquals("TC016: Deve ser INVALID devido à desigualdade triangular (s1+s3 <= s2)", Triangle.INVALID, TriangleType.triangle(1, 5, 2));
    }

    /**
     * TC017: Testar com s2+s3 <= s1.
     * Entrada: (5, 1, 2)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC017_TriangleInequalityS2PlusS3Violated() {
        assertEquals("TC017: Deve ser INVALID devido à desigualdade triangular (s2+s3 <= s1)", Triangle.INVALID, TriangleType.triangle(5, 1, 2));
    }

    /**
     * TC018: Testar com s1+s2 = s3 (triângulo degenerado).
     * Entrada: (2, 3, 5)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC018_DegenerateTriangleS1PlusS2EqualsS3() {
        assertEquals("TC018: Deve ser INVALID por ser um triângulo degenerado (s1+s2=s3)", Triangle.INVALID, TriangleType.triangle(2, 3, 5));
    }

    /**
     * TC019: Testar com s1+s3 = s2 (triângulo degenerado).
     * Entrada: (2, 5, 3)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC019_DegenerateTriangleS1PlusS3EqualsS2() {
        assertEquals("TC019: Deve ser INVALID por ser um triângulo degenerado (s1+s3=s2)", Triangle.INVALID, TriangleType.triangle(2, 5, 3));
    }

    /**
     * TC020: Testar com s2+s3 = s1 (triângulo degenerado).
     * Entrada: (5, 2, 3)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC020_DegenerateTriangleS2PlusS3EqualsS1() {
        assertEquals("TC020: Deve ser INVALID por ser um triângulo degenerado (s2+s3=s1)", Triangle.INVALID, TriangleType.triangle(5, 2, 3));
    }

    /**
     * TC021: Testar com lados que resultariam em um triângulo degenerado (reta).
     * Entrada: (1, 1, 2)
     * Saída Esperada: INVALID
     */
    @Test
    public void TC021_DegenerateLine() {
        assertEquals("TC021: Deve ser INVALID por formar uma linha degenerada", Triangle.INVALID, TriangleType.triangle(1, 1, 2));
    }
}
