package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/57d7f87c2556
 * automatizado: https://g.co/gemini/share/5746899b4716
 */
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class PlanningPokerTestCoberturaRamificacao {
    private PlanningPoker planningPoker;

    @Before
    public void setUp() {
        planningPoker = new PlanningPoker();
    }

    // Cenário 1: Lista de Estimativas Nula
    // ID do Teste: PP-001
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas é null.
    // Entrada: estimates = null
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "Estimates can't be null".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_001_testNullEstimatesList() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            planningPoker.identifyExtremes(null);
        });
        assertEquals("Estimates can't be null", exception.getMessage());
    }

    // Cenário 2: Lista de Estimativas com Tamanho Zero
    // ID do Teste: PP-002
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas está vazia.
    // Entrada: estimates = new ArrayList<>() (lista vazia)
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_002_testEmptyEstimatesList() {
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            planningPoker.identifyExtremes(new ArrayList<>());
        });
        assertEquals("There has to be more than 1 estimate in the list", exception.getMessage());
    }

    // Cenário 3: Lista de Estimativas com Tamanho Um
    // ID do Teste: PP-003
    // Objetivo: Verificar se o método lança IllegalArgumentException quando a lista de estimativas contém apenas um elemento.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 5))
    // Saída Esperada: Lançamento de IllegalArgumentException com a mensagem "There has to be more than 1 estimate in the list".
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_003_testSingleEstimateList() {
        List<Estimate> estimates = Arrays.asList(new Estimate("Developer A", 5));
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            planningPoker.identifyExtremes(estimates);
        });
        assertEquals("There has to be more than 1 estimate in the list", exception.getMessage());
    }

    // Cenário 4: Duas Estimativas Diferentes (Mínimo e Máximo Distintos)
    // ID do Teste: PP-004
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa quando há duas estimativas diferentes.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 3), new Estimate("Developer B", 8))
    // Saída Esperada: Arrays.asList("Developer A", "Developer B")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_004_testTwoDifferentEstimates() {
        List<Estimate> estimates = Arrays.asList(new Estimate("Developer A", 3), new Estimate("Developer B", 8));
        List<String> result = planningPoker.identifyExtremes(estimates);
        List<String> expected = Arrays.asList("Developer A", "Developer B");
        assertEquals(expected, result);
    }

    // Cenário 5: Múltiplas Estimativas (Mínimo e Máximo nos Extremos)
    // ID do Teste: PP-005
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa em uma lista com múltiplas estimativas, onde os extremos são claros.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 5), new Estimate("Dev B", 1), new Estimate("Dev C", 8), new Estimate("Dev D", 3))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_005_testMultipleEstimatesExtremes() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 5),
                new Estimate("Dev B", 1),
                new Estimate("Dev C", 8),
                new Estimate("Dev D", 3)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        assertEquals(expected, result);
    }

    // Cenário 6: Múltiplas Estimativas (Mínimo e Máximo no Meio da Lista)
    // ID do Teste: PP-006
    // Objetivo: Verificar se o método identifica corretamente os desenvolvedores com a menor e a maior estimativa em uma lista com múltiplas estimativas, onde os extremos não são as primeiras nem as últimas entradas.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 8), new Estimate("Dev B", 1), new Estimate("Dev C", 13), new Estimate("Dev D", 5))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_006_testMultipleEstimatesMidListExtremes() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 8),
                new Estimate("Dev B", 1),
                new Estimate("Dev C", 13),
                new Estimate("Dev D", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        assertEquals(expected, result);
    }

    // Cenário 7: Todas as Estimativas Iguais
    // ID do Teste: PP-007
    // Objetivo: Verificar se o método retorna uma lista vazia quando todas as estimativas são iguais.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 5), new Estimate("Dev B", 5), new Estimate("Dev C", 5))
    // Saída Esperada: Collections.emptyList()
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_007_testAllEstimatesEqual() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 5),
                new Estimate("Dev B", 5),
                new Estimate("Dev C", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.isEmpty());
    }

    // Cenário 8: Duas Estimativas Iguais (Mínimo e Máximo Coincidentes)
    // ID do Teste: PP-008
    // Objetivo: Verificar se o método retorna uma lista vazia quando há duas estimativas iguais, implicando que lowestEstimate e highestEstimate serão a mesma instância ou equivalentes.
    // Entrada: estimates = Arrays.asList(new Estimate("Developer A", 8), new Estimate("Developer B", 8))
    // Saída Esperada: Collections.emptyList()
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_008_testTwoEqualEstimates() {
        List<Estimate> estimates = Arrays.asList(new Estimate("Developer A", 8), new Estimate("Developer B", 8));
        List<String> result = planningPoker.identifyExtremes(estimates);
        assertTrue(result.isEmpty());
    }

    // Cenário 9: Estimativas com Valores Negativos
    // ID do Teste: PP-009
    // Objetivo: Verificar se o método lida corretamente com estimativas negativas.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev X", -5), new Estimate("Dev Y", -10), new Estimate("Dev Z", 0))
    // Saída Esperada: Arrays.asList("Dev Y", "Dev Z")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_009_testNegativeEstimates() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev X", -5),
                new Estimate("Dev Y", -10),
                new Estimate("Dev Z", 0)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        List<String> expected = Arrays.asList("Dev Y", "Dev Z");
        assertEquals(expected, result);
    }

    // Cenário 10: Estimativas com Valor Zero
    // ID do Teste: PP-010
    // Objetivo: Verificar se o método lida corretamente com estimativas incluindo o valor zero.
    // Entrada: estimates = Arrays.asList(new Estimate("Dev A", 1), new Estimate("Dev B", 0), new Estimate("Dev C", 5))
    // Saída Esperada: Arrays.asList("Dev B", "Dev C")
    // Ambiente: JDK 11+, JUnit 4.
    @Test
    public void PP_010_testZeroEstimate() {
        List<Estimate> estimates = Arrays.asList(
                new Estimate("Dev A", 1),
                new Estimate("Dev B", 0),
                new Estimate("Dev C", 5)
        );
        List<String> result = planningPoker.identifyExtremes(estimates);
        List<String> expected = Arrays.asList("Dev B", "Dev C");
        assertEquals(expected, result);
    }

    // Método auxiliar para assertThrows, pois o JUnit 4 não o tem nativamente como o JUnit 5.
    // Este método simula o comportamento de assertThrows para exceções.
    private static Throwable assertThrows(Class<? extends Throwable> expectedType, Runnable runnable) {
        try {
            runnable.run();
            fail("Expected " + expectedType.getSimpleName() + " to be thrown, but nothing was thrown.");
        } catch (Throwable actualException) {
            if (expectedType.isInstance(actualException)) {
                return actualException;
            } else {
                fail("Expected " + expectedType.getSimpleName() + " to be thrown, but " + actualException.getClass().getSimpleName() + " was thrown instead.");
            }
        }
        return null; // Should not reach here
    }
}
