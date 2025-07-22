package br.edu.ufersa.examples.words;
/*
 * script: https://g.co/gemini/share/5ac92bad7f82
 * automatizado: https://g.co/gemini/share/77ccce43fcdd
 */
import org.junit.Test;
import static org.junit.Assert.*;

public class CountWordsTestCoberturaLinha {

    private final CountWords counter = new CountWords();

    // TC001: Testar o fluxo básico: uma string com uma palavra terminada em 's' seguida por um caractere não letra (para cobrir a linha words++ dentro do if do for e a atribuição de last).
    @Test
    public void TC001_basicFlow_sTermination() {
        // ID do Teste: TC001
        // Objetivo: Testar o fluxo básico: uma string com uma palavra terminada em 's' seguida por um caractere não letra (para cobrir a linha words++ dentro do if do for e a atribuição de last).
        // Entrada: "casas"
        // Saída Esperada: 1
        // Ambiente: JVM
        assertEquals("TC001 Falhou: A contagem de palavras para 'casas' deveria ser 1.", 1, counter.count("casas"));
    }

    // TC002: Testar o fluxo básico: uma string com uma palavra terminada em 'r' seguida por um caractere não letra (para cobrir a linha words++ dentro do if do for e a atribuição de last).
    @Test
    public void TC002_basicFlow_rTermination() {
        // ID do Teste: TC002
        // Objetivo: Testar o fluxo básico: uma string com uma palavra terminada em 'r' seguida por um caractere não letra (para cobrir a linha words++ dentro do if do for e a atribuição de last).
        // Entrada: "amor"
        // Saída Esperada: 1
        // Ambiente: JVM
        assertEquals("TC002 Falhou: A contagem de palavras para 'amor' deveria ser 1.", 1, counter.count("amor"));
    }

    // TC003: Testar o final da string com 's' (para cobrir o 'if (last == 'r')').
    @Test
    public void TC003_endOfString_sTermination() {
        // ID do Teste: TC003
        // Objetivo: Testar o final da string com 's' (para cobrir o 'if (last == 's')').
        // Entrada: "onibus"
        // Saída Esperada: 1
        // Ambiente: JVM
        assertEquals("TC003 Falhou: A contagem de palavras para 'onibus' deveria ser 1.", 1, counter.count("onibus"));
    }

    // TC004: Testar o final da string com 'r' (para cobrir o 'if (last == 'r')').
    @Test
    public void TC004_endOfString_rTermination() {
        // ID do Teste: TC004
        // Objetivo: Testar o final da string com 'r' (para cobrir o 'if (last == 'r')').
        // Entrada: "motor"
        // Saída Esperada: 1
        // Ambiente: JVM
        assertEquals("TC004 Falhou: A contagem de palavras para 'motor' deveria ser 1.", 1, counter.count("motor"));
    }

    // TC005: Testar uma string vazia (para cobrir o for não sendo executado e o if final com last inicializado como ' ').
    @Test
    public void TC005_emptyString() {
        // ID do Teste: TC005
        // Objetivo: Testar uma string vazia (para cobrir o for não sendo executado e o if final com last inicializado como ' ').
        // Entrada: ""
        // Saída Esperada: 0
        // Ambiente: JVM
        assertEquals("TC005 Falhou: A contagem de palavras para uma string vazia deveria ser 0.", 0, counter.count(""));
    }

    // TC006: Testar uma string com apenas caracteres não-letras (para cobrir o for executando, mas o if dentro dele nunca sendo verdadeiro, e o if final com last sendo um caractere não-letra).
    @Test
    public void TC006_nonLetterCharactersOnly() {
        // ID do Teste: TC006
        // Objetivo: Testar uma string com apenas caracteres não-letras (para cobrir o for executando, mas o if dentro dele nunca sendo verdadeiro, e o if final com last sendo um caractere não-letra).
        // Entrada: "12345"
        // Saída Esperada: 0
        // Ambiente: JVM
        assertEquals("TC006 Falhou: A contagem de palavras para '12345' deveria ser 0.", 0, counter.count("12345"));
    }

    // TC007: Testar uma string com palavras que não terminam em 's' ou 'r' (para cobrir o if dentro do for sendo falso e o if final sendo falso).
    @Test
    public void TC007_wordsNotEndingIn_s_or_r() {
        // ID do Teste: TC007
        // Objetivo: Testar uma string com palavras que não terminam em 's' ou 'r' (para cobrir o if dentro do for sendo falso e o if final sendo falso).
        // Entrada: "banana pera"
        // Saída Esperada: 0
        // Ambiente: JVM
        assertEquals("TC007 Falhou: A contagem de palavras para 'banana pera' deveria ser 0.", 0, counter.count("banana pera"));
    }

    // TC008: Testar uma string com várias palavras, incluindo algumas que devem ser contadas e outras que não.
    @Test
    public void TC008_multipleWords_mixed() {
        // ID do Teste: TC008
        // Objetivo: Testar uma string com várias palavras, incluindo algumas que devem ser contadas e outras que não.
        // Entrada: "carros fortes."
        // Saída Esperada: 2
        // Ambiente: JVM
        assertEquals("TC008 Falhou: A contagem de palavras para 'carros fortes.' deveria ser 2.", 2, counter.count("carros fortes."));
    }

    // TC009: Testar uma string com uma palavra que termina em 's' ou 'r' e é seguida por outra letra (para garantir que a condição !Character.isLetter(str.charAt(i)) seja avaliada corretamente).
    @Test
    public void TC009_s_or_r_followedByLetter() {
        // ID do Teste: TC009
        // Objetivo: Testar uma string com uma palavra que termina em 's' ou 'r' e é seguida por outra letra (para garantir que a condição !Character.isLetter(str.charAt(i)) seja avaliada corretamente).
        // Entrada: "casasmanita"
        // Saída Esperada: 0
        // Ambiente: JVM
        assertEquals("TC009 Falhou: A contagem de palavras para 'casasmanita' deveria ser 0.", 0, counter.count("casasmanita"));
    }

    // TC010: Testar uma string onde a última palavra não termina em 's' ou 'r', mas um caractere anterior sim (para garantir que o if final não interfira na contagem anterior).
    @Test
    public void TC010_lastWordNotEndingIn_s_or_r_previousDid() {
        // ID do Teste: TC010
        // Objetivo: Testar uma string onde a última palavra não termina em 's' ou 'r', mas um caractere anterior sim (para garantir que o if final não interfira na contagem anterior).
        // Entrada: "carros azul"
        // Saída Esperada: 1
        // Ambiente: JVM
        assertEquals("TC010 Falhou: A contagem de palavras para 'carros azul' deveria ser 1.", 1, counter.count("carros azul"));
    }
}