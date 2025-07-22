package br.edu.ufersa.examples.words;
/*
 * script:https://g.co/gemini/share/29a372a26978
 * automatizado:https://g.co/gemini/share/3bbea80ba601
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class CountWordsTestValorLimite {
    private final CountWords CountWords = new CountWords();

    /**
     * ID do Teste: TW001
     * Objetivo: Testar uma frase com palavras que terminam em 's' e 'r', verificando um cenário básico e correto.
     * Entrada: "Os carros correm rápidos."
     * Saída Esperada: 3
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW001_BasicScenario() {
        String input = "Os carros correm rápidos.";
        int expectedOutput = 3;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW001: Cenário básico", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW002
     * Objetivo: Testar uma frase com palavras que terminam em 's' ou 'r' e estão imediatamente seguidas por um caractere não-letra (vírgula).
     * Entrada: "Cores, sons, e amores."
     * Saída Esperada: 3
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW002_WordsFollowedByComma() {
        String input = "Cores, sons, e amores.";
        int expectedOutput = 3;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW002: Palavras seguidas por vírgula", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW003
     * Objetivo: Testar uma frase com palavras que terminam em 's' ou 'r' e estão imediatamente seguidas por um caractere não-letra (ponto final).
     * Entrada: "Muitos valores."
     * Saída Esperada: 2
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW003_WordsFollowedByPeriod() {
        String input = "Muitos valores.";
        int expectedOutput = 2;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW003: Palavras seguidas por ponto final", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW004
     * Objetivo: Testar uma frase sem palavras que terminam em 's' ou 'r'.
     * Entrada: "A casa bonita."
     * Saída Esperada: 0
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW004_NoMatchingWords() {
        String input = "A casa bonita.";
        int expectedOutput = 0;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW004: Nenhuma palavra correspondente", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW005
     * Objetivo: Testar uma frase com uma única palavra que termina em 's'.
     * Entrada: "CansadoS"
     * Saída Esperada: 1
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW005_SingleWordEndingWithS() {
        String input = "CansadoS";
        int expectedOutput = 1;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW005: Uma única palavra terminada em 's'", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW006
     * Objetivo: Testar uma frase com uma única palavra que termina em 'r'.
     * Entrada: "Amor"
     * Saída Esperada: 1
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW006_SingleWordEndingWithR() {
        String input = "Amor";
        int expectedOutput = 1;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW006: Uma única palavra terminada em 'r'", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW007
     * Objetivo: Testar uma frase vazia.
     * Entrada: ""
     * Saída Esperada: 0
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW007_EmptyPhrase() {
        String input = "";
        int expectedOutput = 0;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW007: Frase vazia", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW008
     * Objetivo: Testar uma frase com apenas caracteres não-letra.
     * Entrada: "123 !@# $"
     * Saída Esperada: 0
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW008_NonAlphabeticCharactersOnly() {
        String input = "123 !@# $";
        int expectedOutput = 0;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW008: Apenas caracteres não-letra", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW009
     * Objetivo: Testar palavras que não terminam exatamente com 's' ou 'r', mas contêm 's' ou 'r' em outras posições.
     * Entrada: "Isso não é um erro."
     * Saída Esperada: 0
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW009_WordsContainingButNotEndingWithSOrR() {
        String input = "Isso não é um erro.";
        int expectedOutput = 0;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW009: Palavras contendo 's' ou 'r', mas não terminando com eles", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW010
     * Objetivo: Testar palavras com letras maiúsculas e minúsculas.
     * Entrada: "Carros novos e flores."
     * Saída Esperada: 3
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW010_MixedCaseWords() {
        String input = "Carros novos e flores.";
        int expectedOutput = 3;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW010: Palavras com letras maiúsculas e minúsculas", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW011
     * Objetivo: Testar uma frase com múltiplas ocorrências da mesma palavra terminada em 's' ou 'r'.
     * Entrada: "Amor, mais amor, puro amor."
     * Saída Esperada: 3
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW011_MultipleOccurrencesOfSameWord() {
        String input = "Amor, mais amor, puro amor.";
        int expectedOutput = 4;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW011: Múltiplas ocorrências da mesma palavra", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW012
     * Objetivo: Testar uma frase com espaços múltiplos entre as palavras.
     * Entrada: "Os   caminhos   longos."
     * Saída Esperada: 2
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW012_MultipleSpacesBetweenWords() {
        String input = "Os   caminhos   longos.";
        int expectedOutput = 3;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW012: Espaços múltiplos entre as palavras", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW013
     * Objetivo: Testar uma frase com números como separadores de palavras.
     * Entrada: "Casa123Amor456Flores"
     * Saída Esperada: 2
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW013_NumbersAsWordSeparators() {
        String input = "Casa123Amor456Flores";
        int expectedOutput = 2;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW013: Números como separadores de palavras", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW014
     * Objetivo: Testar uma frase que começa com um caractere não-letra.
     * Entrada: "!Rápido é demais"
     * Saída Esperada: 1
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW014_PhraseStartingWithNonAlpha() {
        String input = "!Rápido é demais";
        int expectedOutput = 1;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW014: Frase começando com caractere não-letra", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW015
     * Objetivo: Testar uma frase que termina com um caractere não-letra, com uma palavra terminada em 's' ou 'r' imediatamente antes.
     * Entrada: "Muitos ventos."
     * Saída Esperada: 2
     * Ambiente: Ambiente de execução padrão do programa CountWords.
     */
    @Test
    public void testTW015_PhraseEndingWithNonAlpha() {
        String input = "Muitos ventos.";
        int expectedOutput = 2;
        int actualOutput = CountWords.count(input);
        assertEquals("Falha no teste TW015: Frase terminando com caractere não-letra", expectedOutput, actualOutput);
    }
}