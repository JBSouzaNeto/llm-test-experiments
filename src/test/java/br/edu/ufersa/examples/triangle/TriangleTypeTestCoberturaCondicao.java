package br.edu.ufersa.examples.triangle;
/*
 * script: https://g.co/gemini/share/451bd15bd7c3
 * automatizado: https://g.co/gemini/share/7fbaaf28991d
 */

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TriangleTypeTestCoberturaCondicao {

    // TC_001
    // Objetivo: Subcondição s1 <= 0 é Verdadeira
    // Entrada: (0, 5, 5)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase001_S1LessThanOrEqualToZero() {
        assertEquals("TC_001: Subcondição s1 <= 0 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    // TC_002
    // Objetivo: Subcondição s1 <= 0 é Falsa
    // Entrada: (1, 5, 5)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase002_S1NotLessThanOrEqualToZero() {
        assertEquals("TC_002: Subcondição s1 <= 0 é Falsa",
                Triangle.ISOSCELES, TriangleType.triangle(1, 5, 5));
    }

    // TC_003
    // Objetivo: Subcondição s2 <= 0 é Verdadeira
    // Entrada: (5, 0, 5)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase003_S2LessThanOrEqualToZero() {
        assertEquals("TC_003: Subcondição s2 <= 0 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(5, 0, 5));
    }

    // TC_004
    // Objetivo: Subcondição s2 <= 0 é Falsa
    // Entrada: (5, 1, 5)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase004_S2NotLessThanOrEqualToZero() {
        assertEquals("TC_004: Subcondição s2 <= 0 é Falsa",
                Triangle.ISOSCELES, TriangleType.triangle(5, 1, 5));
    }

    // TC_005
    // Objetivo: Subcondição s3 <= 0 é Verdadeira
    // Entrada: (5, 5, 0)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase005_S3LessThanOrEqualToZero() {
        assertEquals("TC_005: Subcondição s3 <= 0 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(5, 5, 0));
    }

    // TC_006
    // Objetivo: Subcondição s3 <= 0 é Falsa
    // Entrada: (5, 5, 1)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase006_S3NotLessThanOrEqualToZero() {
        assertEquals("TC_006: Subcondição s3 <= 0 é Falsa",
                Triangle.ISOSCELES, TriangleType.triangle(5, 5, 1));
    }

    // TC_007
    // Objetivo: Todos os lados são positivos
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase007_AllSidesPositive() {
        assertEquals("TC_007: Todos os lados são positivos",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_008
    // Objetivo: Múltiplos lados são não-positivos
    // Entrada: (0, 0, 0)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase008_MultipleSidesNonPositive() {
        assertEquals("TC_008: Múltiplos lados são não-positivos",
                Triangle.INVALID, TriangleType.triangle(0, 0, 0));
    }

    // TC_009
    // Objetivo: Subcondição s1+s2 <= s3 é Verdadeira
    // Entrada: (1, 2, 5)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase009_S1PlusS2LessThanOrEqualToS3() {
        assertEquals("TC_009: Subcondição s1+s2 <= s3 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }

    // TC_010
    // Objetivo: Subcondição s1+s2 <= s3 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase010_S1PlusS2GreaterThanS3() {
        assertEquals("TC_010: Subcondição s1+s2 <= s3 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_011
    // Objetivo: Subcondição s2+s3 <= s1 é Verdadeira
    // Entrada: (5, 1, 2)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase011_S2PlusS3LessThanOrEqualToS1() {
        assertEquals("TC_011: Subcondição s2+s3 <= s1 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(5, 1, 2));
    }

    // TC_012
    // Objetivo: Subcondição s2+s3 <= s1 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase012_S2PlusS3GreaterThanS1() {
        assertEquals("TC_012: Subcondição s2+s3 <= s1 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_013
    // Objetivo: Subcondição s1+s3 <= s2 é Verdadeira
    // Entrada: (1, 5, 2)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase013_S1PlusS3LessThanOrEqualToS2() {
        assertEquals("TC_013: Subcondição s1+s3 <= s2 é Verdadeira",
                Triangle.INVALID, TriangleType.triangle(1, 5, 2));
    }

    // TC_014
    // Objetivo: Subcondição s1+s3 <= s2 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase014_S1PlusS3GreaterThanS2() {
        assertEquals("TC_014: Subcondição s1+s3 <= s2 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_015
    // Objetivo: Lados formam um triângulo válido
    // Entrada: (5, 5, 5)
    // Saída Esperada: EQUILATERAL
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase015_ValidTriangle() {
        assertEquals("TC_015: Lados formam um triângulo válido",
                Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    // TC_016
    // Objetivo: Lados formam um triângulo degenerado
    // Entrada: (3, 4, 7)
    // Saída Esperada: INVALID
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase016_DegenerateTriangle() {
        assertEquals("TC_016: Lados formam um triângulo degenerado",
                Triangle.INVALID, TriangleType.triangle(3, 4, 7));
    }

    // TC_017
    // Objetivo: Subcondição s1 == s2, s2 == s3 é Verdadeira
    // Entrada: (5, 5, 5)
    // Saída Esperada: EQUILATERAL
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase017_S1EqualsS2AndS2EqualsS3() {
        assertEquals("TC_017: Subcondição s1 == s2, s2 == s3 é Verdadeira",
                Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    // TC_018
    // Objetivo: Subcondição s1 == s2 é Verdadeira, s2 == s3 é Falsa
    // Entrada: (5, 5, 4)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase018_S1EqualsS2AndS2NotEqualsS3() {
        assertEquals("TC_018: Subcondição s1 == s2 é Verdadeira, s2 == s3 é Falsa",
                Triangle.ISOSCELES, TriangleType.triangle(5, 5, 4));
    }

    // TC_019
    // Objetivo: Subcondição s1 == s2 é Falsa, s2 == s3 é Verdadeira
    // Entrada: (4, 5, 5)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase019_S1NotEqualsS2AndS2EqualsS3() {
        assertEquals("TC_019: Subcondição s1 == s2 é Falsa, s2 == s3 é Verdadeira",
                Triangle.ISOSCELES, TriangleType.triangle(4, 5, 5));
    }

    // TC_020
    // Objetivo: Subcondição s1 == s2 é Falsa, s2 == s3 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase020_S1NotEqualsS2AndS2NotEqualsS3() {
        assertEquals("TC_020: Subcondição s1 == s2 é Falsa, s2 == s3 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_021
    // Objetivo: Subcondição s1 == s2 é Verdadeira
    // Entrada: (5, 5, 4)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase021_S1EqualsS2() {
        assertEquals("TC_021: Subcondição s1 == s2 é Verdadeira",
                Triangle.ISOSCELES, TriangleType.triangle(5, 5, 4));
    }

    // TC_022
    // Objetivo: Subcondição s1 == s2 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase022_S1NotEqualsS2() {
        assertEquals("TC_022: Subcondição s1 == s2 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_023
    // Objetivo: Subcondição s2 == s3 é Verdadeira
    // Entrada: (4, 5, 5)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase023_S2EqualsS3() {
        assertEquals("TC_023: Subcondição s2 == s3 é Verdadeira",
                Triangle.ISOSCELES, TriangleType.triangle(4, 5, 5));
    }

    // TC_024
    // Objetivo: Subcondição s2 == s3 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase024_S2NotEqualsS3() {
        assertEquals("TC_024: Subcondição s2 == s3 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_025
    // Objetivo: Subcondição s1 == s3 é Verdadeira
    // Entrada: (5, 4, 5)
    // Saída Esperada: ISOSCELES
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase025_S1EqualsS3() {
        assertEquals("TC_025: Subcondição s1 == s3 é Verdadeira",
                Triangle.ISOSCELES, TriangleType.triangle(5, 4, 5));
    }

    // TC_026
    // Objetivo: Subcondição s1 == s3 é Falsa
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase026_S1NotEqualsS3() {
        assertEquals("TC_026: Subcondição s1 == s3 é Falsa",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_027
    // Objetivo: Nenhuma subcondição é verdadeira (triângulo escaleno)
    // Entrada: (3, 4, 5)
    // Saída Esperada: SCALENE
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase027_NoSubconditionTrue_Scalene() {
        assertEquals("TC_027: Nenhuma subcondição é verdadeira (triângulo escaleno)",
                Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // TC_028
    // Objetivo: Todas as subcondições são verdadeiras (equilátero, já tratado)
    // Entrada: (5, 5, 5)
    // Saída Esperada: EQUILATERAL
    // Ambiente: Ambiente de Desenvolvimento Java
    @Test
    public void testCase028_AllSubconditionsTrue_Equilateral() {
        assertEquals("TC_028: Todas as subcondições são verdadeiras (equilátero, já tratado)",
                Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }
}
