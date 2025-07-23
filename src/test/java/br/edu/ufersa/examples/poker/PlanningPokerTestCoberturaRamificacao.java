package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/429107e884ef
 * automatizado: https://g.co/gemini/share/ba86324c2941
 */

import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.*;

public class PlanningPokerTestCoberturaRamificacao {
    private PlanningPoker planningPoker;

    @Before
    public void setup() {
        planningPoker = new PlanningPoker();
    }

    // Cenário 1: Lista de Estimativas Nula
    // ID do Teste: PP-001
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas é null.
    // Entrada: estimates = null
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "Estimates can't be null".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_NullList_PP001() {
        try {
            planningPoker.identifyExtremes(null);
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("Estimates can't be null", e.getMessage());
        }
    }

    // Cenário 2: Lista de Estimativas com Tamanho Zero
    // ID do Teste: PP-002
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas está vazia.
    // Entrada: estimates = new ArrayList<>() (lista vazia)
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_EmptyList_PP002() {
        try {
            planningPoker.identifyExtremes(new ArrayList<>());
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    // Cenário 3: Lista de Estimativas com Tamanho Um
    // ID do Teste: PP-003
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas contém apenas um elemento.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 5))
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_SingleEstimateList_PP003() {
        try {
            planningPoker.identifyExtremes(Arrays.asList(new Estimate("Developer A", 5)));
            fail("Expected IllegalArgumentException was not thrown.");
        } catch (IllegalArgumentException e) {
            assertEquals("There has to be more than 1 estimate in the list", e.getMessage());
        }
    }

    // Cenário 4: Duas Estimativas Diferentes (Mínimo e Máximo Distintos)
    // ID do Teste: PP-004
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa quando há duas estimativas diferentes.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 3), new Estimate("Developer B", 8))
    // Saída Esperada: Arrays.asList("Developer A", "Developer B")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_TwoDifferentEstimates_PP004() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Developer A", 3),
                new Estimate("Developer B", 8)
        );
        List<String> expected = Arrays.asList("Developer A", "Developer B");
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 5: Múltiplas Estimativas (Mínimo e Máximo nos Extremos)
    // ID do Teste: PP-005
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa em uma lista com múltiplas estimativas, onde os extremos são claros.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 5), new Estimate("Dev B", 1), new Estimate("Dev C", 8), new Estimate("Dev D", 3))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_MultipleEstimatesExtremesClear_PP005() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 5),
                new Estimate("Dev B", 1),
                new Estimate("Dev C", 8),
                new Estimate("Dev D", 3)
        );
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 6: Múltiplas Estimativas (Mínimo e Máximo no Meio da Lista)
    // ID do Teste: PP-006
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa em uma lista com múltiplas estimativas, onde os extremos não são as primeiras nem as últimas entradas.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 8), new Estimate("Dev B", 1), new Estimate("Dev C", 13), new Estimate("Dev D", 5))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_MultipleEstimatesExtremesMiddle_PP006() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 8),
                new Estimate("Dev B", 1),
                new Estimate("Dev C", 13),
                new Estimate("Dev D", 5)
        );
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 7: Todas as Estimativas Iguais
    // ID do Teste: PP-007
    // Objetivo: Verificar se o método retorna uma lista vazia quando todas as estimativas são iguais.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 5), new Estimate("Dev B", 5), new Estimate("Dev C", 5))
    // Saída Esperada: Collections.emptyList()
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_AllEstimatesEqual_PP007() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 5),
                new Estimate("Dev B", 5),
                new Estimate("Dev C", 5)
        );
        List<String> expected = Collections.emptyList();
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 8: Duas Estimativas Iguais (Mínimo e Máximo Coincidentes)
    // ID do Teste: PP-008
    // Objetivo: Verificar se o método retorna uma lista vazia quando há duas estimativas iguais, implicando que lowestEstimate e highestEstimate serão a mesma instância ou equivalentes.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 8), new Estimate("Developer B", 8))
    // Saída Esperada: Collections.emptyList()
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_TwoEqualEstimates_PP008() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Developer A", 8),
                new Estimate("Developer B", 8)
        );
        List<String> expected = Collections.emptyList();
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 9: Estimativas com Valores Negativos
    // ID do Teste: PP-009
    // Objetivo: Verificar se o método lida corretamente com estimativas negativas.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev X", -5), new Estimate("Dev Y", -10), new Estimate("Dev Z", 0))
    // Saída Esperada: Arrays.asList("Dev Y", "Dev Z")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_NegativeEstimates_PP009() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev X", -5),
                new Estimate("Dev Y", -10),
                new Estimate("Dev Z", 0)
        );
        List<String> expected = Arrays.asList("Dev Y", "Dev Z");
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }

    // Cenário 10: Estimativas com Valor Zero
    // ID do Teste: PP-010
    // Objetivo: Verificar se o método lida corretamente com estimativas incluindo o valor zero.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 1), new Estimate("Dev B", 0), new Estimate("Dev C", 5))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void testIdentifyExtremes_ZeroEstimate_PP010() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 1),
                new Estimate("Dev B", 0),
                new Estimate("Dev C", 5)
        );
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        List<String> actual = planningPoker.identifyExtremes(estimates);
        assertEquals(expected, actual);
    }
}
