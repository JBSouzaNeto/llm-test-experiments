package br.edu.ufersa.examples.poker;
//Automação: https://g.co/gemini/share/895d690a01eb

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PlanningPokerTestSemCriterio {

    private PlanningPoker planningPoker;

    @Before
    public void setUp() {
        planningPoker = new PlanningPoker();
    }

    // --- Casos de Teste para o Método identifyExtremes ---

    /**
     * ID do Teste: PP_001
     * Objetivo: Verificar se o método retorna os desenvolvedores com a estimativa mais baixa e mais alta em um cenário padrão.
     * Entrada: [Est_A: 1, Est_B: 5, Est_C: 8, Est_D: 3]
     * Saída Esperada: ["DeveloperA", "DeveloperC"]
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_001_shouldIdentifyLowestAndHighestEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 1),
                new Estimate("DeveloperB", 5),
                new Estimate("DeveloperC", 8),
                new Estimate("DeveloperD", 3)
        );
        List<String> expectedDevelopers = Arrays.asList("DeveloperA", "DeveloperC");
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertEquals(expectedDevelopers, actualDevelopers);
    }

    /**
     * ID do Teste: PP_002
     * Objetivo: Verificar se o método trata corretamente estimativas negativas.
     * Entrada: [Est_X: -5, Est_Y: 0, Est_Z: 10]
     * Saída Esperada: ["DeveloperX", "DeveloperZ"]
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_002_shouldHandleNegativeEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperX", -5),
                new Estimate("DeveloperY", 0),
                new Estimate("DeveloperZ", 10)
        );
        List<String> expectedDevelopers = Arrays.asList("DeveloperX", "DeveloperZ");
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertEquals(expectedDevelopers, actualDevelopers);
    }

    /**
     * ID do Teste: PP_003
     * Objetivo: Verificar se o método lida com múltiplas estimativas iguais à mais baixa.
     * Entrada: [Est_A: 2, Est_B: 2, Est_C: 7]
     * Saída Esperada: ["DeveloperA", "DeveloperC"] (ou "DeveloperB", "DeveloperC" - dependendo da primeira ocorrência, mas o importante é que seja um dos menores)
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_003_shouldHandleMultipleLowestEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 2),
                new Estimate("DeveloperB", 2),
                new Estimate("DeveloperC", 7)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DeveloperA") || result.contains("DeveloperB")); // Uma das menores
        assertTrue(result.contains("DeveloperC")); // A maior
        assertEquals(2, result.size()); // Apenas dois desenvolvedores são retornados
    }

    /**
     * ID do Teste: PP_004
     * Objetivo: Verificar se o método lida com múltiplas estimativas iguais à mais alta.
     * Entrada: [Est_A: 1, Est_B: 5, Est_C: 5]
     * Saída Esperada: ["DeveloperA", "DeveloperB"] (ou "DeveloperA", "DeveloperC" - dependendo da primeira ocorrência, mas o importante é que seja um dos maiores)
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_004_shouldHandleMultipleHighestEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 1),
                new Estimate("DeveloperB", 5),
                new Estimate("DeveloperC", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DeveloperA")); // A menor
        assertTrue(result.contains("DeveloperB") || result.contains("DeveloperC")); // Uma das maiores
        assertEquals(2, result.size()); // Apenas dois desenvolvedores são retornados
    }

    /**
     * ID do Teste: PP_005
     * Objetivo: Verificar se o método retorna uma lista vazia quando todas as estimativas são iguais.
     * Entrada: [Est_A: 5, Est_B: 5, Est_C: 5]
     * Saída Esperada: [] (lista vazia)
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_005_shouldReturnEmptyListWhenAllEstimatesAreEqual() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 5),
                new Estimate("DeveloperB", 5),
                new Estimate("DeveloperC", 5)
        );
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertTrue(actualDevelopers.isEmpty());
    }

    /**
     * ID do Teste: PP_006
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas é nula.
     * Entrada: null
     * Saída Esperada: IllegalArgumentException com mensagem "Estimates can't be null"
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test(expected = IllegalArgumentException.class)
    public void PP_006_shouldThrowExceptionWhenEstimatesAreNull() {
        planningPoker.identifyExtremes(null);
    }

    /**
     * ID do Teste: PP_007
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas tem 0 elementos.
     * Entrada: []
     * Saída Esperada: IllegalArgumentException com mensagem "There has to be more than 1 estimate in the list"
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test(expected = IllegalArgumentException.class)
    public void PP_007_shouldThrowExceptionWhenEstimatesAreEmpty() {
        planningPoker.identifyExtremes(new ArrayList<>());
    }

    /**
     * ID do Teste: PP_008
     * Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas tem apenas 1 elemento.
     * Entrada: [Est_A: 10]
     * Saída Esperada: IllegalArgumentException com mensagem "There has to be more than 1 estimate in the list"
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test(expected = IllegalArgumentException.class)
    public void PP_008_shouldThrowExceptionWhenEstimatesHaveOnlyOneElement() {
        List<Estimate> estimates = Collections.singletonList(new Estimate("DeveloperA", 10));
        planningPoker.identifyExtremes(estimates);
    }

    /**
     * ID do Teste: PP_009
     * Objetivo: Verificar se o método funciona corretamente com um grande número de estimativas.
     * Entrada: Lista com 1000 estimativas, com extremos no início e no fim.
     * Saída Esperada: ["Developer0", "Developer999"]
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_009_shouldHandleLargeNumberOfEstimates() {
        List<Estimate> estimates = new ArrayList<>();
        estimates.add(new Estimate("Developer0", 1)); // Menor
        for (int i = 1; i < 999; i++) {
            estimates.add(new Estimate("Developer" + i, i + 1));
        }
        estimates.add(new Estimate("Developer999", 1000)); // Maior

        List<String> expectedDevelopers = Arrays.asList("Developer0", "Developer999");
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertEquals(expectedDevelopers, actualDevelopers);
    }

    /**
     * ID do Teste: PP_010
     * Objetivo: Verificar se o método funciona corretamente quando as estimativas mais baixa e mais alta estão em posições intermediárias.
     * Entrada: [Est_A: 5, Est_B: 1, Est_C: 10, Est_D: 3]
     * Saída Esperada: ["DeveloperB", "DeveloperC"]
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_010_shouldIdentifyExtremesInMiddleOfList() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 5),
                new Estimate("DeveloperB", 1),
                new Estimate("DeveloperC", 10),
                new Estimate("DeveloperD", 3)
        );
        List<String> expectedDevelopers = Arrays.asList("DeveloperB", "DeveloperC");
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertEquals(expectedDevelopers, actualDevelopers);
    }

    /**
     * ID do Teste: PP_011
     * Objetivo: Verificar se o método funciona corretamente com apenas duas estimativas, sendo uma baixa e outra alta.
     * Entrada: [Est_A: 1, Est_B: 10]
     * Saída Esperada: ["DeveloperA", "DeveloperB"]
     * Ambiente de Teste: JUnit 4, Java Development Kit (JDK)
     */
    @Test
    public void PP_011_shouldWorkWithTwoEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DeveloperA", 1),
                new Estimate("DeveloperB", 10)
        );
        List<String> expectedDevelopers = Arrays.asList("DeveloperA", "DeveloperB");
        List<String> actualDevelopers = planningPoker.identifyExtremes(estimates);
        assertEquals(expectedDevelopers, actualDevelopers);
    }
}
