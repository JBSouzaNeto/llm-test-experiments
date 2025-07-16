package br.edu.ufersa.examples;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestParticionamento{

    private final CountWords CountWords  = new CountWords();

    @Test
    public void testCW001_EndsWithSLowerCase() {
        String sentence = "A casa e os pais.";
        int expected = 2;
        int actual = CountWords.count(sentence);
        assertEquals("CW_001 falhou: Contagem incorreta para palavras terminadas em 's' minúsculo.", expected, actual);
    }

    @Test
    public void testCW002_EndsWithRLowerCase() {
        String sentence = "O amor e a dor.";
        int expected = 2;
        int actual = CountWords.count(sentence);
        assertEquals("CW_002 falhou: Contagem incorreta para palavras terminadas em 'r' minúsculo.", expected, actual);
    }

    // CW_003: Contar palavras que terminam em "s" e "r".
    @Test
    public void testCW003_EndsWithSAndR() {
        String sentence = "Os carros e as flores.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_003 falhou: Contagem incorreta para palavras terminadas em 's' e 'r'.", expected, actual);
    }

    // CW_004: Sentença sem palavras terminadas em "s" ou "r".
    @Test
    public void testCW004_NoWordsEndingInSorR() {
        String sentence = "O gato comeu o rato.";
        int expected = 0;
        int actual = CountWords.count(sentence);
        assertEquals("CW_004 falhou: Contagem incorreta para sentença sem palavras terminadas em 's' ou 'r'.", expected, actual);
    }

    // CW_005: Sentença vazia.
    @Test
    public void testCW005_EmptySentence() {
        String sentence = "";
        int expected = 0;
        int actual = CountWords.count(sentence);
        assertEquals("CW_005 falhou: Contagem incorreta para sentença vazia.", expected, actual);
    }

    // CW_006: Sentença com apenas espaços.
    @Test
    public void testCW006_SentenceWithOnlySpaces() {
        String sentence = "   ";
        int expected = 0;
        int actual = CountWords.count(sentence);
        assertEquals("CW_006 falhou: Contagem incorreta para sentença com apenas espaços.", expected, actual);
    }

    // CW_007: Sentença com múltiplos espaços entre as palavras.
    @Test
    public void testCW007_MultipleSpacesBetweenWords() {
        String sentence = "Os    carros   e as flores.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_007 falhou: Contagem incorreta para múltiplos espaços entre as palavras.", expected, actual);
    }

    // CW_008: Contar palavras com pontuação.
    @Test
    public void testCW008_WordsWithPunctuation() {
        String sentence = "A casa, os pais. O amor!";
        int expected = 3;
        int actual = CountWords.count(sentence);
        assertEquals("CW_008 falhou: Contagem incorreta para palavras com pontuação.", expected, actual);
    }

    // CW_009: Contar palavras com caracteres especiais.
    @Test
    public void testCW009_WordsWithSpecialCharacters() {
        String sentence = "Os $carros% e as @flores.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_009 falhou: Contagem incorreta para palavras com caracteres especiais.", expected, actual);
    }

    // CW_010: Palavras terminando em "S" (maiúsculo).
    //esta dando erro, pois o caso era para ler S(maiusculo), mas está lendo s(minusculo)
    @Test
    public void testCW010_EndsWithSUpperCase() {
        String sentence = "OS CARROS E AS FLORES.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_010 falhou: Contagem incorreta para palavras terminadas em 'S' maiúsculo.", expected, actual);
    }

    // CW_011: Palavras terminando em "R" (maiúsculo).
    //esta dando erro, pois o caso era para ler R(maiusculo), mas está lendo r(minusculo)
    @Test
    public void testCW011_EndsWithRUpperCase() {
        String sentence = "O AMOr E A DOR.";
        int expected = 2;
        int actual = CountWords.count(sentence);
        assertEquals("CW_011 falhou: Contagem incorreta para palavras terminadas em 'R' maiúsculo.", expected, actual);
    }

    // CW_012: Combinação de letras maiúsculas e minúsculas.
    @Test
    public void testCW012_MixedCaseLetters() {
        String sentence = "Os CarroS e as FloreS";
        int expected = 2;
        int actual = CountWords.count(sentence);
        assertEquals("CW_012 falhou: Contagem incorreta para combinação de letras maiúsculas e minúsculas.", expected, actual);
    }

    // CW_013: Sentença com números.
    @Test
    public void testCW013_SentenceWithNumbers() {
        String sentence = "Os 123 carros e as 456 flores.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_013 falhou: Contagem incorreta para sentença com números.", expected, actual);
    }

    // CW_014: Múltiplas ocorrências da mesma palavra terminada em "s".
    @Test
    public void testCW014_MultipleOccurrencesOfSameSWord() {
        String sentence = "Os carros, muitos carros, nossos carros.";
        int expected = 6;
        int actual = CountWords.count(sentence);
        assertEquals("CW_014 falhou: Contagem incorreta para múltiplas ocorrências da mesma palavra terminada em 's'.", expected, actual);
    }

    // CW_015: Múltiplas ocorrências da mesma palavra terminada em "r".
    @Test
    public void testCW015_MultipleOccurrencesOfSameRWord() {
        String sentence = "O amor, o grande amor, um amor maior.";
        int expected = 4;
        int actual = CountWords.count(sentence);
        assertEquals("CW_015 falhou: Contagem incorreta para múltiplas ocorrências da mesma palavra terminada em 'r'.", expected, actual);
    }

    // CW_016: Palavra que termina com "s" mas não é o último caractere da palavra (ex: "casas."). A palavra "casas" termina em 's' e o '.' marca o fim da palavra.
    @Test
    public void testCW016_WordEndsWithSFollowedByPunctuation() {
        String sentence = "Nós temos casas.";
        int expected = 1;
        int actual = CountWords.count(sentence);
        assertEquals("CW_016 falhou: Contagem incorreta para palavra terminada em 's' seguida por pontuação.", expected, actual);
    }

    // CW_017: Palavra que termina com "r" mas não é o último caractere da palavra (ex: "cantar!"). A palavra "cantar" termina em 'r' e o '!' marca o fim da palavra.
    @Test
    public void testCW017_WordEndsWithRFollowedByPunctuation() {
        String sentence = "O cantor sempre canta.";
        int expected = 1;
        int actual = CountWords.count(sentence);
        assertEquals("CW_017 falhou: Contagem incorreta para palavra terminada em 'r' seguida por pontuação.", expected, actual);
    }

    // CW_018: Palavra com apenas um caractere "s". O problema define "palavra" como sequências de letras.
    // "S." não é uma palavra no sentido de ter uma letra antes do 's' ou 'r'.
    @Test
    public void testCW018_SingleCharacterSWord() {
        String sentence = "S."; // "S" não é considerada uma palavra que termina em "s" ou "r" conforme a lógica de "sequência de letras"
        int expected = 0;
        int actual = CountWords.count(sentence);
        assertEquals("CW_018 falhou: Contagem incorreta para palavra de um único caractere 's'.", expected, actual);
    }

    // CW_019: Palavra com apenas um caractere "r".
    @Test
    public void testCW019_SingleCharacterRWord() {
        String sentence = "R."; // "R" não é considerada uma palavra que termina em "s" ou "r" conforme a lógica de "sequência de letras"
        int expected = 0;
        int actual = CountWords.count(sentence);
        assertEquals("CW_019 falhou: Contagem incorreta para palavra de um único caractere 'r'.", expected, actual);
    }

    // CW_020: Sentença com uma única palavra que termina em 's'.
    @Test
    public void testCW020_SingleWordEndsWithS() {
        String sentence = "Camas.";
        int expected = 1;
        int actual = CountWords.count(sentence);
        assertEquals("CW_020 falhou: Contagem incorreta para sentença com uma única palavra terminada em 's'.", expected, actual);
    }

    // CW_021: Sentença com uma única palavra que termina em 'r'.
    @Test
    public void testCW021_SingleWordEndsWithR() {
        String sentence = "Cantar.";
        int expected = 1;
        int actual = CountWords.count(sentence);
        assertEquals("CW_021 falhou: Contagem incorreta para sentença com uma única palavra terminada em 'r'.", expected, actual);
    }
}
