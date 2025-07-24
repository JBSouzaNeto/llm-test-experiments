package br.edu.ufersa.examples.words;
/*
 * script: https://g.co/gemini/share/79d2ab44f7d0
 * automatizado: https://g.co/gemini/share/c2d65983898f
 */

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestCoberturaLinha {

    /**
    @Test
    public void TC_CW_001_testBasicPath() {
        // ID do Teste: TC_CW_001
        // Objetivo: Verificar o caminho básico de contagem de palavras onde a string termina com 's' ou 'r' e contém caracteres não-letra precedidos por 's' ou 'r'.
        // Entrada: "cars and bikes"
        // Saída Esperada: 3
        CountWords counter = new CountWords();
        String input = "cars and bikes";
        int expected = 3;
        int actual = counter.count(input);
        assertEquals("TC_CW_001 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }*/

    @Test
    public void TC_CW_002_testEmptyString() {
        // ID do Teste: TC_CW_002
        // Objetivo: Verificar a contagem de palavras em uma string vazia para cobrir o laço for não sendo executado e o if (last == 'r' || last == 's') não sendo acionado.
        // Entrada: ""
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        String input = "";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("TC_CW_002 Falhou: A contagem de palavras não corresponde à esperada para string vazia.", expected, actual);
    }

    @Test
    public void TC_CW_003_testNoRandSNonAlpha() {
        // ID do Teste: TC_CW_003
        // Objetivo: Verificar a contagem de palavras em uma string que não termina com 'r' ou 's' e não possui caracteres não-letra precedidos por 's' ou 'r'.
        // Entrada: "hello world"
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        String input = "hello world";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("TC_CW_003 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }

    /**
    @Test
    public void TC_CW_004_testEndsWithRAndNonAlpha() {
        // ID do Teste: TC_CW_004
        // Objetivo: Verificar a contagem de palavras onde a string termina com 'r' e contém um caractere não-letra precedido por 'r'.
        // Entrada: "programmer!"
        // Saída Esperada: 2
        CountWords counter = new CountWords();
        String input = "programmer!";
        int expected = 2;
        int actual = counter.count(input);
        assertEquals("TC_CW_004 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }*/

    @Test
    public void TC_CW_005_testMultipleSpacesAndSpecialChars() {
        // ID do Teste: TC_CW_005
        // Objetivo: Verificar a contagem de palavras com múltiplos espaços e caracteres especiais, cobrindo o comportamento do if dentro do laço for e do if final.
        // Entrada: "test! case with s p a c e s?"
        // Saída Esperada: 2
        CountWords counter = new CountWords();
        String input = "test! case with s p a c e s?";
        int expected = 2;
        int actual = counter.count(input);
        assertEquals("TC_CW_005 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }

    @Test
    public void TC_CW_006_testSingleCharSorR() {
        // ID do Teste: TC_CW_006
        // Objetivo: Cobrir o caso em que a string contém apenas um caractere que é 's' ou 'r'.
        // Entrada: "s"
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        String input = "s";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("TC_CW_006 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }

    @Test
    public void TC_CW_007_testSingleCharNotSorR() {
        // ID do Teste: TC_CW_007
        // Objetivo: Cobrir o caso em que a string contém apenas um caractere que não é 's' nem 'r'.
        // Entrada: "a"
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        String input = "a";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("TC_CW_007 Falhou: A contagem de palavras não corresponde à esperada para '" + input + "'", expected, actual);
    }

}