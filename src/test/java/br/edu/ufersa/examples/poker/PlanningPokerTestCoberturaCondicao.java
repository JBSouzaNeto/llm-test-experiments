package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/f53e1b929acf
 * automatizado: https://g.co/gemini/share/4d10364e04b0
 */

import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.*;

public class PlanningPokerTestCoberturaCondicao {

    private PlanningPoker planningPoker;

    @Before
    public void setUp() {
        planningPoker = new PlanningPoker();
    }

    // --- Condição: estimates == null ---

    /**
     * ID do Teste: PP-001
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas é null.
     * Entrada: estimates = null
     * Saída Esperada: IllegalArgumentException com a mensagem "Estimates can't be null"
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp001_testEstimatesNull() {
        try {
            planningPoker.identifyExtremes(null);
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("Estimates can't be null", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-002
     * Objetivo: Verificar o comportamento normal quando a lista de estimativas não é null.
     * Entrada: estimates = [new Estimate("Dev1", 5), new Estimate("Dev2", 8)]
     * Saída Esperada: ["Dev1", "Dev2"] (assumindo que "Dev1" é o menor e "Dev2" é o maior, ou vice-versa, dependendo da ordem)
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp002_testEstimatesNotNull() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 5),
                new Estimate("Dev2", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        // We need to check for both possible orders as the problem states "ou vice-versa"
        assertTrue(result.equals(Arrays.asList("Dev1", "Dev2")) || result.equals(Arrays.asList("Dev2", "Dev1")));
    }

    // --- Condição: estimates.size() <= 1 ---

    /**
     * ID do Teste: PP-003
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas está vazia (estimates.size() == 0).
     * Entrada: estimates = []
     * Saída Esperada: IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list"
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp003_testEmptyEstimatesList() {
        try {
            planningPoker.identifyExtremes(new ArrayList<>());
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-004
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas contém apenas uma estimativa (estimates.size() == 1).
     * Entrada: estimates = [new Estimate("Dev1", 5)]
     * Saída Esperada: IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list"
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp004_testSingleEstimateList() {
        try {
            List<Estimate> estimates = Collections.singletonList(new Estimate("Dev1", 5));
            planningPoker.identifyExtremes(estimates);
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-005
     * Objetivo: Verificar o comportamento normal quando a lista de estimativas tem mais de uma estimativa (estimates.size() > 1).
     * Entrada: estimates = [new Estimate("Dev1", 5), new Estimate("Dev2", 8)]
     * Saída Esperada: ["Dev1", "Dev2"] (ou ["Dev2", "Dev1"] dependendo de qual é o menor/maior)
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp005_testMultipleEstimatesList() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 5),
                new Estimate("Dev2", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        // We need to check for both possible orders as the problem states "ou vice-versa"
        assertTrue(result.equals(Arrays.asList("Dev1", "Dev2")) || result.equals(Arrays.asList("Dev2", "Dev1")));
    }

    // --- Condição: highestEstimate == null || estimate.getEstimate() > highestEstimate.getEstimate() ---

    /**
     * ID do Teste: PP-006
     * Objetivo: Verificar quando highestEstimate == null é verdadeiro (primeira iteração do loop).
     * Entrada: estimates = [new Estimate("DevA", 3), new Estimate("DevB", 5)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp006_testHighestEstimateInitiallyNull() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 3),
                new Estimate("DevB", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevA", "DevB"), result);
    }

    /**
     * ID do Teste: PP-007
     * Objetivo: Verificar quando highestEstimate == null é falso e estimate.getEstimate() > highestEstimate.getEstimate() é verdadeiro (encontrando uma nova estimativa mais alta).
     * Entrada: estimates = [new Estimate("Dev1", 5), new Estimate("Dev2", 8), new Estimate("Dev3", 3)]
     * Saída Esperada: ["Dev3", "Dev2"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp007_testNewHighestEstimateFound() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 5),
                new Estimate("Dev2", 8),
                new Estimate("Dev3", 3)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("Dev3", "Dev2"), result);
    }

    /**
     * ID do Teste: PP-008
     * Objetivo: Verificar quando highestEstimate == null é falso e estimate.getEstimate() > highestEstimate.getEstimate() é falso (a estimativa atual não é maior que a mais alta).
     * Entrada: estimates = [new Estimate("Dev1", 8), new Estimate("Dev2", 5)]
     * Saída Esperada: ["Dev2", "Dev1"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp008_testCurrentNotHigherThanHighest() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 8),
                new Estimate("Dev2", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("Dev2", "Dev1"), result);
    }

    // --- Condição: lowestEstimate == null || estimate.getEstimate() < lowestEstimate.getEstimate() ---

    /**
     * ID do Teste: PP-009
     * Objetivo: Verificar quando lowestEstimate == null é verdadeiro (primeira iteração do loop).
     * Entrada: estimates = [new Estimate("DevA", 3), new Estimate("DevB", 5)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp009_testLowestEstimateInitiallyNull() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 3),
                new Estimate("DevB", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevA", "DevB"), result);
    }

    /**
     * ID do Teste: PP-010
     * Objetivo: Verificar quando lowestEstimate == null é falso e estimate.getEstimate() < lowestEstimate.getEstimate() é verdadeiro (encontrando uma nova estimativa mais baixa).
     * Entrada: estimates = [new Estimate("Dev1", 5), new Estimate("Dev2", 3), new Estimate("Dev3", 8)]
     * Saída Esperada: ["Dev2", "Dev3"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp010_testNewLowestEstimateFound() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 5),
                new Estimate("Dev2", 3),
                new Estimate("Dev3", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("Dev2", "Dev3"), result);
    }

    /**
     * ID do Teste: PP-011
     * Objetivo: Verificar quando lowestEstimate == null é falso e estimate.getEstimate() < lowestEstimate.getEstimate() é falso (a estimativa atual não é menor que a mais baixa).
     * Entrada: estimates = [new Estimate("Dev1", 3), new Estimate("Dev2", 5)]
     * Saída Esperada: ["Dev1", "Dev2"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp011_testCurrentNotLowerThanLowest() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 3),
                new Estimate("Dev2", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("Dev1", "Dev2"), result);
    }

    // --- Condição: lowestEstimate.equals(highestEstimate) ---

    /**
     * ID do Teste: PP-012
     * Objetivo: Verificar quando lowestEstimate.equals(highestEstimate) é verdadeiro (todas as estimativas são iguais).
     * Entrada: estimates = [new Estimate("Dev1", 5), new Estimate("Dev2", 5), new Estimate("Dev3", 5)]
     * Saída Esperada: Collections.emptyList()
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp012_testAllEstimatesAreEqual() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 5),
                new Estimate("Dev2", 5),
                new Estimate("Dev3", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.isEmpty());
    }

    /**
     * ID do Teste: PP-013
     * Objetivo: Verificar quando lowestEstimate.equals(highestEstimate) é falso (existem estimativas diferentes).
     * Entrada: estimates = [new Estimate("Dev1", 3), new Estimate("Dev2", 5), new Estimate("Dev3", 8)]
     * Saída Esperada: ["Dev1", "Dev3"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp013_testEstimatesAreDifferent() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev1", 3),
                new Estimate("Dev2", 5),
                new Estimate("Dev3", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("Dev1", "Dev3"), result);
    }

    /**
     * ID do Teste: PP-014
     * Objetivo: Verificar o cenário onde há apenas duas estimativas, mas são diferentes.
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 10)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: Java 11+, JUnit 4
     */
    @Test
    public void pp014_testTwoDifferentEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 10)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevA", "DevB"), result);
    }
}
