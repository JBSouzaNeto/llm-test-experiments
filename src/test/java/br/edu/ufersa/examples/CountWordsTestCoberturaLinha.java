package br.edu.ufersa.examples;

import org.junit.Test;
import static org.junit.Assert.*;


public class CountWordsTestCoberturaLinha {

    private final CountWords countwords = new CountWords();

    @Test
    public void testCountWords_CT_CW_001() {
        // Objetivo: Cobrir a inicialização de words e last, o loop for,
        // a condição if dentro do loop (falsa), e o retorno final (sem o if adicional).
        CountWords counter = new CountWords();
        String input = "abc";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CT_CW_001 falhou: Deve retornar 0 para 'abc'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_002() {
        // Objetivo: Cobrir a condição if dentro do loop quando a last for 's'
        // e o caractere atual não for uma letra, e cobrir o if final quando last não for 'r' ou 's'.
        CountWords counter = new CountWords();
        String input = "testes.";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_002 falhou: Deve retornar 1 para 'testes.'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_003() {
        // Objetivo: Cobrir a condição if dentro do loop quando a last for 'r'
        // e o caractere atual não for uma letra, e cobrir o if final quando last não for 'r' ou 's'.
        CountWords counter = new CountWords();
        String input = "palavras!";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_003 falhou: Deve retornar 1 para 'palavras!'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_004() {
        // Objetivo: Cobrir o if final quando last for 's'.
        CountWords counter = new CountWords();
        String input = "casas";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_004 falhou: Deve retornar 1 para 'casas'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_005() {
        // Objetivo: Cobrir o if final quando last for 'r'.
        CountWords counter = new CountWords();
        String input = "amor";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_005 falhou: Deve retornar 1 para 'amor'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_006() {
        // Objetivo: Cobrir um cenário com múltiplas palavras que terminam em 's' ou 'r'
        // seguidas por um não-letra, e cobrir o if final sem ativação.
        CountWords counter = new CountWords();
        String input = "arvores flores carros.";
        int expected = 3;
        int actual = counter.count(input);
        assertEquals("CT_CW_006 falhou: Deve retornar 3 para 'arvores flores carros.'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_007() {
        // Objetivo: Cobrir uma string vazia para garantir o comportamento correto
        // (loop for não é executado, if final não é ativado).
        CountWords counter = new CountWords();
        String input = "";
        int expected = 0;
        int actual = counter.count(input);
        assertEquals("CT_CW_007 falhou: Deve retornar 0 para string vazia", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_008() {
        // Objetivo: Cobrir o caso onde a string contém apenas um caractere que ativa o if final.
        CountWords counter = new CountWords();
        String input = "s";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_008 falhou: Deve retornar 1 para 's'", expected, actual);
    }

    @Test
    public void testCountWords_CT_CW_009() {
        // Objetivo: Cobrir o caso onde a string contém apenas um caractere que ativa o if final.
        CountWords counter = new CountWords();
        String input = "r";
        int expected = 1;
        int actual = counter.count(input);
        assertEquals("CT_CW_009 falhou: Deve retornar 1 para 'r'", expected, actual);
    }
}