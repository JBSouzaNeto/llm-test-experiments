package br.edu.ufersa.examples.words;
/*
 * script: https://g.co/gemini/share/9d42481e9f1c
 * automatizado: https://g.co/gemini/share/e3f2bbb0a7ec
 */
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestCoberturaCondição {

    // Ambiente de Teste:
    // Sistema Operacional: Qualquer (Independente)
    // Java Development Kit (JDK): 8 ou superior
    // Framework de Teste: JUnit 4

    private final CountWords counter = new CountWords();

    // --- Condição 1 (Dentro do loop for) ---

    // Sub-condição 1.1: !Character.isLetter(str.charAt(i))

    @Test
    public void TC_001_C1_1_True() {
        // Objetivo: Verificar quando o caractere atual não é uma letra.
        // Entrada: "abc s!"
        // Saída Esperada: 1
        // Justificativa: No caractere '!', !Character.isLetter('!') é true. O caractere anterior 'last' é 's',
        // então (last == 's' || last == 'r') é true. A condição completa é true, incrementando words.
        assertEquals(1, counter.count("abc s!"));
    }

    @Test
    public void TC_002_C1_1_False() {
        // Objetivo: Verificar quando o caractere atual é uma letra.
        // Entrada: "abc"
        // Saída Esperada: 0
        // Justificativa: Para qualquer caractere, !Character.isLetter() será false. A condição completa será false.
        assertEquals(0, counter.count("abc"));
    }

    // Sub-condição 1.2.1: last == 's'

    @Test
    public void TC_003_C1_2_1_True() {
        // Objetivo: Verificar quando o caractere anterior (last) é 's'.
        // Entrada: "testes abc"
        // Saída Esperada: 1
        // Justificativa: Quando i está na posição do espaço após "testes", str.charAt(i) é ' ', então
        // !Character.isLetter(' ') é true. O last é 's', então last == 's' é true, e (last == 's' || last == 'r') é true.
        // A condição completa é true, incrementando words. O last final é 'c', então a condição 2 é false.
        assertEquals(1, counter.count("testes abc"));
    }

    @Test
    public void TC_004_C1_2_1_False() {
        // Objetivo: Verificar quando o caractere anterior (last) não é 's'.
        // Entrada: "teste a"
        // Saída Esperada: 0
        // Justificativa: Quando i está na posição do espaço após "teste", str.charAt(i) é ' ', então
        // !Character.isLetter(' ') é true. O last é 'e', então last == 's' é false. A condição
        // (last == 's' || last == 'r') é false. A condição completa é false. O last final é 'a', então a condição 2 é false.
        assertEquals(0, counter.count("teste a"));
    }

    // Sub-condição 1.2.2: last == 'r'

    @Test
    public void TC_005_C1_2_2_True() {
        // Objetivo: Verificar quando o caractere anterior (last) é 'r'.
        // Entrada: "valor test"
        // Saída Esperada: 1
        // Justificativa: Quando i está na posição do espaço após "valor", str.charAt(i) é ' ', então
        // !Character.isLetter(' ') é true. O last é 'r', então last == 'r' é true, e (last == 's' || last == 'r') é true.
        // A condição completa é true, incrementando words. O last final é 't', então a condição 2 é false.
        assertEquals(1, counter.count("valor test"));
    }

    @Test
    public void TC_006_C1_2_2_False() {
        // Objetivo: Verificar quando o caractere anterior (last) não é 'r'.
        // Entrada: "abacaxi teste"
        // Saída Esperada: 0
        // Justificativa: Quando i está na posição do espaço após "abacaxi", str.charAt(i) é ' ', então
        // !Character.isLetter(' ') é true. O last é 'i', então last == 'r' é false. A condição
        // (last == 's' || last == 'r') é false. A condição completa é false. O last final é 'e', então a condição 2 é false.
        assertEquals(0, counter.count("abacaxi teste"));
    }

    // --- Condição 2 (Após o loop for) ---

    // Sub-condição 2.1: last == 'r'

    @Test
    public void TC_007_C2_1_True() {
        // Objetivo: Verificar quando o último caractere da string é 'r'.
        // Entrada: "abcxyzr"
        // Saída Esperada: 1
        // Justificativa: O último caractere da string é 'r'. A variável last no final do loop será 'r',
        // tornando last == 'r' true. A condição 2 é true, incrementando words.
        assertEquals(1, counter.count("abcxyzr"));
    }

    @Test
    public void TC_008_C2_1_False() {
        // Objetivo: Verificar quando o último caractere da string não é 'r'.
        // Entrada: "abcxyz"
        // Saída Esperada: 0
        // Justificativa: O último caractere da string é 'z'. A variável last no final do loop será 'z',
        // tornando last == 'r' false. A condição 2 é false.
        assertEquals(0, counter.count("abcxyz"));
    }

    // Sub-condição 2.2: last == 's'

    @Test
    public void TC_009_C2_2_True() {
        // Objetivo: Verificar quando o último caractere da string é 's'.
        // Entrada: "testes"
        // Saída Esperada: 1
        // Justificativa: O último caractere da string é 's'. A variável last no final do loop será 's',
        // tornando last == 's' true. A condição 2 é true, incrementando words.
        assertEquals(1, counter.count("testes"));
    }

    @Test
    public void TC_010_C2_2_False() {
        // Objetivo: Verificar quando o último caractere da string não é 's'.
        // Entrada: "teste"
        // Saída Esperada: 0
        // Justificativa: O último caractere da string é 'e'. A variável last no final do loop será 'e',
        // tornando last == 's' false. A condição 2 é false.
        assertEquals(0, counter.count("teste"));
    }
}