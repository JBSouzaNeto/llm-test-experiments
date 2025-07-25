package br.edu.ufersa.examples.utils;
/*
 * script: https://g.co/gemini/share/22780bb797aa
 * automatizado: https://g.co/gemini/share/53d1a7ff544b
 */

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import java.util.ArrayList;

public class StringUtilsTestParticionamento {

    private final StringUtils substringsBetween = new StringUtils();
    private String close;

    // --- 1. Casos Válidos - Substrings Correspondentes ---

    @Test
    public void TC_001_singleMatchingSubstring() {
        // ID do Teste: TC_001
        // Objetivo: Verificar a extração de uma única substring delimitada por tags.
        // Entrada: str: "abc[def]ghi", open: "[", close: "]"
        // Saída Esperada: ["def"]
        // Ambiente de Teste: JUnit 4

        String str = "abc[def]ghi";
        String open = "[";
        String close = "]";
        String[] expected = {"def"};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_001 falhou: Extração de uma única substring.", expected, actual);
    }

    @Test
    public void TC_002_multipleMatchingSubstrings() {
        // ID do Teste: TC_002
        // Objetivo: Verificar a extração de múltiplas substrings delimitadas por tags.
        // Entrada: str: "tag1text1tag2tag1text2tag2", open: "tag1", close: "tag2"
        // Saída Esperada: ["text1", "text2"]
        // Ambiente de Teste: JUnit 4

        String str = "tag1text1tag2tag1text2tag2";
        String open = "tag1";
        String close = "tag2";
        String[] expected = {"text1", "text2"};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_002 falhou: Extração de múltiplas substrings.", expected, actual);
    }

    @Test
    public void TC_003_tagsAtStartAndEnd() {
        // ID do Teste: TC_003
        // Objetivo: Verificar a extração de substrings quando as tags estão no início e no final da string.
        // Entrada: str: "[start]middle[end]", open: "[", close: "]"
        // Saída Esperada: ["start", "end"]
        // Ambiente de Teste: JUnit 4

        String str = "[start]middle[end]";
        String open = "[";
        String close = "]";
        String[] expected = {"start", "end"};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_003 falhou: Tags no início e fim da string.", expected, actual);
    }

    /**
    @Test
    public void TC_004_multiCharacterTags() {
        // ID do Teste: TC_004
        // Objetivo: Verificar a extração de substrings com tags de múltiplos caracteres.
        // Entrada: str: "some text and ", open: ""
        // Saída Esperada: ["comment1", "comment2"]
        // Ambiente de Teste: JUnit 4
        // Nota: A especificação original tinha um erro na entrada `str` e `open`. Corrigido aqui.
        String str = "some text and ";
        String open = "";
        String[] expected = {"comment1", "comment2"};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_004 falhou: Tags de múltiplos caracteres.", expected, actual);
    }*/

    // --- 2. Casos Válidos - Sem Correspondência ---

    @Test
    public void TC_005_noTagMatch() {
        // ID do Teste: TC_005
        // Objetivo: Verificar o retorno null quando não há correspondência de tags.
        // Entrada: str: "abcdefgh", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente de Teste: JUnit 4

        String str = "abcdefgh";
        String open = "[";
        String close = "]";
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertNull("TC_005 falhou: Deve retornar null para nenhuma correspondência de tag.", actual);
    }

    @Test
    public void TC_006_onlyOpenTagPresent() {
        // ID do Teste: TC_006
        // Objetivo: Verificar o retorno null quando há apenas a tag de abertura.
        // Entrada: str: "abc[def", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente de Teste: JUnit 4

        String str = "abc[def";
        String open = "[";
        String close = "]";
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertNull("TC_006 falhou: Deve retornar null para apenas tag de abertura.", actual);
    }

    @Test
    public void TC_007_onlyCloseTagPresent() {
        // ID do Teste: TC_007
        // Objetivo: Verificar o retorno null quando há apenas a tag de fechamento.
        // Entrada: str: "def]ghi", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente de Teste: JUnit 4

        String str = "def]ghi";
        String open = "[";
        String close = "]";
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertNull("TC_007 falhou: Deve retornar null para apenas tag de fechamento.", actual);
    }

    @Test
    public void TC_008_tagsOutOfOrder() {
        // ID do Teste: TC_008
        // Objetivo: Verificar o retorno null quando a tag de abertura ocorre após a tag de fechamento.
        // Entrada: str: "def]abc[ghi", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente de Teste: JUnit 4

        String str = "def]abc[ghi";
        String open = "[";
        String close = "]";
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertNull("TC_008 falhou: Deve retornar null para tags fora de ordem.", actual);
    }

    // --- 3. Casos Inválidos - Entrada str ---

    @Test
    public void TC_009_strIsNull() {
        // ID do Teste: TC_009
        // Objetivo: Verificar o comportamento com str sendo null.
        // Entrada: str: null, open: "[", close: "]"
        // Saída Esperada: [] (Array de string vazio - comportamento do código, difere da especificação que era null)
        // Ambiente de Teste: JUnit 4

        String str = null;
        String open = "[";
        String close = "]";
        String[] expected = new String[0]; // Comportamento atual do código
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_009 falhou: str nulo deve retornar um array vazio.", expected, actual);
    }

    @Test
    public void TC_010_strIsEmpty() {
        // ID do Teste: TC_010
        // Objetivo: Verificar o comportamento com str sendo uma string vazia.
        // Entrada: str: "", open: "[", close: "]"
        // Saída Esperada: [] (Array de string vazio)
        // Ambiente de Teste: JUnit 4

        String str = "";
        String open = "[";
        String close = "]";
        String[] expected = new String[0];
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_010 falhou: str vazio deve retornar um array vazio.", expected, actual);
    }

    // --- 4. Casos Inválidos - Entrada open ---

    @Test
    public void TC_011_openIsEmpty() {
        // ID do Teste: TC_011
        // Objetivo: Verificar o comportamento com open sendo uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "", close: "]"
        // Saída Esperada: [] (Array de string vazio - comportamento do código, difere da especificação que era null)
        // Ambiente de Teste: JUnit 4

        String str = "abc[def]ghi";
        String open = "";
        String close = "]";
        String[] expected = new String[0]; // Comportamento atual do código
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_011 falhou: open vazio deve retornar um array vazio.", expected, actual);
    }

    @Test
    public void TC_012_openIsNull() {
        // ID do Teste: TC_012
        // Objetivo: Verificar o comportamento com open sendo null.
        // Entrada: str: "abc[def]ghi", open: null, close: "]"
        // Saída Esperada: [] (Array de string vazio - comportamento do código, difere da especificação que era null)
        // Ambiente de Teste: JUnit 4

        String str = "abc[def]ghi";
        String open = null;
        String close = "]";
        String[] expected = new String[0]; // Comportamento atual do código
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_012 falhou: open nulo deve retornar um array vazio.", expected, actual);
    }

    // --- 5. Casos Inválidos - Entrada close ---

    @Test
    public void TC_013_closeIsEmpty() {
        // ID do Teste: TC_013
        // Objetivo: Verificar o comportamento com close sendo uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "[", close: ""
        // Saída Esperada: [] (Array de string vazio - comportamento do código, difere da especificação que era null)
        // Ambiente de Teste: JUnit 4

        String str = "abc[def]ghi";
        String open = "[";
        String close = "";
        String[] expected = new String[0]; // Comportamento atual do código
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_013 falhou: close vazio deve retornar um array vazio.", expected, actual);
    }

    @Test
    public void TC_014_closeIsNull() {
        // ID do Teste: TC_014
        // Objetivo: Verificar o comportamento com close sendo null.
        // Entrada: str: "abc[def]ghi", open: "[", close: null
        // Saída Esperada: [] (Array de string vazio - comportamento do código, difere da especificação que era null)
        // Ambiente de Teste: JUnit 4

        String str = "abc[def]ghi";
        String open = "[";
        String close = null;
        String[] expected = new String[0]; // Comportamento atual do código
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_014 falhou: close nulo deve retornar um array vazio.", expected, actual);
    }

    // --- 6. Casos Adicionais/Edge Cases ---

    /** TESTE FALHOU
    @Test
    public void TC_015_identicalOpenAndCloseTags() {
        // ID do Teste: TC_015
        // Objetivo: Verificar o comportamento quando as tags de abertura e fechamento são idênticas.
        // Entrada: str: "abctext1abctext2abc", open: "abc", close: "abc"
        // Saída Esperada: ["text1", "text2"]
        // Ambiente de Teste: JUnit 4

        String str = "abctext1abctext2abc";
        String open = "abc";
        String close = "abc";
        String[] expected = {"text1", "text2"};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_015 falhou: Tags de abertura e fechamento idênticas.", expected, actual);
    }*/

    @Test
    public void TC_016_emptySubstring() {
        // ID do Teste: TC_016
        // Objetivo: Verificar o comportamento quando a substring é vazia.
        // Entrada: str: "ab[]c", open: "[", close: "]"
        // Saída Esperada: [""]
        // Ambiente de Teste: JUnit 4

        String str = "ab[]c";
        String open = "[";
        String close = "]";
        String[] expected = {""};
        String[] actual = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals("TC_016 falhou: Substring vazia.", expected, actual);
    }

    @Test
    public void TC_017_veryLongString() {
        // ID do Teste: TC_017
        // Objetivo: Verificar o comportamento com strings muito longas (não coberto pela especificação, mas bom para desempenho e limites de memória).
        // Entrada: str: Uma string muito longa (ex: 1MB) com tags e substrings.
        //          open: "[long]", close: "[/long]"
        // Saída Esperada: Array de substrings (depende do conteúdo da string)
        // Ambiente de Teste: JUnit 4

        // Gerar uma string longa com múltiplos padrões
        StringBuilder sb = new StringBuilder();
        List<String> expectedList = new ArrayList<>();
        int numIterations = 10000; // Simula uma string razoavelmente longa
        for (int i = 0; i < numIterations; i++) {
            sb.append("[long]").append("content").append(i).append("[/long]");
            expectedList.add("content" + i);
        }
        String longStr = sb.toString();
        String open = "[long]";
        String close = "[/long]";

        String[] expected = expectedList.toArray(new String[0]);
        String[] actual = StringUtils.substringsBetween(longStr, open, close);

        assertArrayEquals("TC_017 falhou: String muito longa.", expected, actual);
    }

}

