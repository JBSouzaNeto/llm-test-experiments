package br.edu.ufersa.examples;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

// A classe CountWords que será testada
// (Presume-se que CountWords está no mesmo pacote ou foi importada)
public class CountWordsTestCoberturaRamificacao {

    private CountWords wordCounter;

    @Before
    public void setUp() {
        // Inicializa uma nova instância de CountWords antes de cada teste
        wordCounter = new CountWords();
    }

    // TC001: String vazia
    @Test
    public void testEmptyString() {
        // Objetivo: Cobrir caso de string vazia.
        // Entrada: ""
        // Saída Esperada: 0
        assertEquals("TC001 Falhou: Deve retornar 0 para string vazia.", 0, wordCounter.count(""));
    }

    // TC002: String com uma única palavra que não termina em 's' ou 'r'
    @Test
    public void testSingleWordNotEndingInSOrR() {
        // Objetivo: Cobrir uma palavra simples que não satisfaz a condição final.
        // Entrada: "apple"
        // Saída Esperada: 0
        assertEquals("TC002 Falhou: Deve retornar 0 para 'apple'.", 0, wordCounter.count("apple"));
    }

    // TC003: String com uma palavra terminando em 's'
    @Test
    public void testSingleWordEndingInS() {
        // Objetivo: Validar contagem de uma palavra terminada em 's' seguida por não-letra.
        // Entrada: "dogs."
        // Saída Esperada: 1
        assertEquals("TC003 Falhou: Deve retornar 1 para 'dogs.'.", 1, wordCounter.count("dogs."));
    }

    // TC004: String com uma palavra terminando em 'r'
    @Test
    public void testSingleWordEndingInR() {
        // Objetivo: Validar contagem de uma palavra terminada em 'r' seguida por não-letra.
        // Entrada: "car!"
        // Saída Esperada: 1
        assertEquals("TC004 Falhou: Deve retornar 1 para 'car!'.", 1, wordCounter.count("car!"));
    }

    // TC005: String com múltiplas palavras, nenhuma terminando em 's' ou 'r'
    @Test
    public void testMultipleWordsNoneEndingInSOrR() {
        // Objetivo: Cobrir cenário com várias palavras, mas nenhuma correspondente ao critério.
        // Entrada: "hello world"
        // Saída Esperada: 0
        assertEquals("TC005 Falhou: Deve retornar 0 para 'hello world'.", 0, wordCounter.count("hello world"));
    }

    // TC006: String com múltiplas palavras, algumas terminando em 's'
    @Test
    public void testMultipleWordsEndingInS() {
        // Objetivo: Validar contagem de múltiplas palavras terminadas em 's'.
        // Entrada: "apples grapes berries"
        // Saída Esperada: 2 (apples, grapes)
        assertEquals("TC006 Falhou: Deve retornar 3 para 'apples grapes berries'.", 3, wordCounter.count("apples grapes berries"));
    }

    // TC007: String com múltiplas palavras, algumas terminando em 'r'
    @Test
    public void testMultipleWordsEndingInR() {
        // Objetivo: Validar contagem de múltiplas palavras terminadas em 'r'.
        // Entrada: "editor color mirror"
        // Saída Esperada: 3
        assertEquals("TC007 Falhou: Deve retornar 3 para 'editor color mirror'.", 3, wordCounter.count("editor color mirror"));
    }

    // TC008: String com palavras terminando em 's' e 'r'
    @Test
    public void testMixedWordsEndingInSAndR() {
        // Objetivo: Validar contagem de palavras terminadas em 's' e 'r' na mesma frase.
        // Entrada: "chairs tables computer. printer?"
        // Saída Esperada: 4 (chairs, printer)
        assertEquals("TC008 Falhou: Deve retornar 2 para 'chairs tables computer. printer?'.", 4, wordCounter.count("chairs tables computer. printer?"));
    }

    // TC009: String onde a última palavra termina em 's' ou 'r' e a string não termina com não-letra
    @Test
    public void testLastWordEndingInSOrRNoNonLetterEnd() {
        // Objetivo: Validar a condição final para a última palavra.
        // Entrada: "programmars"
        // Saída Esperada: 1
        assertEquals("TC009 Falhou: Deve retornar 1 para 'programmars'.", 1, wordCounter.count("programmars"));
    }

    // TC010: String com pontuação e espaços em excesso
    @Test
    public void testStringWithPunctuationAndExtraSpaces() {
        // Objetivo: Cobrir cenários com pontuação e múltiplos espaços.
        // Entrada: "  books, pens! cars.  "
        // Saída Esperada: 2 (books, cars)
        assertEquals("TC010 Falhou: Deve retornar 3 para '  books, pens! cars.  '.", 3, wordCounter.count("  books, pens! cars.  "));
    }

    // TC011: String com apenas não-letras
    @Test
    public void testOnlyNonLetters() {
        // Objetivo: Cobrir strings sem letras.
        // Entrada: ".,!?"
        // Saída Esperada: 0
        assertEquals("TC011 Falhou: Deve retornar 0 para '.,!?'.", 0, wordCounter.count(".,!?"));
    }

    // TC012: String com palavras misturadas maiúsculas e minúsculas
    @Test
    public void testMixedCaseWords() {
        // Objetivo: Validar que a contagem é case-insensitive para 's' e 'r'.
        // Entrada: "DogS CaRs rABBIT"
        // Saída Esperada: 2 (DogS, CaRs)
        assertEquals("TC012 Falhou: Deve retornar 2 para 'DogS CaRs rABBIT'.", 2, wordCounter.count("DogS CaRs rABBIT"));
    }

    // TC013: String com números e outros caracteres especiais
    @Test
    public void testWordsWithNumbersAndSpecialChars() {
        // Objetivo: Validar tratamento de números e caracteres especiais dentro/entre palavras.
        // Entrada: "word1s word2r test3! final4s"
        // Saída Esperada: 3 (word1s, final4s)
        assertEquals("TC013 Falhou: Deve retornar 3 para 'word1s word2r test3! final4s'.", 3, wordCounter.count("word1s word2r test3! final4s"));
    }

    // TC014: String com palavra terminando em 's' ou 'r' no início
    @Test
    public void testWordAtBeginning() {
        // Objetivo: Assegurar que palavras no início da string são contadas corretamente.
        // Entrada: "cars and bikes"
        // Saída Esperada: 2 (cars)
        assertEquals("TC014 Falhou: Deve retornar 2 para 'cars and bikes'.", 2, wordCounter.count("cars and bikes"));
    }
}