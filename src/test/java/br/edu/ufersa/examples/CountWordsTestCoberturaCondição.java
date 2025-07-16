package br.edu.ufersa.examples;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestCoberturaCondição {

    private CountWords counter = new CountWords();

    @Test
    public void CT001_Subcondition1_1_True() {
        // Objetivo: Validar !Character.isLetter(str.charAt(i)) como verdadeiro (caractere atual não é letra).
        // Entrada: "testes."
        // Saída Esperada: 1
        assertEquals("CT001 falhou: Caractere não-letra após 's'", 1, counter.count("testes."));
    }

    @Test
    public void CT002_Subcondition1_1_False() {
        // Objetivo: Validar !Character.isLetter(str.charAt(i)) como falso (caractere atual é letra).
        // Entrada: "teste"
        // Saída Esperada: 0
        assertEquals("CT002 falhou: Apenas letras na string", 0, counter.count("teste"));
    }

    // Subcondição 1.2: `last == 's'`

    @Test
    public void CT003_Subcondition1_2_True() {
        // Objetivo: Validar last == 's' como verdadeiro (último caractere era 's').
        // Entrada: "carros!"
        // Saída Esperada: 1
        assertEquals("CT003 falhou: 's' seguido por caractere não-letra", 1, counter.count("carros!"));
    }

    @Test
    public void CT004_Subcondition1_2_False_LastWasR() {
        // Objetivo: Validar last == 's' como falso (último caractere não era 's', mas era 'r').
        // Entrada: "motor,"
        // Saída Esperada: 1
        assertEquals("CT004 falhou: 'r' seguido por caractere não-letra", 1, counter.count("motor,"));
    }

    // Subcondição 1.3: `last == 'r'`

    @Test
    public void CT005_Subcondition1_3_True() {
        // Objetivo: Validar last == 'r' como verdadeiro (último caractere era 'r').
        // Entrada: "favor?"
        // Saída Esperada: 1
        assertEquals("CT005 falhou: 'r' seguido por caractere não-letra", 1, counter.count("favor?"));
    }

    @Test
    public void CT006_Subcondition1_3_False_LastWasS() {
        // Objetivo: Validar last == 'r' como falso (último caractere não era 'r', mas era 's').
        // Entrada: "atlas!"
        // Saída Esperada: 1
        assertEquals("CT006 falhou: 's' seguido por caractere não-letra", 1, counter.count("atlas!"));
    }

    // Subcondição 1.4 (composta): `(last == 's' || last == 'r')`

    @Test
    public void CT007_Subcondition1_4_True_LastWasS() {
        // Objetivo: Validar (last == 's' || last == 'r') como verdadeiro (último caractere é 's').
        // Entrada: "testes,"
        // Saída Esperada: 1
        assertEquals("CT007 falhou: 's' seguido por caractere não-letra", 1, counter.count("testes,"));
    }

    @Test
    public void CT008_Subcondition1_4_True_LastWasR() {
        // Objetivo: Validar (last == 's' || last == 'r') como verdadeiro (último caractere é 'r').
        // Entrada: "cantar."
        // Saída Esperada: 1
        assertEquals("CT008 falhou: 'r' seguido por caractere não-letra", 1, counter.count("cantar."));
    }

    @Test
    public void CT009_Subcondition1_4_False_LastWasLetter() {
        // Objetivo: Validar (last == 's' || last == 'r') como falso (último caractere não é 's' nem 'r', mas uma letra).
        // Entrada: "palavraX"
        // Saída Esperada: 0
        assertEquals("CT009 falhou: Caractere não-letra não segue 's' ou 'r'", 0, counter.count("palavraX"));
    }

    @Test
    public void CT010_Subcondition1_4_False_LastWasSpace() {
        // Objetivo: Validar (last == 's' || last == 'r') como falso (último caractere não é 's' nem 'r', mas um espaço).
        // Entrada: "palavra "
        // Saída Esperada: 0
        assertEquals("CT010 falhou: Espaço não segue 's' ou 'r'", 0, counter.count("palavra "));
    }

    // --- Casos de Teste para a Condição 2: `if (last == 'r' || last == 's')` ---

    // Subcondição 2.1: `last == 'r'`

    @Test
    public void CT011_Subcondition2_1_True() {
        // Objetivo: Validar last == 'r' como verdadeiro (string termina com 'r').
        // Entrada: "terminar"
        // Saída Esperada: 1
        assertEquals("CT011 falhou: String termina com 'r'", 1, counter.count("terminar"));
    }

    @Test
    public void CT012_Subcondition2_1_False_EndsWithS() {
        // Objetivo: Validar last == 'r' como falso (string não termina com 'r', mas com 's').
        // Entrada: "testes"
        // Saída Esperada: 1
        assertEquals("CT012 falhou: String termina com 's'", 1, counter.count("testes"));
    }

    // Subcondição 2.2: `last == 's'`

    @Test
    public void CT013_Subcondition2_2_True() {
        // Objetivo: Validar last == 's' como verdadeiro (string termina com 's').
        // Entrada: "livros"
        // Saída Esperada: 1
        assertEquals("CT013 falhou: String termina com 's'", 1, counter.count("livros"));
    }

    @Test
    public void CT014_Subcondition2_2_False_EndsWithR() {
        // Objetivo: Validar last == 's' como falso (string não termina com 's', mas com 'r').
        // Entrada: "digitar"
        // Saída Esperada: 1
        assertEquals("CT014 falhou: String termina com 'r'", 1, counter.count("digitar"));
    }

    // --- Casos Adicionais para Cobertura Completa ---

    @Test
    public void CT015_EmptyString() {
        // Objetivo: String vazia.
        // Entrada: ""
        // Saída Esperada: 0
        assertEquals("CT015 falhou: String vazia", 0, counter.count(""));
    }

    @Test
    public void CT016_SingleNonRSLetter() {
        // Objetivo: String com apenas um caractere que não é 'r' nem 's'.
        // Entrada: "a"
        // Saída Esperada: 0
        assertEquals("CT016 falhou: String de uma letra sem 'r' ou 's'", 0, counter.count("a"));
    }

    @Test
    public void CT017_MultipleWordsEndsWithS() {
        // Objetivo: String com múltiplos caracteres terminando em 's'.
        // Entrada: "apenas testes"
        // Saída Esperada: 2
        assertEquals("CT017 falhou: Múltiplas palavras, uma termina em 's'", 2, counter.count("apenas testes"));
    }

    @Test
    public void CT018_MultipleWordsEndsWithR() {
        // Objetivo: String com múltiplos caracteres terminando em 'r'.
        // Entrada: "um motor"
        // Saída Esperada: 1
        assertEquals("CT018 falhou: Múltiplas palavras, uma termina em 'r'", 1, counter.count("um motor"));
    }

    @Test
    public void CT019_MixedCases() {
        // Objetivo: String com 's' ou 'r' seguido por caractere não-letra e também terminando com 's' ou 'r'.
        // Entrada: "carros.melhores"
        // Saída Esperada: 2
        assertEquals("CT019 falhou: Mistura de condições", 2, counter.count("carros.melhores"));
    }

    // Exemplo de um caso onde a palavra termina com 's' e é seguida por espaço
    @Test
    public void testWordEndingWithSAndSpace() {
        assertEquals("Should count 'carros' ending with 's' before space", 1, counter.count("carros "));
    }

    // Exemplo de um caso onde a palavra termina com 'r' e é seguida por espaço
    @Test
    public void testWordEndingWithRAndSpace() {
        assertEquals("Should count 'motor' ending with 'r' before space", 1, counter.count("motor "));
    }

    // Caso onde a palavra termina com 's' e não é seguida por não-letra (fim da string)
    @Test
    public void testWordEndingWithSAtEndOfString() {
        assertEquals("Should count 'livros' ending with 's' at end of string", 1, counter.count("livros"));
    }

    // Caso onde a palavra termina com 'r' e não é seguida por não-letra (fim da string)
    @Test
    public void testWordEndingWithRAtEndOfString() {
        assertEquals("Should count 'terminar' ending with 'r' at end of string", 1, counter.count("terminar"));
    }
}