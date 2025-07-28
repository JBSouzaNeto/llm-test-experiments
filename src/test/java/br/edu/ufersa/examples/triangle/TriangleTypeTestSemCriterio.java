package br.edu.ufersa.examples.triangle;
// Automação: https://g.co/gemini/share/155f32dc511f

import org.junit.Test;
import static org.junit.Assert.*;

public class TriangleTypeTestSemCriterio {

    @Test
    public void test001_equilateralTriangle() {
        // ID do Teste: TTT-001
        // Objetivo: Verificar se três lados iguais retornam EQUILATERAL.
        // Entrada: s1=5, s2=5, s3=5
        // Saída Esperada: Triangle.EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    // Teste 2: Triângulo Isósceles Válido (s1=s2)
    @Test
    public void test002_isoscelesTriangle_s1s2() {
        // ID do Teste: TTT-002
        // Objetivo: Verificar se dois lados iguais (s1, s2) e um diferente retornam ISOSCELES.
        // Entrada: s1=5, s2=5, s3=7
        // Saída Esperada: Triangle.ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 5, 7));
    }

    // Teste 3: Triângulo Isósceles Válido (s2=s3)
    @Test
    public void test003_isoscelesTriangle_s2s3() {
        // ID do Teste: TTT-003
        // Objetivo: Verificar se dois lados iguais (s2, s3) e um diferente retornam ISOSCELES.
        // Entrada: s1=7, s2=5, s3=5
        // Saída Esperada: Triangle.ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(7, 5, 5));
    }

    // Teste 4: Triângulo Isósceles Válido (s1=s3)
    @Test
    public void test004_isoscelesTriangle_s1s3() {
        // ID do Teste: TTT-004
        // Objetivo: Verificar se dois lados iguais (s1, s3) e um diferente retornam ISOSCELES.
        // Entrada: s1=5, s2=7, s3=5
        // Saída Esperada: Triangle.ISOSCELES
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 7, 5));
    }

    // Teste 5: Triângulo Escaleno Válido
    @Test
    public void test005_scaleneTriangle() {
        // ID do Teste: TTT-005
        // Objetivo: Verificar se três lados diferentes e válidos retornam SCALENE.
        // Entrada: s1=3, s2=4, s3=5
        // Saída Esperada: Triangle.SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // Teste 6: Lado Inválido - s1 igual a zero
    @Test
    public void test006_invalidSide_s1Zero() {
        // ID do Teste: TTT-006
        // Objetivo: Verificar se um lado igual a zero retorna INVALID.
        // Entrada: s1=0, s2=5, s3=5
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    // Teste 7: Lado Inválido - s2 negativo
    @Test
    public void test007_invalidSide_s2Negative() {
        // ID do Teste: TTT-007
        // Objetivo: Verificar se um lado negativo retorna INVALID.
        // Entrada: s1=5, s2=-1, s3=5
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(5, -1, 5));
    }

    // Teste 8: Lado Inválido - todos os lados zero
    @Test
    public void test008_invalidSide_allZero() {
        // ID do Teste: TTT-008
        // Objetivo: Verificar se todos os lados iguais a zero retornam INVALID.
        // Entrada: s1=0, s2=0, s3=0
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(0, 0, 0));
    }

    // Teste 9: Lado Inválido - todos os lados negativos
    @Test
    public void test009_invalidSide_allNegative() {
        // ID do Teste: TTT-009
        // Objetivo: Verificar se todos os lados negativos retornam INVALID.
        // Entrada: s1=-1, s2=-2, s3=-3
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(-1, -2, -3));
    }

    // Teste 10: Desigualdade Triangular (s1 + s2 <= s3)
    @Test
    public void test010_triangleInequality_s1s2_lessThanEqual_s3() {
        // ID do Teste: TTT-010
        // Objetivo: Verificar a condição de desigualdade triangular (s1 + s2 <= s3).
        // Entrada: s1=1, s2=2, s3=3
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(1, 2, 3));
    }

    // Teste 11: Desigualdade Triangular (s2 + s3 <= s1)
    @Test
    public void test011_triangleInequality_s2s3_lessThanEqual_s1() {
        // ID do Teste: TTT-011
        // Objetivo: Verificar a condição de desigualdade triangular (s2 + s3 <= s1).
        // Entrada: s1=5, s2=2, s3=2
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(5, 2, 2));
    }

    // Teste 12: Desigualdade Triangular (s1 + s3 <= s2)
    @Test
    public void test012_triangleInequality_s1s3_lessThanEqual_s2() {
        // ID do Teste: TTT-012
        // Objetivo: Verificar a condição de desigualdade triangular (s1 + s3 <= s2).
        // Entrada: s1=2, s2=5, s3=2
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(2, 5, 2));
    }

    // Teste 13: Desigualdade Triangular com soma exata (s1 + s2 = s3)
    @Test
    public void test013_triangleInequality_exactSum() {
        // ID do Teste: TTT-013
        // Objetivo: Verificar a condição de desigualdade triangular quando a soma é exatamente igual ao terceiro lado.
        // Entrada: s1=1, s2=2, s3=3 (linha reta, não é um triângulo)
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(1, 2, 3));
    }

    // Teste 14: Valores Limite - Equilátero com valores grandes
    @Test
    public void test014_largeEquilateralTriangle() {
        // ID do Teste: TTT-014
        // Objetivo: Verificar triângulo equilátero com valores de lados grandes.
        // Entrada: s1=Integer.MAX_VALUE / 3, s2=Integer.MAX_VALUE / 3, s3=Integer.MAX_VALUE / 3 (para evitar overflow na soma)
        // Saída Esperada: Triangle.EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        int largeSide = Integer.MAX_VALUE / 3; // Um valor grande, mas que não causa overflow na soma
        assertEquals(Triangle.EQUILATERAL, TriangleType.triangle(largeSide, largeSide, largeSide));
    }

    // Teste 15: Valores Limite - Escaleno com valores grandes
    @Test
    public void test015_largeScaleneTriangle() {
        // ID do Teste: TTT-015
        // Objetivo: Verificar triângulo escaleno com valores de lados grandes.
        // Entrada: s1=100000, s2=100001, s3=100002
        // Saída Esperada: Triangle.SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.SCALENE, TriangleType.triangle(100000, 100001, 100002));
    }

    // Teste 16: Valores Limite - Mínimos lados válidos para um escaleno
    @Test
    public void test016_minValidScalene() {
        // ID do Teste: TTT-016
        // Objetivo: Testar o menor triângulo escaleno possível com inteiros.
        // Entrada: s1=2, s2=3, s3=4
        // Saída Esperada: Triangle.SCALENE
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.SCALENE, TriangleType.triangle(2, 3, 4));
    }

    // Teste 17: Mínimos lados válidos para um equilátero
    @Test
    public void test017_minValidEquilateral() {
        // ID do Teste: TTT-017
        // Objetivo: Testar o menor triângulo equilátero possível com inteiros.
        // Entrada: s1=1, s2=1, s3=1
        // Saída Esperada: Triangle.EQUILATERAL
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.EQUILATERAL, TriangleType.triangle(1, 1, 1));
    }

    // Teste 18: Isósceles "quase" inválido pela desigualdade (soma de dois lados é menor que o terceiro)
    @Test
    public void test018_isoscelesAlmostInvalid() {
        // ID do Teste: TTT-018
        // Objetivo: Testar um caso onde o triângulo é isósceles, mas falha na desigualdade triangular.
        // Entrada: s1=2, s2=2, s3=5
        // Saída Esperada: Triangle.INVALID
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.INVALID, TriangleType.triangle(2, 2, 5));
    }

    // Teste 19: Ordem dos lados não deve influenciar o resultado (Permutação de um escaleno)
    @Test
    public void test019_scalenePermutation() {
        // ID do Teste: TTT-019
        // Objetivo: Verificar que a ordem dos lados não altera o tipo de um triângulo escaleno.
        // Entrada: s1=3, s2=4, s3=5 e s1=4, s2=5, s3=3
        // Saída Esperada: Triangle.SCALENE para ambos
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
        assertEquals(Triangle.SCALENE, TriangleType.triangle(4, 5, 3));
        assertEquals(Triangle.SCALENE, TriangleType.triangle(5, 3, 4));
    }

    // Teste 20: Ordem dos lados não deve influenciar o resultado (Permutação de um isósceles)
    @Test
    public void test020_isoscelesPermutation() {
        // ID do Teste: TTT-020
        // Objetivo: Verificar que a ordem dos lados não altera o tipo de um triângulo isósceles.
        // Entrada: s1=5, s2=5, s3=7 e s1=5, s2=7, s3=5 e s1=7, s2=5, s3=5
        // Saída Esperada: Triangle.ISOSCELES para todos
        // Ambiente de Teste: JUnit 4, Java
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 5, 7));
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 7, 5));
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(7, 5, 5));
    }
}
