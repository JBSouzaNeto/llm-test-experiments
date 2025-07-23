package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/63441b779540
 * automatizado: https://g.co/gemini/share/86531dc6a7f7
 */

import org.junit.Before;
import org.junit.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.*;

public class PlanningPokerTestCoberturaLinha {

    private PlanningPoker planningPoker;

    @Before
    public void setUp() {
        planningPoker = new PlanningPoker();
    }

    // Teste ID: PP-001
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas é null.
    // Entrada: estimates = null
    // Saída Esperada: Lançar IllegalArgumentException com a mensagem "Estimates can't be null".
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp001_testNullEstimatesList() {
        try {
            planningPoker.identifyExtremes(null);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Estimates can't be null", e.getMessage());
        }
    }

    // Teste ID: PP-002
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas tem 0 elementos.
    // Entrada: estimates = [] (lista vazia)
    // Saída Esperada: Lançar IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp002_testEmptyEstimatesList() {
        try {
            planningPoker.identifyExtremes(Collections.emptyList());
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    // Teste ID: PP-003
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas tem apenas 1 elemento.
    // Entrada: estimates = [new Estimate("DevA", 5)]
    // Saída Esperada: Lançar IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp003_testSingleEstimateList() {
        List<Estimate> estimates = Collections.singletonList(new Estimate("DevA", 5));
        try {
            planningPoker.identifyExtremes(estimates);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    // Teste ID: PP-004
    // Objetivo: Verificar o cenário em que todas as estimativas são iguais.
    // Entrada: estimates = [new Estimate("DevA", 8), new Estimate("DevB", 8), new Estimate("DevC", 8)]
    // Saída Esperada: Collections.emptyList() (lista vazia)
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp004_testAllEstimatesAreEqual() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 8),
                new Estimate("DevB", 8),
                new Estimate("DevC", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.isEmpty());
    }

    // Teste ID: PP-005
    // Objetivo: Verificar um cenário com múltiplas estimativas, identificando corretamente o menor e o maior valor.
    // Entrada: estimates = [new Estimate("DevA", 3), new Estimate("DevB", 8), new Estimate("DevC", 5), new Estimate("DevD", 2)]
    // Saída Esperada: ["DevD", "DevB"] (menor e maior, respectivamente)
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp005_testMultipleEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 3),
                new Estimate("DevB", 8),
                new Estimate("DevC", 5),
                new Estimate("DevD", 2)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevD", "DevB"), result);
    }

    // Teste ID: PP-006
    // Objetivo: Verificar um cenário onde o menor valor é o primeiro elemento e o maior é o último.
    // Entrada: estimates = [new Estimate("DevA", 1), new Estimate("DevB", 5), new Estimate("DevC", 13)]
    // Saída Esperada: ["DevA", "DevC"]
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp006_testMinFirstMaxLast() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 1),
                new Estimate("DevB", 5),
                new Estimate("DevC", 13)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevA", "DevC"), result);
    }

    // Teste ID: PP-007
    // Objetivo: Verificar um cenário onde o maior valor é o primeiro elemento e o menor é o último.
    // Entrada: estimates = [new Estimate("DevA", 13), new Estimate("DevB", 5), new Estimate("DevC", 1)]
    // Saída Esperada: ["DevC", "DevA"]
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp007_testMaxFirstMinLast() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 13),
                new Estimate("DevB", 5),
                new Estimate("DevC", 1)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevC", "DevA"), result);
    }

    // Teste ID: PP-008
    // Objetivo: Verificar um cenário com estimativas negativas para garantir que o algoritmo lide corretamente com elas.
    // Entrada: estimates = [new Estimate("DevA", -3), new Estimate("DevB", -8), new Estimate("DevC", -5)]
    // Saída Esperada: ["DevB", "DevA"]
    // Ambiente: Java 8+, JUnit 4
    @Test
    public void pp008_testNegativeEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", -3),
                new Estimate("DevB", -8),
                new Estimate("DevC", -5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertEquals(Arrays.asList("DevB", "DevA"), result);
    }
}
