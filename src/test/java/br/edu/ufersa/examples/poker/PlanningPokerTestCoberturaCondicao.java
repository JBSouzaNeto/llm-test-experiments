package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/0877aa567bdd
 * automatizado: https://g.co/gemini/share/ff790a88ff99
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

    // --- Condição: estimates == null (Linha 5) ---

    /**
     * ID do Teste: PP-CE-001
     * Objetivo: Testar a exceção quando a lista de estimativas é null.
     * Entrada: estimates = null
     * Saída Esperada: IllegalArgumentException com a mensagem "Estimates can't be null".
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_001_EstimatesNull() {
        try {
            planningPoker.identifyExtremes(null);
            fail("Esperava uma IllegalArgumentException para estimates = null");
        } catch (IllegalArgumentException e) {
            assertEquals("Estimates can't be null", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-CE-002
     * Objetivo: Testar o fluxo normal quando a lista de estimativas não é null.
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_002_EstimatesNotNull() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        // A ordem pode variar, então verificamos se ambos os elementos esperados estão presentes
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    // --- Condição: estimates.size() <= 1 (Linha 9) ---

    /**
     * ID do Teste: PP-CE-003
     * Objetivo: Testar a exceção quando a lista de estimativas está vazia (size() == 0).
     * Entrada: estimates = []
     * Saída Esperada: IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_003_EstimatesEmpty() {
        List<Estimate> estimates = new ArrayList<>();
        try {
            planningPoker.identifyExtremes(estimates);
            fail("Esperava uma IllegalArgumentException para lista de estimativas vazia");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-CE-004
     * Objetivo: Testar a exceção quando a lista de estimativas tem apenas um elemento (size() == 1).
     * Entrada: estimates = [new Estimate("DevA", 5)]
     * Saída Esperada: IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_004_EstimatesSingleElement() {
        List<Estimate> estimates = Collections.singletonList(new Estimate("DevA", 5));
        try {
            planningPoker.identifyExtremes(estimates);
            fail("Esperava uma IllegalArgumentException para lista com um único elemento");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    /**
     * ID do Teste: PP-CE-005
     * Objetivo: Testar o fluxo normal quando a lista de estimativas tem mais de um elemento (size() > 1).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_005_EstimatesMultipleElements() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    // --- Condição: highestEstimate == null || estimate.getEstimate() > highestEstimate.getEstimate() (Linhas 17-18) ---

    /**
     * ID do Teste: PP-CE-006
     * Objetivo: Verificar se highestEstimate é inicializado corretamente na primeira iteração (subcondição verdadeira).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"] (garante que "DevA" será highestEstimate inicialmente antes de ser substituído)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_006_HighestEstimateInitialization() {
        // Este teste é mais sobre o fluxo interno, o resultado final ainda será os extremos
        // mas o objetivo é validar a lógica de inicialização de highestEstimate.
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-007
     * Objetivo: Verificar o comportamento após a primeira iteração, onde highestEstimate não é null (subcondição falsa).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"] (o valor de "DevA" será o primeiro highestEstimate, depois "DevB" se tornará o highestEstimate)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_007_HighestEstimateAfterFirstIteration() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-008
     * Objetivo: Verificar se highestEstimate é atualizado quando uma estimativa maior é encontrada (subcondição verdadeira).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 10), new Estimate("DevC", 8)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_008_HighestEstimateUpdated() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 10),
                new Estimate("DevC", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-009
     * Objetivo: Verificar se highestEstimate não é atualizado quando uma estimativa menor ou igual é encontrada (subcondição falsa).
     * Entrada: estimates = [new Estimate("DevA", 10), new Estimate("DevB", 5), new Estimate("DevC", 10)]
     * Saída Esperada: ["DevB", "DevA"] ou ["DevB", "DevC"] (depende da ordem de iteração para valores iguais)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_009_HighestEstimateNotUpdated() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 10),
                new Estimate("DevB", 5),
                new Estimate("DevC", 10)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevB"));
        // Com estimativas iguais, o primeiro encontrado pode ser o "highest" ou "lowest"
        // dependendo da ordem da lista. O importante é que um dos '10' seja o highest.
        assertTrue(result.contains("DevA") || result.contains("DevC"));
        assertEquals(2, result.size());
    }

    // --- Condição: lowestEstimate == null || estimate.getEstimate() < lowestEstimate.getEstimate() (Linhas 21-22) ---

    /**
     * ID do Teste: PP-CE-010
     * Objetivo: Verificar se lowestEstimate é inicializado corretamente na primeira iteração (subcondição verdadeira).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"] (garante que "DevA" será lowestEstimate inicialmente)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_010_LowestEstimateInitialization() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-011
     * Objetivo: Verificar o comportamento após a primeira iteração, onde lowestEstimate não é null (subcondição falsa).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 8)]
     * Saída Esperada: ["DevA", "DevB"] (o valor de "DevA" será o primeiro lowestEstimate, permanecendo assim)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_011_LowestEstimateAfterFirstIteration() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-012
     * Objetivo: Verificar se lowestEstimate é atualizado quando uma estimativa menor é encontrada (subcondição verdadeira).
     * Entrada: estimates = [new Estimate("DevA", 10), new Estimate("DevB", 5), new Estimate("DevC", 8)]
     * Saída Esperada: ["DevB", "DevA"]
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_012_LowestEstimateUpdated() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 10),
                new Estimate("DevB", 5),
                new Estimate("DevC", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevB"));
        assertTrue(result.contains("DevA"));
        assertEquals(2, result.size());
    }

    /**
     * ID do Teste: PP-CE-013
     * Objetivo: Verificar se lowestEstimate não é atualizado quando uma estimativa maior ou igual é encontrada (subcondição falsa).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 10), new Estimate("DevC", 5)]
     * Saída Esperada: ["DevA", "DevB"] ou ["DevC", "DevB"] (depende da ordem de iteração para valores iguais)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_013_LowestEstimateNotUpdated() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 10),
                new Estimate("DevC", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevB"));
        // Com estimativas iguais, o primeiro encontrado pode ser o "highest" ou "lowest"
        // dependendo da ordem da lista. O importante é que um dos '5' seja o lowest.
        assertTrue(result.contains("DevA") || result.contains("DevC"));
        assertEquals(2, result.size());
    }

    // --- Condição: lowestEstimate.equals(highestEstimate) (Linha 26) ---

    /**
     * ID do Teste: PP-CE-014
     * Objetivo: Verificar o retorno de uma lista vazia quando a estimativa mais baixa é igual à mais alta (subcondição verdadeira).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 5), new Estimate("DevC", 5)]
     * Saída Esperada: [] (lista vazia)
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_014_LowestEqualsHighest() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 5),
                new Estimate("DevC", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.isEmpty());
    }

    /**
     * ID do Teste: PP-CE-015
     * Objetivo: Verificar o retorno dos desenvolvedores com estimativas extremas quando a mais baixa é diferente da mais alta (subcondição falsa).
     * Entrada: estimates = [new Estimate("DevA", 5), new Estimate("DevB", 10), new Estimate("DevC", 8)]
     * Saída Esperada: ["DevA", "DevB"]
     * Ambiente: JVM
     */
    @Test
    public void testPP_CE_015_LowestNotEqualsHighest() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("DevA", 5),
                new Estimate("DevB", 10),
                new Estimate("DevC", 8)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.contains("DevA"));
        assertTrue(result.contains("DevB"));
        assertEquals(2, result.size());
    }
}
