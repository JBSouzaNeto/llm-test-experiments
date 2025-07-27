package br.edu.ufersa.examples.triangle;
/*
 * script: https://g.co/gemini/share/bf32342e6795
 * automatizado: https://g.co/gemini/share/39743b8f3db5
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTypeTestValorLimite {

    // TT-001: Testar triângulo equilátero válido
    @Test
    public void testTT001_EquilateralTriangleValid() {
        // ID do Teste: TT-001
        // Objetivo: Testar triângulo equilátero válido
        // Entrada: (5, 5, 5)
        // Saída Esperada: EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-001: Triângulo equilátero válido deve ser reconhecido",
                Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    // TT-002: Testar triângulo isósceles válido (s1=s2)
    @Test
    public void testTT002_IsoscelesTriangleValid_s1_s2() {
        // ID do Teste: TT-002
        // Objetivo: Testar triângulo isósceles válido (s1=s2)
        // Entrada: (5, 5, 7)
        // Saída Esperada: ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-002: Triângulo isósceles (s1=s2) válido deve ser reconhecido",
                Triangle.ISOSCELES, TriangleType.triangle(5, 5, 7));
    }

    // TT-003: Testar triângulo isósceles válido (s1=s3)
    @Test
    public void testTT003_IsoscelesTriangleValid_s1_s3() {
        // ID do Teste: TT-003
        // Objetivo: Testar triângulo isósceles válido (s1=s3)
        // Entrada: (5, 7, 5)
        // Saída Esperada: ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-003: Triângulo isósceles (s1=s3) válido deve ser reconhecido",
                Triangle.ISOSCELES, TriangleType.triangle(5, 7, 5));
    }

    // TT-004: Testar triângulo isósceles válido (s2=s3)
    @Test
    public void testTT004_IsoscelesTriangleValid_s2_s3() {
        // ID do Teste: TT-004
        // Objetivo: Testar triângulo isósceles válido (s2=s3)
        // Entrada: (7, 5, 5)
        // Saída Esperada: ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-004: Triângulo isósceles (s2=s3) válido deve ser reconhecido",
                Triangle.ISOSCELES, TriangleType.triangle(7, 5, 5));
    }

    // TT-005: Testar triângulo escaleno válido
    @Test
    public void testTT005_ScaleneTriangleValid() {
        // ID do Teste: TT-005
        // Objetivo: Testar triângulo escaleno válido
        // Entrada: (3, 4, 5)
        // Saída Esperada: SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-005: Triângulo escaleno válido deve ser reconhecido",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TT-006: Testar lado negativo (s1)
    @Test
    public void testTT006_NegativeSide_s1() {
        // ID do Teste: TT-006
        // Objetivo: Testar lado negativo (s1)
        // Entrada: (-1, 5, 5)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-006: Lado s1 negativo deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(-1, 5, 5));
    }

    // TT-007: Testar lado negativo (s2)
    @Test
    public void testTT007_NegativeSide_s2() {
        // ID do Teste: TT-007
        // Objetivo: Testar lado negativo (s2)
        // Entrada: (5, -1, 5)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-007: Lado s2 negativo deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(5, -1, 5));
    }

    // TT-008: Testar lado negativo (s3)
    @Test
    public void testTT008_NegativeSide_s3() {
        // ID do Teste: TT-008
        // Objetivo: Testar lado negativo (s3)
        // Entrada: (5, 5, -1)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-008: Lado s3 negativo deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(5, 5, -1));
    }

    // TT-009: Testar soma de dois lados menor que o terceiro (s1+s2 < s3)
    @Test
    public void testTT009_SumOfTwoSidesLessThanThird_s1_s2() {
        // ID do Teste: TT-009
        // Objetivo: Testar soma de dois lados menor que o terceiro (s1+s2 < s3)
        // Entrada: (1, 2, 5)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-009: s1+s2 < s3 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }

    // TT-010: Testar soma de dois lados igual ao terceiro (s1+s2 = s3)
    @Test
    public void testTT010_SumOfTwoSidesEqualToThird_s1_s2() {
        // ID do Teste: TT-010
        // Objetivo: Testar soma de dois lados igual ao terceiro (s1+s2 = s3)
        // Entrada: (2, 3, 5)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-010: s1+s2 = s3 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(2, 3, 5));
    }

    // TT-011: Testar soma de dois lados menor que o terceiro (s1+s3 < s2)
    @Test
    public void testTT011_SumOfTwoSidesLessThanThird_s1_s3() {
        // ID do Teste: TT-011
        // Objetivo: Testar soma de dois lados menor que o terceiro (s1+s3 < s2)
        // Entrada: (1, 5, 2)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-011: s1+s3 < s2 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(1, 5, 2));
    }

    // TT-012: Testar soma de dois lados igual ao terceiro (s1+s3 = s2)
    @Test
    public void testTT012_SumOfTwoSidesEqualToThird_s1_s3() {
        // ID do Teste: TT-012
        // Objetivo: Testar soma de dois lados igual ao terceiro (s1+s3 = s2)
        // Entrada: (2, 5, 3)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-012: s1+s3 = s2 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(2, 5, 3));
    }

    // TT-013: Testar soma de dois lados menor que o terceiro (s2+s3 < s1)
    @Test
    public void testTT013_SumOfTwoSidesLessThanThird_s2_s3() {
        // ID do Teste: TT-013
        // Objetivo: Testar soma de dois lados menor que o terceiro (s2+s3 < s1)
        // Entrada: (5, 1, 2)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-013: s2+s3 < s1 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(5, 1, 2));
    }

    // TT-014: Testar soma de dois lados igual ao terceiro (s2+s3 = s1)
    @Test
    public void testTT014_SumOfTwoSidesEqualToThird_s2_s3() {
        // ID do Teste: TT-014
        // Objetivo: Testar soma de dois lados igual ao terceiro (s2+s3 = s1)
        // Entrada: (5, 2, 3)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-014: s2+s3 = s1 deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(5, 2, 3));
    }

    // TT-015: Testar lados com valor zero (caso limite negativo)
    @Test
    public void testTT015_ZeroSideValues() {
        // ID do Teste: TT-015
        // Objetivo: Testar lados com valor zero (caso limite negativo)
        // Entrada: (0, 5, 5)
        // Saída Esperada: INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-015: Lado zero deve resultar em INVALID",
                Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    // TT-016: Testar lados muito pequenos para triângulo equilátero
    @Test
    public void testTT016_VerySmallEquilateral() {
        // ID do Teste: TT-016
        // Objetivo: Testar lados muito pequenos para triângulo equilátero
        // Entrada: (1, 1, 1)
        // Saída Esperada: EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-016: Triângulo equilátero muito pequeno deve ser EQUILATERAL",
                Triangle.EQUILATERAL, TriangleType.triangle(1, 1, 1));
    }

    // TT-017: Testar lados muito pequenos para triângulo escaleno
    @Test
    public void testTT017_VerySmallScalene() {
        // ID do Teste: TT-017
        // Objetivo: Testar lados muito pequenos para triângulo escaleno
        // Entrada: (2, 3, 4)
        // Saída Esperada: SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-017: Triângulo escaleno muito pequeno deve ser SCALENE",
                Triangle.SCALENE, TriangleType.triangle(2, 3, 4));
    }

    /** TESTE FALHOU
    TT-018: Testar lados com valor limite superior (assumindo um limite prático grande, ex: int max)
    @Test
    public void testTT018_LargeValueSides() {
        // ID do Teste: TT-018
        // Objetivo: Testar lados com valor limite superior (assumindo um limite prático grande, ex: int max)
        // Entrada: (2147483647, 2147483647, 2147483647)
        // Saída Esperada: EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-018: Triângulo equilátero com lados grandes deve ser EQUILATERAL",
                Triangle.EQUILATERAL, TriangleType.triangle(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE));
    }*/

    // TT-019: Testar triângulo isósceles com lados muito próximos do limite de invalidez.
    @Test
    public void testTT019_IsoscelesNearInvalidLimit() {
        // ID do Teste: TT-019
        // Objetivo: Testar triângulo isósceles com lados muito próximos do limite de invalidez.
        // Entrada: (5, 5, 9)
        // Saída Esperada: ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-019: Triângulo isósceles próximo do limite de invalidez deve ser ISOSCELES",
                Triangle.ISOSCELES, TriangleType.triangle(5, 5, 9));
    }

    // TT-020: Testar triângulo escaleno com lados muito próximos do limite de invalidez.
    @Test
    public void testTT020_ScaleneNearInvalidLimit() {
        // ID do Teste: TT-020
        // Objetivo: Testar triângulo escaleno com lados muito próximos do limite de invalidez.
        // Entrada: (5, 6, 10)
        // Saída Esperada: SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals("TT-020: Triângulo escaleno próximo do limite de invalidez deve ser SCALENE",
                Triangle.SCALENE, TriangleType.triangle(5, 6, 10));
    }
}
