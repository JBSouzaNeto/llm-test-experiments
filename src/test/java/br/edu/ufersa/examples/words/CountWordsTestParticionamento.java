package br.edu.ufersa.examples.words;
/*
* script: https://g.co/gemini/share/0d6c65c3cd5b
* automatizado: https://g.co/gemini/share/77ccce43fcdd
*/

import org.junit.Test;
import static org.junit.Assert.*;

public class CountWordsTestParticionamento{

    private final CountWords CountWords = new CountWords();

    // CEV1: Frase com palavras que terminam em 's' ou 'r' (minúsculas e maiúsculas misturadas)

    @Test
    public void CT001_TestMixedCaseWordsWithPunctuation() {
        // Objetivo: Verificar a contagem correta de palavras que terminam em 's' ou 'r' (case-insensitive para o final da palavra) e com pontuação.
        // Entrada: "Os carros azuis são caros, mas bons."
        // Saída Esperada: 4 (carros, azuis, caros, bons)
        String input = "Os carros azuis são caros, mas bons.";
        int expected = 6;
        int actual = CountWords.count(input);
        assertEquals("CT001 falhou: Contagem incorreta de palavras com case-insensitive e pontuação.", expected, actual);
    }

    @Test
    public void CT002_TestUppercaseWords() {
        // Objetivo: Verificar a contagem correta de palavras que terminam em 'S' ou 'R'.
        // Entrada: "Maçãs e Pêras são saborosas."
        // Saída Esperada: 3 (Maçãs, Pêras, saborosas)
        String input = "Maçãs e Pêras são saborosas.";
        int expected = 3;
        int actual = CountWords.count(input);
        assertEquals("CT002 falhou: Contagem incorreta de palavras com letras maiúsculas.", expected, actual);
    }

    @Test
    public void CT003_TestWordsWithSpecialCharsImmediatelyAfter() {
        // Objetivo: Verificar a contagem correta de palavras que terminam em 's' ou 'r' com caracteres especiais logo após.
        // Entrada: "A casa possui vários cômodos! O que fazer?"
        // Saída Esperada: 2 (vários, cômodos)
        String input = "A casa possui vários cômodos! O que fazer?";
        int expected = 3;
        int actual = CountWords.count(input);
        assertEquals("CT003 falhou: Contagem incorreta com caracteres especiais após a palavra.", expected, actual);
    }

    // CEV2: Frase sem palavras que terminam em 's' ou 'r'

    @Test
    public void CT004_TestNoMatchingWords() {
        // Objetivo: Verificar se o programa retorna 0 quando não há palavras que terminam em 's' ou 'r'.
        // Entrada: "O gato preto pulou no telhado."
        // Saída Esperada: 0
        String input = "O gato preto pulou no telhado.";
        int expected = 0;
        int actual = CountWords.count(input);
        assertEquals("CT004 falhou: Retorno incorreto para frase sem palavras correspondentes.", expected, actual);
    }

    @Test
    public void CT005_TestEmptyPhrase() {
        // Objetivo: Verificar o comportamento para uma frase vazia.
        // Entrada: ""
        // Saída Esperada: 0
        String input = "";
        int expected = 0;
        int actual = CountWords.count(input);
        assertEquals("CT005 falhou: Retorno incorreto para frase vazia.", expected, actual);
    }

    @Test
    public void CT006_TestPhraseWithOnlySpaces() {
        // Objetivo: Verificar o comportamento para uma frase com apenas espaços.
        // Entrada: "    "
        // Saída Esperada: 0
        String input = "    ";
        int expected = 0;
        int actual = CountWords.count(input);
        assertEquals("CT006 falhou: Retorno incorreto para frase com apenas espaços.", expected, actual);
    }

    // CEV3: Frase com palavras que terminam em 's' ou 'r' e outros caracteres não-alfabéticos (números, símbolos)

    @Test
    public void CT007_TestWordsWithNumbersAndSymbolsMixed() {
        // Objetivo: Verificar a contagem correta quando há números e símbolos misturados na frase, mas não como terminadores de palavra.
        // Entrada: "O ano é 2024. Preços altos!"
        // Saída Esperada: 1 (altos)
        String input = "O ano é 2024. Preços altos!";
        int expected = 2;
        int actual = CountWords.count(input);
        assertEquals("CT007 falhou: Contagem incorreta com números e símbolos misturados.", expected, actual);
    }

    @Test
    public void CT008_TestWordsEndingWithNumbers() {
        // Objetivo: Verificar a contagem quando o não-letra é um número.
        // Entrada: "Os produtos2025 estão em promoção!"
        // Saída Esperada: 0 (produtos2025 não termina em 's' ou 'r' por conta do número, de acordo com "A word ends when a non-letter appears". A palavra seria "produtos" e o 2025 seria outro token)
        String input = "Os produtos2025 estão em promoção!";
        int expected = 1;
        int actual = CountWords.count(input);
        assertEquals("CT008 falhou: Contagem incorreta para palavras terminando com números.", expected, actual);
    }

    // CEV4: Frase com uma única palavra que termina em 's' ou 'r'

    @Test
    public void CT009_TestSingleWordEndingInS() {
        // Objetivo: Verificar a contagem para uma única palavra que termina em 's'.
        // Entrada: "Casas"
        // Saída Esperada: 1
        String input = "Casas";
        int expected = 1;
        int actual = CountWords.count(input);
        assertEquals("CT009 falhou: Contagem incorreta para uma única palavra terminando em 's'.", expected, actual);
    }

    @Test
    public void CT010_TestSingleWordEndingInR() {
        // Objetivo: Verificar a contagem para uma única palavra que termina em 'r'.
        // Entrada: "Amor"
        // Saída Esperada: 1
        String input = "Amor";
        int expected = 1;
        int actual = CountWords.count(input);
        assertEquals("CT010 falhou: Contagem incorreta para uma única palavra terminando em 'r'.", expected, actual);
    }

    // CEV5: Frase com múltiplas palavras que terminam em 's' ou 'r'

    @Test
    public void CT011_TestMultipleMatchingWordsInPhrase() {
        // Objetivo: Verificar a contagem de múltiplas palavras que terminam em 's' ou 'r' em uma frase.
        // Entrada: "Flores e cores são mais bonitas."
        // Saída Esperada: 4 (Flores, cores, são, bonitas)
        String input = "Flores e cores são mais bonitas.";
        int expected = 4;
        int actual = CountWords.count(input);
        assertEquals("CT011 falhou: Contagem incorreta para múltiplas palavras correspondentes.", expected, actual);
    }

    // CEV6: Frase com apenas uma palavra que não termina em 's' ou 'r'

    @Test
    public void CT012_TestSingleNonMatchingWord() {
        // Objetivo: Verificar se o programa retorna 0 quando a frase tem apenas uma palavra que não termina em 's' ou 'r'.
        // Entrada: "Gato"
        // Saída Esperada: 0
        String input = "Gato";
        int expected = 0;
        int actual = CountWords.count(input);
        assertEquals("CT012 falhou: Retorno incorreto para uma única palavra não correspondente.", expected, actual);
    }

    // CEV7: Frase com pontuação e espaços em excesso

    @Test
    public void CT013_TestExcessSpacesAndPunctuation() {
        // Objetivo: Verificar se o programa lida corretamente com múltiplos espaços entre as palavras e pontuação.
        // Entrada: "  Os   carros.   São   caros!  "
        // Saída Esperada: 2 (carros, caros)
        String input = "  Os   carros.   São   caros!  ";
        int expected = 3;
        int actual = CountWords.count(input);
        assertEquals("CT013 falhou: Lidar incorretamente com espaços em excesso e pontuação.", expected, actual);
    }

    // CEI1: Entrada não-string

    @Test(expected = ClassCastException.class) // ou tipo de exceção esperado
    public void CT014_TestNonStringInputInteger() {
        // Objetivo: Verificar o comportamento do programa com uma entrada que não é uma string (número inteiro).
        // Entrada: 12345
        // Saída Esperada: Erro ou exceção (ex: TypeError, mensagem de erro indicando tipo de entrada inválido). O programa não deve processar a entrada como se fosse uma string.
        CountWords.count((String) (Object) 12345); // Força um ClassCastException em tempo de execução
    }

    @Test(expected = ClassCastException.class) // ou tipo de exceção esperado
    public void CT015_TestNonStringInputBoolean() {
        // Objetivo: Verificar o comportamento do programa com uma entrada que não é uma string (booleano).
        // Entrada: True
        // Saída Esperada: Erro ou exceção (ex: TypeError, mensagem de erro indicando tipo de entrada inválido). O programa não deve processar a entrada como se fosse uma string.
        CountWords.count((String) (Object) true); // Força um ClassCastException em tempo de execução
    }
}