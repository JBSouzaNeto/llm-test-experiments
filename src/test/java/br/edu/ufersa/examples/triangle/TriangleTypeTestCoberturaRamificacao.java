package br.edu.ufersa.examples.triangle;
/*
 * script: https://g.co/gemini/share/87b06cc779ae
 * automatizado: https://g.co/gemini/share/63be01fc6470
 */

import org.junit.Test;
import static org.junit.Assert.*;
public class TriangleTypeTestCoberturaRamificacao {
    // --- Casos de Teste ---

    // ID: TT_001
    // Objetivo: Cobrir a ramificação verdadeira da condição s1 <= 0 (primeiro if)
    // Entrada: s1=0, s2=5, s3=5
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_001_TestS1LessThanOrEqualZero() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(0, 5, 5));
    }

    // ID: TT_002
    // Objetivo: Cobrir a ramificação verdadeira da condição s2 <= 0 (primeiro if)
    // Entrada: s1=5, s2=0, s3=5
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_002_TestS2LessThanOrEqualZero() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(5, 0, 5));
    }

    // ID: TT_003
    // Objetivo: Cobrir a ramificação verdadeira da condição s3 <= 0 (primeiro if)
    // Entrada: s1=5, s2=5, s3=0
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_003_TestS3LessThanOrEqualZero() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(5, 5, 0));
    }

    // ID: TT_004
    // Objetivo: Cobrir a ramificação verdadeira da condição s1 <= 0 com múltiplos lados inválidos.
    // Entrada: s1=-1, s2=5, s3=5
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_004_TestMultipleInvalidSidesS1Negative() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(-1, 5, 5));
    }

    // ID: TT_005
    // Objetivo: Cobrir a ramificação verdadeira da condição s1 <= 0 com todos os lados inválidos.
    // Entrada: s1=-1, s2=-1, s3=-1
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_005_TestAllSidesInvalid() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(-1, -1, -1));
    }

    // ID: TT_006
    // Objetivo: Cobrir a ramificação falsa da condição 's1 <= 0' (e s2 > 0, s3 > 0 para o teste ser significativo)
    // Entrada: s1=1, s2=2, s3=5 (válido para prosseguir para a próxima condição)
    // Saída Esperada: Triangle.INVALID (devido à desigualdade triangular)
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_006_TestS1GreaterThanZeroBranch() {
        // Embora o objetivo seja cobrir a ramificação falsa de s1 <= 0,
        // precisamos de um caso que resulte em INVALID pela próxima condição
        // para garantir que a primeira condição não seja a única falha.
        assertEquals(Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }


    // ID: TT_007
    // Objetivo: Cobrir a ramificação verdadeira da condição s1+s2 <= s3 (segundo if).
    // Entrada: s1=1, s2=2, s3=5
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_007_TestS1PlusS2LessThanOrEqualS3() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(1, 2, 5));
    }

    // ID: TT_008
    // Objetivo: Cobrir a ramificação verdadeira da condição s2+s3 <= s1 (segundo if).
    // Entrada: s1=5, s2=1, s3=2
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_008_TestS2PlusS3LessThanOrEqualS1() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(5, 1, 2));
    }

    // ID: TT_009
    // Objetivo: Cobrir a ramificação verdadeira da condição s1+s3 <= s2 (segundo if).
    // Entrada: s1=1, s2=5, s3=2
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_009_TestS1PlusS3LessThanOrEqualS2() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(1, 5, 2));
    }

    // ID: TT_010
    // Objetivo: Cobrir a ramificação verdadeira da condição s1+s2 <= s3 com uma soma exata.
    // Entrada: s1=2, s2=3, s3=5
    // Saída Esperada: Triangle.INVALID
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_010_TestS1PlusS2EqualsS3() {
        assertEquals(Triangle.INVALID, TriangleType.triangle(2, 3, 5));
    }

    // ID: TT_011
    // Objetivo: Cobrir a ramificação falsa da condição s1+s2 <= s3.
    // Entrada: s1=2, s2=3, s3=3 (válido para prosseguir para a próxima condição)
    // Saída Esperada: Triangle.ISOSCELES (neste caso, por s2==s3)
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_011_TestTriangleInequalityFalseBranch() {
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(2, 3, 3));
    }

    // ID: TT_012
    // Objetivo: Cobrir a ramificação verdadeira da condição (s1 == s2) && (s2 == s3).
    // Entrada: s1=5, s2=5, s3=5
    // Saída Esperada: Triangle.EQUILATERAL
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_012_TestEquilateral() {
        assertEquals(Triangle.EQUILATERAL, TriangleType.triangle(5, 5, 5));
    }

    // ID: TT_013
    // Objetivo: Cobrir a ramificação falsa da condição (s1 == s2) && (s2 == s3), permitindo que o código prossiga.
    // Entrada: s1=5, s2=5, s3=6
    // Saída Esperada: Triangle.ISOSCELES
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_013_TestNotEquilateralButValid() {
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 5, 6));
    }

    // ID: TT_014
    // Objetivo: Cobrir a ramificação verdadeira da condição s1 == s2 (dentro do if de isósceles).
    // Entrada: s1=5, s2=5, s3=6
    // Saída Esperada: Triangle.ISOSCELES
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_014_TestIsoscelesS1EqualsS2() {
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 5, 6));
    }

    // ID: TT_015
    // Objetivo: Cobrir a ramificação verdadeira da condição s2 == s3 (dentro do if de isósceles).
    // Entrada: s1=6, s2=5, s3=5
    // Saída Esperada: Triangle.ISOSCELES
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_015_TestIsoscelesS2EqualsS3() {
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(6, 5, 5));
    }

    // ID: TT_016
    // Objetivo: Cobrir a ramificação verdadeira da condição s1 == s3 (dentro do if de isósceles).
    // Entrada: s1=5, s2=6, s3=5
    // Saída Esperada: Triangle.ISOSCELES
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_016_TestIsoscelesS1EqualsS3() {
        assertEquals(Triangle.ISOSCELES, TriangleType.triangle(5, 6, 5));
    }

    // ID: TT_017
    // Objetivo: Cobrir a ramificação falsa da condição '(s1 == s2)'. (e as outras duas também falsas para ser escaleno)
    // Entrada: s1=3, s2=4, s3=5
    // Saída Esperada: Triangle.SCALENE
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_017_TestIsoscelesFalseBranch() {
        assertEquals(Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }

    // ID: TT_018
    // Objetivo: Cobrir a ramificação final que retorna Triangle.SCALENE.
    // Entrada: s1=3, s2=4, s3=5
    // Saída Esperada: Triangle.SCALENE
    // Ambiente de Teste: JUnit 4
    @Test
    public void TT_018_TestScalene() {
        assertEquals(Triangle.SCALENE, TriangleType.triangle(3, 4, 5));
    }
}
