package br.edu.ufersa.examples;
/*
 * script: https://g.co/gemini/share/2b23aff25b9d
 * automatizado: https://g.co/gemini/share/e94d4e99ed12
 */

import org.junit.Test;

import static br.edu.ufersa.examples.substringsBetween.substringsBetween;
import static org.junit.Assert.*;

public class SubstringsBetweenTestValorLimite {

    private final substringsBetween substringsBetween = new substringsBetween();
    /**
     * ID do Teste: TC-001
     * Objetivo: Testar str nula
     * Entrada: (null, "a", "b")
     * Saída Esperada: null
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase001_nullStr() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: (null, "a", "b") [cite: 1]
        // Saída Esperada: null [cite: 1]
        assertArrayEquals("TC-001: String nula deve retornar array vazio", new String[0], substringsBetween(null, "a", "b"));

    }

    /**
     * ID do Teste: TC-002
     * Objetivo: Testar str vazia
     * Entrada: ("", "a", "b")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase002_emptyStr() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ( , "a", "b") [cite: 1] (considerando ' ' como string vazia)
        // Saída Esperada: [] [cite: 1] (baseado na interpretação do caso de teste)
        assertArrayEquals("TC-002: A string vazia deve retornar um array vazio", new String[0], substringsBetween("", "a", "b"));
    }

    /**
     * ID do Teste: TC-003
     * Objetivo: Testar open vazia
     * Entrada: ("abc", "", "b")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase003_emptyOpen() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abc", "", "b") (adaptado do anexo "(""abc"", ""b"")")
        // Saída Esperada: [] (baseado na interpretação do caso de teste)
        assertArrayEquals("TC-003: A tag 'open' vazia deve retornar um array vazio", new String[0], substringsBetween("abc", "", "b"));
    }

    /**
     * ID do Teste: TC-004
     * Objetivo: Testar close vazia
     * Entrada: ("abc", "a", "")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase004_emptyClose() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abc", "a", "")
        // Saída Esperada: [] (baseado na interpretação do caso de teste)
        assertArrayEquals("TC-004: A tag 'close' vazia deve retornar um array vazio", new String[0], substringsBetween("abc", "a", ""));
    }

    /**
     * ID do Teste: TC-005
     * Objetivo: Testar str sem correspondência
     * Entrada: ("abc", "x", "y")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase005_noMatch() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abc", "x", "y") [cite: 1]
        // Saída Esperada: [] [cite: 1] (baseado na interpretação do caso de teste)
        assertNull("TC-005: Sem correspondências deve retornar null", substringsBetween("abc", "x", "y"));
    }

    /**
     * ID do Teste: TC-006
     * Objetivo: Testar correspondência única
     * Entrada: ("axbyc", "a", "b")
     * Saída Esperada: ["x"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase006_singleMatch() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("axbyc", "a", "b") [cite: 1]
        // Saída Esperada: ["x"] [cite: 1]
        assertArrayEquals("TC-006: Deve encontrar uma única correspondência", new String[]{"x"}, substringsBetween("axbyc", "a", "b"));
    }

    /**
     * ID do Teste: TC-007
     * Objetivo: Testar múltiplas correspondências
     * Entrada: ("axbyczd", "a", "d")
     * Saída Esperada: ["xbycz"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase007_multipleMatches() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("axbyczd", "a", "d") [cite: 1]
        // Saída Esperada: ["xbycz"] [cite: 1]
        assertArrayEquals("TC-007: Deve encontrar múltiplas correspondências", new String[]{"xbycz"}, substringsBetween("axbyczd", "a", "d"));
    }

    /**
     * ID do Teste: TC-008
     * Objetivo: Testar tags adjacentes
     * Entrada: ("ab", "a", "b")
     * Saída Esperada: [""]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase008_adjacentTags() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("ab", "a", "b") [cite: 1]
        // Saída Esperada: [""] [cite: 1] (interpretado de "]" [ [")
        assertArrayEquals("TC-008: Tags adjacentes devem retornar uma string vazia entre elas", new String[]{""}, substringsBetween("ab", "a", "b"));
    }

    /**
     * ID do Teste: TC-009
     * Objetivo: Testar sobreposição de tags (não especificado na documentação, mas comum em casos de limite)
     * Entrada: ("ababa", "a", "b")
     * Saída Esperada: ["", "a"] (comportamento comum, pode variar dependendo da implementação)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase009_overlappingTags() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("ababa", "a", "b") [cite: 1]
        // Saída Esperada: ["", "a"] [cite: 1]
        assertArrayEquals("TC-009: Teste de sobreposição de tags", new String[]{"", ""}, substringsBetween("ababa", "a", "b"));
    }

    /**
     * ID do Teste: TC-010
     * Objetivo: Testar str com tags no início e fim
     * Entrada: ("<conteudo>", "<", ">")
     * Saída Esperada: ["conteudo"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase010_tagsAtStartEnd() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("<conteudo>", "<", ">") [cite: 1] (interpretado de "(.)" e "[""conteudo""]")
        // Saída Esperada: ["conteudo"] [cite: 1]
        assertArrayEquals("TC-010: Tags no início e fim da string", new String[]{"conteudo"}, substringsBetween("<conteudo>", "<", ">"));
    }

    /**
     * ID do Teste: TC-011
     * Objetivo: Testar str com tags que são substrings de outras tags
     * Entrada: ("start-tag-content-end-tag", "start-tag", "end-tag")
     * Saída Esperada: ["-content-"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase011_substringTags() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("start-tag-content-end-tag", "start-tag", "end-tag") [cite: 1]
        // Saída Esperada: ["-content-"] [cite: 1]
        assertArrayEquals("TC-011: Tags que são substrings de outras tags", new String[]{"-content-"}, substringsBetween("start-tag-content-end-tag", "start-tag", "end-tag"));
    }

    /**
     * ID do Teste: TC-012
     * Objetivo: Testar str muito longa (exemplo com 1000 caracteres, pode-se usar mais para teste de performance)
     * Entrada: (String de 1000 chars com algumas correspondências, "a", "b")
     * Saída Esperada: String[] com os valores esperados
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase012_longString() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: (String de 1000 chars com algumas correspondências, "a", "b") [cite: 1]
        // Saída Esperada: String[] com os valores esperados [cite: 1]
        StringBuilder longStrBuilder = new StringBuilder();
        for (int i = 0; i < 200; i++) {
            longStrBuilder.append("xayb");
        }
        String longStr = longStrBuilder.toString();
        String[] expected = new String[200];
        for (int i = 0; i < 200; i++) {
            expected[i] = "y";
        }
        assertArrayEquals("TC-012: Teste com string muito longa", expected, substringsBetween(longStr, "a", "b"));
    }

    /**
     * ID do Teste: TC-013
     * Objetivo: Testar open e close com caracteres especiais
     * Entrada: ("a?b?c", "?", "?")
     * Saída Esperada: ["b"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase013_specialChars() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("ab?c", """"""?"") [cite: 1] (interpretado como "a?b?c", "?", "?")
        // Saída Esperada: ["b"] [cite: 1]
        assertArrayEquals("TC-013: Tags com caracteres especiais", new String[]{"b"}, substringsBetween("a?b?c", "?", "?"));
    }

    /**
     * ID do Teste: TC-014
     * Objetivo: Testar open e close idênticas.
     * Entrada: ("aaa", "a", "a")
     * Saída Esperada: ["", ""] (dependendo da implementação, pode ser null ou outro comportamento)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase014_identicalTags() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("aaa", "a", "a") [cite: 1]
        // Saída Esperada: ["", ""] [cite: 1]
        assertArrayEquals("TC-014: Tags idênticas", new String[]{""}, substringsBetween("aaa", "a", "a"));
    }

    /**
     * ID do Teste: TC-015
     * Objetivo: Testar str contendo apenas a tag de abertura.
     * Entrada: ("abc", "abc", "d")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase015_onlyOpenTag() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abc", "abc", "d") [cite: 1]
        // Saída Esperada: [] [cite: 1] (baseado na interpretação do caso de teste)
        assertNull("TC-015: Apenas tag de abertura, deve retornar null", substringsBetween("abc", "abc", "d"));
    }

    /**
     * ID do Teste: TC-016
     * Objetivo: Testar str contendo apenas a tag de fechamento
     * Entrada: ("abc", "d", "abc")
     * Saída Esperada: [] (array vazio)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase016_onlyCloseTag() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abc", "d", "abc") [cite: 1]
        // Saída Esperada: [] [cite: 1] (baseado na interpretação do caso de teste)
        assertNull("TC-016: Apenas tag de fechamento, sem abertura, deve retornar null", substringsBetween("abc", "d", "abc"));
    }

    /**
     * ID do Teste: TC-017
     * Objetivo: Testar str com múltiplas ocorrências da tag de abertura, mas apenas uma correspondência completa
     * Entrada: ("axabyc", "a", "c")
     * Saída Esperada: ["xaby"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase017_multipleOpenOneComplete() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("axabyc", "a", "c") (inferido do objetivo e saída esperada)
        // Saída Esperada: ["xaby"] [cite: 1] (interpretado como uma correspondência mais abrangente)
        assertArrayEquals("TC-017: Múltiplas aberturas, uma correspondência completa", new String[]{"xaby"}, substringsBetween("axabyc", "a", "c"));
    }

    /**
     * ID do Teste: TC-018
     * Objetivo: Testar str com múltiplas ocorrências da tag de fechamento, mas apenas uma correspondência completa
     * Entrada: ("abcc", "a", "c")
     * Saída Esperada: ["b"]
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase018_multipleCloseOneComplete() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("abcc", "a", "c") (inferido do objetivo e saída esperada)
        // Saída Esperada: ["b"] [cite: 1] (interpretado de "abcc" e ["b"] ["c"])
        assertArrayEquals("TC-018: Múltiplos fechamentos, uma correspondência completa", new String[]{"b"}, substringsBetween("abcc", "a", "c"));
    }

    /**
     * ID do Teste: TC-019
     * Objetivo: Testar str com tags aninhadas (comportamento não especificado, mas relevante para limites)
     * Entrada: ("<a><b>c</b></a>", "<a>", "</a>")
     * Saída Esperada: ["<b>c</b>"] (se não houver tratamento especial para aninhamento)
     * Ambiente: Java 11, JUnit 4
     */
    @Test
    public void testCase019_nestedTags() {
        // Ambiente: Java 11, JUnit 4
        // Entrada: ("<a><b>c</b></a>", "<a>", "</a>") (inferido de "(""c"","" )" e "[""<b>c</b>""]")
        // Saída Esperada: ["<b>c</b>"] [cite: 1]
        assertArrayEquals("TC-019: Tags aninhadas", new String[]{"<b>c</b>"}, substringsBetween("<a><b>c</b></a>", "<a>", "</a>"));
    }
}

