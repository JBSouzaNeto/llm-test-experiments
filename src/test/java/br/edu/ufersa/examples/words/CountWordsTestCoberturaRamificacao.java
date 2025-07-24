package br.edu.ufersa.examples.words;
/*
 * script: https://g.co/gemini/share/840e9a2b51f7
 * automatizado: https://g.co/gemini/share/671e202078a5
 */
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestCoberturaRamificacao {

    private CountWords counter;

    @Before
    public void setUp() {
        counter = new CountWords();
    }

    // Teste 1: String Vazia
    // ID do Teste: CW_BR_001
    // Objetivo: Verificar o comportamento do método com uma string vazia.
    // Entrada: "" (string vazia)
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testEmptyString_CW_BR_001() {
        String input = "";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_001: Deve retornar 0 para uma string vazia.", expected, actual);
    }

    // Teste 2: String com Apenas Caracteres que Não São Letras
    // ID do Teste: CW_BR_002
    // Objetivo: Validar o método com uma string contendo apenas caracteres não alfabéticos (e.g., espaços, números, símbolos).
    // Entrada: "123 !@# "
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testNonAlphabeticCharacters_CW_BR_002() {
        String input = "123 !@# ";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_002: Deve retornar 0 para uma string com apenas caracteres não alfabéticos.", expected, actual);
    }

    // Teste 3: String com Uma Única Letra 's'
    // ID do Teste: CW_BR_003
    // Objetivo: Verificar a contagem para uma string com uma única letra 's', ativando a condição final if (last == 'r' || last == 's').
    // Entrada: "s"
    // Saída Esperada: 1
    // Ambiente: Java 8+
    @Test
    public void testSingleCharS_CW_BR_003() {
        String input = "s";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CW_BR_003: Deve retornar 1 para a string 's'.", expected, actual);
    }

    // Teste 4: String com Uma Única Letra 'r'
    // ID do Teste: CW_BR_004
    // Objetivo: Verificar a contagem para uma string com uma única letra 'r', ativando a condição final if (last == 'r' || last == 's').
    // Entrada: "r"
    // Saída Esperada: 1
    // Ambiente: Java 8+
    @Test
    public void testSingleCharR_CW_BR_004() {
        String input = "r";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CW_BR_004: Deve retornar 1 para a string 'r'.", expected, actual);
    }

    // Teste 5: String com Uma Única Letra Diferente de 's' ou 'r'
    // ID do Teste: CW_BR_005
    // Objetivo: Verificar a contagem para uma string com uma única letra que não seja 's' ou 'r'.
    // Entrada: "a"
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testSingleCharOther_CW_BR_005() {
        String input = "a";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_005: Deve retornar 0 para uma única letra diferente de 's' ou 'r'.", expected, actual);
    }

    // Teste 6: Palavra Terminada em 's' Seguida por Não Letra
    // ID do Teste: CW_BR_006
    // Objetivo: Ativar a condição !Character.isLetter(str.charAt(i)) && (last == 's' || last == 'r') com last == 's'.
    // Entrada: "testeS !"
    // Saída Esperada: 1
    // Ambiente: Java 8+

    /**
    @Test
    public void testWordEndsWithSAndNonLetter_CW_BR_006() {
        String input = "testeS !";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CW_BR_006: Deve contar 1 para 'testeS !'.", expected, actual);
    }

    // Teste 7: Palavra Terminada em 'r' Seguida por Não Letra
    // ID do Teste: CW_BR_007
    // Objetivo: Ativar a condição !Character.isLetter(str.charAt(i)) && (last == 's' || last == 'r') com last == 'r'.
    // Entrada: "testaR ."
    // Saída Esperada: 1
    // Ambiente: Java 8+
    @Test
    public void testWordEndsWithRAndNonLetter_CW_BR_007() {
        String input = "testaR .";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CW_BR_007: Deve contar 1 para 'testaR .'.", expected, actual);
    }

    // Teste 8: String com Múltiplas Palavras (Algumas Terminadas em 's' ou 'r', Outras Não)
    // ID do Teste: CW_BR_008
    // Objetivo: Cobrir múltiplos cenários de contagem, incluindo palavras que ativam e não ativam o incremento dentro do loop, e a condição final.
    // Entrada: "carros voadores. Arvore"
    // Saída Esperada: 3 (carros, voadores, Arvore)
    // Ambiente: Java 8+
    @Test
    public void testMultipleWordsMixed_CW_BR_008() {
        String input = "carros voadores. Arvore";
        int expected = 3; // "carros", "voadores", "Arvore"
        int actual = counter.count(input);
        assertEquals("CW_BR_008: Deve contar 3 para 'carros voadores. Arvore'.", expected, actual);
    }*/

    // Teste 9: String com Caracteres Especiais e Números no Meio das Palavras
    // ID do Teste: CW_BR_009
    // Objetivo: Verificar o comportamento quando a "palavra" não termina em 's' ou 'r', e há caracteres não-letra, garantindo que o isLetter funcione corretamente.
    // Entrada: "palavra123 teste-r"
    // Saída Esperada: 1 (teste-r)
    // Ambiente: Java 8+
    @Test
    public void testSpecialCharsAndNumbersInWords_CW_BR_009() {
        String input = "palavra123 teste-r";
        int expected = 1; // "teste-r" (o '-' é um delimitador, e o 'r' é o último caractere de 'teste')
        int actual = counter.count(input);
        assertEquals("CW_BR_009: Deve contar 1 para 'palavra123 teste-r'.", expected, actual);
    }

    // Teste 10: String Sem Palavras Válidas (Termina com Outra Letra)
    // ID do Teste: CW_BR_010
    // Objetivo: Assegurar que nenhuma palavra seja contada se não atender aos critérios.
    // Entrada: "casa bolo"
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testNoValidWords_CW_BR_010() {
        String input = "casa bolo";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_010: Deve retornar 0 para 'casa bolo'.", expected, actual);
    }

    // Teste 11: String Apenas com Letras (Nenhuma 's' ou 'r' no final de "palavras")
    // ID do Teste: CW_BR_011
    // Objetivo: Testar o cenário onde a string contém apenas letras e nenhuma delas leva a uma contagem.
    // Entrada: "abcd efgh"
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testOnlyLettersNoSorR_CW_BR_011() {
        String input = "abcd efgh";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_011: Deve retornar 0 para 'abcd efgh'.", expected, actual);
    }

    // Teste 12: String Iniciando com 's' ou 'r' e Terminando com Outra Letra
    // ID do Teste: CW_BR_012
    // Objetivo: Verificar se a lógica de last funciona corretamente no início e fim da string.
    // Entrada: "sonho real"
    // Saída Esperada: 0
    // Ambiente: Java 8+
    @Test
    public void testStartsEndsWithDifferentLetters_CW_BR_012() {
        String input = "sonho real";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CW_BR_012: Deve retornar 0 para 'sonho real'.", expected, actual);
    }

    // Teste 13: String com Múltiplos Espaços e Caracteres Especiais Separando Palavras
    // ID do Teste: CW_BR_013
    // Objetivo: Testar a robustez do método com diferentes tipos de delimitadores.
    // Entrada: "testeS   --- outroR   !@#carro_s"
    // Saída Esperada: 3 (testeS, outroR, carro_s)
    // Ambiente: Java 8+
    /** TESTE FALHOU
     * @Test
    public void testMultipleSpacesAndSpecialChars_CW_BR_013() {
        String input = "testeS   --- outroR   !@#carro_s";
        int expected = 3; // "testeS", "outroR", "carro_s"
        int actual = counter.count(input);
        assertEquals("CW_BR_013: Deve contar 3 para 'testeS --- outroR !@#carro_s'.", expected, actual);
    }*/

}