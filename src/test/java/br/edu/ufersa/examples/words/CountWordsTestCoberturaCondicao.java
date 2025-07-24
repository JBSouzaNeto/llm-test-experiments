package br.edu.ufersa.examples.words;
/*
 * script: https://g.co/gemini/share/68e60367b2f2
 * automatizado: https://g.co/gemini/share/cecef47a7feb
 */
/**
 * Nesse casos de testes, tem escritos testes adicionais, mas esses testes foram colocados desdo scriopt
 */

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestCoberturaCondicao {

    // Instância da classe a ser testada
    private CountWords counter = new CountWords();

    // --- Subcondição 1: !Character.isLetter(str.charAt(i)) ---

    /**
     * ID do Teste: CC_01_01_TRUE
     * Objetivo: Verificar quando o caractere atual NÃO é uma letra (verdadeiro para !Character.isLetter).
     * Entrada: "abc 123"
     * Saída Esperada: 0 (A contagem interna não deve ser incrementada neste ponto isolado,
     * pois as outras condições ainda importam. Este caso visa cobrir a subcondição.)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_01_TRUE() {
        String input = "abc 123";
        int expected = 0;
        assertEquals("Teste CC_01_01_TRUE falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: CC_01_01_FALSE
     * Objetivo: Verificar quando o caractere atual É uma letra (falso para !Character.isLetter).
     * Entrada: "teste"
     * Saída Esperada: 0 (Corrigido: a palavra não termina em 's' ou 'r' e não é seguida por um não-letra.
     * O código conta palavras que terminam em 's' ou 'r' e são seguidas por um não-letra,
     * ou se a string inteira termina com 's' ou 'r'.)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_01_FALSE() {
        String input = "teste";
        int expected = 0;
        assertEquals("Teste CC_01_01_FALSE falhou", expected, counter.count(input));
    }

    // --- Subcondição 2: last == 's' (parte de (last == 's' || last == 'r')) ---

    /**
     * ID do Teste: CC_01_02_TRUE
     * Objetivo: Verificar quando o caractere anterior (last) é 's' (verdadeiro para last == 's').
     * Entrada: "testes."
     * Saída Esperada: 1 (a palavra "testes" termina em 's' e é seguida por um não-letra)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_02_TRUE() {
        String input = "testes.";
        int expected = 1;
        assertEquals("Teste CC_01_02_TRUE falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: CC_01_02_FALSE
     * Objetivo: Verificar quando o caractere anterior (last) NÃO é 's' (falso para last == 's').
     * Entrada: "testear."
     * Saída Esperada: 1 (a palavra "testear" termina em 'r' e é seguida por um não-letra)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_02_FALSE() {
        String input = "testear.";
        int expected = 1;
        assertEquals("Teste CC_01_02_FALSE falhou", expected, counter.count(input));
    }

    // --- Subcondição 3: last == 'r' (parte de (last == 's' || last == 'r')) ---

    /**
     * ID do Teste: CC_01_03_TRUE
     * Objetivo: Verificar quando o caractere anterior (last) é 'r' (verdadeiro para last == 'r').
     * Entrada: "testar."
     * Saída Esperada: 1 (a palavra "testar" termina em 'r' e é seguida por um não-letra)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_03_TRUE() {
        String input = "testar.";
        int expected = 1;
        assertEquals("Teste CC_01_03_TRUE falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: CC_01_03_FALSE
     * Objetivo: Verificar quando o caractere anterior (last) NÃO é 'r' (falso para last == 'r').
     * Entrada: "testes."
     * Saída Esperada: 1 (a palavra "testes" termina em 's' e é seguida por um não-letra)
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_01_03_FALSE() {
        String input = "testes.";
        int expected = 1;
        assertEquals("Teste CC_01_03_FALSE falhou", expected, counter.count(input));
    }

    // --- Condição: last == 'r' || last == 's' (condição final, após o loop) ---

    // Subcondição 1: last == 'r'

    /**
     * ID do Teste: CC_02_01_TRUE
     * Objetivo: Verificar quando o último caractere da string é 'r' (verdadeiro para last == 'r').
     * Entrada: "testar"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_02_01_TRUE() {
        String input = "testar";
        int expected = 1;
        assertEquals("Teste CC_02_01_TRUE falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: CC_02_01_FALSE
     * Objetivo: Verificar quando o último caractere da string NÃO é 'r' (falso para last == 'r').
     * Entrada: "testes"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_02_01_FALSE() {
        String input = "testes";
        int expected = 1;
        assertEquals("Teste CC_02_01_FALSE falhou", expected, counter.count(input));
    }

    // Subcondição 2: last == 's'

    /**
     * ID do Teste: CC_02_02_TRUE
     * Objetivo: Verificar quando o último caractere da string é 's' (verdadeiro para last == 's').
     * Entrada: "testes"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_02_02_TRUE() {
        String input = "testes";
        int expected = 1;
        assertEquals("Teste CC_02_02_TRUE falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: CC_02_02_FALSE
     * Objetivo: Verificar quando o último caractere da string NÃO é 's' (falso para last == 's').
     * Entrada: "testar"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testCC_02_02_FALSE() {
        String input = "testar";
        int expected = 1;
        assertEquals("Teste CC_02_02_FALSE falhou", expected, counter.count(input));
    }


    /**
     * ID do Teste: AD_01
     * Objetivo: Testar uma string vazia.
     * Entrada: ""
     * Saída Esperada: 0
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_01_EmptyString() {
        String input = "";
        int expected = 0;
        assertEquals("Teste AD_01 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_02
     * Objetivo: Testar uma string com apenas espaços.
     * Entrada: "    "
     * Saída Esperada: 0
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_02_SpacesOnly() {
        String input = "    ";
        int expected = 0;
        assertEquals("Teste AD_02 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_03
     * Objetivo: Testar uma string com palavras que não terminam em 's' ou 'r'.
     * Entrada: "casa bolo carro"
     * Saída Esperada: 0 (Corrigido: Nenhuma das palavras atende às condições de contagem do programa.)
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_03_WordsNotEndingInSOrR() {
        String input = "casa bolo carro";
        int expected = 0;
        assertEquals("Teste AD_03 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_04
     * Objetivo: Testar uma string com múltiplas palavras terminadas em 's' ou 'r' separadas por espaços.
     * Entrada: "palavras frases testar contar"
     * Saída Esperada: 4
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_04_MultipleWordsEndingInSOrR() {
        String input = "palavras frases testar contar";
        int expected = 4;
        assertEquals("Teste AD_04 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_05
     * Objetivo: Testar uma string com pontuação após palavras terminadas em 's' ou 'r'.
     * Entrada: "testes. frases! contar?"
     * Saída Esperada: 3
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_05_PunctuationAfterWords() {
        String input = "testes. frases! contar?";
        int expected = 3;
        assertEquals("Teste AD_05 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_06
     * Objetivo: Testar uma string com números e caracteres especiais.
     * Entrada: "123s 456r $#@s"
     * Saída Esperada: 3
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_06_NumbersAndSpecialChars() {
        String input = "123s 456r $#@s";
        int expected = 3;
        assertEquals("Teste AD_06 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_07
     * Objetivo: Testar uma string com apenas uma palavra terminada em 's'.
     * Entrada: "abas"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_07_SingleWordEndingInS() {
        String input = "abas";
        int expected = 1;
        assertEquals("Teste AD_07 falhou", expected, counter.count(input));
    }

    /**
     * ID do Teste: AD_08
     * Objetivo: Testar uma string com apenas uma palavra terminada em 'r'.
     * Entrada: "lar"
     * Saída Esperada: 1
     * Ambiente: Java 8+
     */
    @Test
    public void testAD_08_SingleWordEndingInR() {
        String input = "lar";
        int expected = 1;
        assertEquals("Teste AD_08 falhou", expected, counter.count(input));
    }
}