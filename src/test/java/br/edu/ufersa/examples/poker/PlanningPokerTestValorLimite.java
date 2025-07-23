package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/204fdf9e7aa4
 * automatizado: https://g.co/gemini/share/9b79e3c8b5a8
 */

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class PlanningPokerTestValorLimite {

    private PlanningPoker planningPoker;

    @Before
    public void setUp() {
        planningPoker = new PlanningPoker();
    }

    // --- Casos de Teste ---

    /**
     * ID do Teste: PP-001
     * Objetivo: Testar o cenário básico com dois desenvolvedores e estimativas distintas.
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 5}, {"desenvolvedor": "Pedro", "estimativa": 8}]
     * Saída Esperada: ["Ana", "Pedro"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP001_basicScenarioTwoDevelopersDistinctEstimates() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 5),
                new Estimate("Pedro", 8)
        );
        List<String> expectedOutput = Arrays.asList("Ana", "Pedro");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-001 Falhou: Saída inesperada para dois desenvolvedores com estimativas distintas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-002
     * Objetivo: Testar o cenário básico com mais de dois desenvolvedores e estimativas distintas.
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 5}, {"desenvolvedor": "Pedro", "estimativa": 8}, {"desenvolvedor": "Carlos", "estimativa": 3}]
     * Saída Esperada: ["Carlos", "Pedro"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP002_basicScenarioMultipleDevelopersDistinctEstimates() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 5),
                new Estimate("Pedro", 8),
                new Estimate("Carlos", 3)
        );
        List<String> expectedOutput = Arrays.asList("Carlos", "Pedro");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-002 Falhou: Saída inesperada para múltiplos desenvolvedores com estimativas distintas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-003
     * Objetivo: Testar o cenário com estimativas iguais entre todos os desenvolvedores.
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 5}, {"desenvolvedor": "Pedro", "estimativa": 5}, {"desenvolvedor": "Carlos", "estimativa": 5}]
     * Saída Esperada: [] (Lista vazia, pois lowestEstimate.equals(highestEstimate) resulta em Collections.emptyList())
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP003_allEstimatesEqual() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 5),
                new Estimate("Pedro", 5),
                new Estimate("Carlos", 5)
        );
        List<String> expectedOutput = Collections.emptyList(); // Conforme a implementação, retorna lista vazia
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-003 Falhou: Saída inesperada quando todas as estimativas são iguais.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-004
     * Objetivo: Testar o cenário com estimativas mínimas e máximas nos extremos da lista de entrada.
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 10}, {"desenvolvedor": "Pedro", "estimativa": 5}, {"desenvolvedor": "Carlos", "estimativa": 1}]
     * Saída Esperada: ["Carlos", "Ana"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP004_minMaxEstimatesAtExtremes() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 10),
                new Estimate("Pedro", 5),
                new Estimate("Carlos", 1)
        );
        List<String> expectedOutput = Arrays.asList("Carlos", "Ana");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-004 Falhou: Saída inesperada para estimativas min/max nos extremos da lista.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-005
     * Objetivo: Testar o cenário com estimativas negativas (se permitido pela especificação).
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": -5}, {"desenvolvedor": "Pedro", "estimativa": 10}, {"desenvolvedor": "Carlos", "estimativa": 0}]
     * Saída Esperada: ["Ana", "Pedro"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP005_negativeEstimates() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", -5),
                new Estimate("Pedro", 10),
                new Estimate("Carlos", 0)
        );
        List<String> expectedOutput = Arrays.asList("Ana", "Pedro");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-005 Falhou: Saída inesperada para estimativas negativas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-006
     * Objetivo: Testar o cenário com um único desenvolvedor na lista (valor limite mínimo para a lista).
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 5}]
     * Saída Esperada: IllegalArgumentException
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testPP006_singleDeveloperInList() {
        List<Estimate> input = Collections.singletonList(new Estimate("Ana", 5));
        planningPoker.identifyExtremes(input);
    }

    /**
     * ID do Teste: PP-007
     * Objetivo: Testar o cenário com uma lista vazia (valor imediatamente abaixo do limite mínimo de um desenvolvedor).
     * Entrada: []
     * Saída Esperada: IllegalArgumentException
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testPP007_emptyList() {
        List<Estimate> input = new ArrayList<>();
        planningPoker.identifyExtremes(input);
    }

    /**
     * ID do Teste: PP-008
     * Objetivo: Testar o cenário com um grande número de desenvolvedores (valor acima do limite de um cenário "típico").
     * Entrada: [{"desenvolvedor": "D1", "estimativa": 1}, ..., {"desenvolvedor": "D50", "estimativa": 50}]
     * Saída Esperada: ["D1", "D50"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP008_largeNumberOfDevelopers() {
        List<Estimate> input = new ArrayList<>();
        for (int i = 1; i <= 50; i++) {
            input.add(new Estimate("D" + i, i));
        }
        List<String> expectedOutput = Arrays.asList("D1", "D50");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-008 Falhou: Saída inesperada para um grande número de desenvolvedores.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-009
     * Objetivo: Testar o cenário com valores de estimativa muito grandes (valor limite superior se houver um limite numérico).
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 1}, {"desenvolvedor": "Pedro", "estimativa": 999999999}]
     * Saída Esperada: ["Ana", "Pedro"]
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP009_veryLargeEstimates() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 1),
                new Estimate("Pedro", 999999999)
        );
        List<String> expectedOutput = Arrays.asList("Ana", "Pedro");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-009 Falhou: Saída inesperada para estimativas muito grandes.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: PP-010
     * Objetivo: Testar o cenário com nomes de desenvolvedores duplicados e estimativas diferentes.
     * Entrada: [{"desenvolvedor": "Ana", "estimativa": 5}, {"desenvolvedor": "Pedro", "estimativa": 8}, {"desenvolvedor": "Ana", "estimativa": 2}]
     * Saída Esperada: ["Ana", "Pedro"] (Considerando a "Ana" com estimativa 2 como a menor)
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test
    public void testPP010_duplicateDeveloperNamesDifferentEstimates() {
        List<Estimate> input = Arrays.asList(
                new Estimate("Ana", 5),
                new Estimate("Pedro", 8),
                new Estimate("Ana", 2) // Esta Ana tem a menor estimativa
        );
        List<String> expectedOutput = Arrays.asList("Ana", "Pedro");
        List<String> actualOutput = planningPoker.identifyExtremes(input);
        assertEquals("PP-010 Falhou: Saída inesperada para desenvolvedores duplicados com estimativas diferentes.", expectedOutput, actualOutput);
    }

    /**
     * Teste Adicional: Validar o caso de lista nula.
     * Objetivo: Garantir que a função lance IllegalArgumentException para entrada nula.
     * Entrada: null
     * Saída Esperada: IllegalArgumentException
     * Ambiente: Ambiente de execução do PlanningPoker.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testAdditional_nullList() {
        planningPoker.identifyExtremes(null);
    }
}
