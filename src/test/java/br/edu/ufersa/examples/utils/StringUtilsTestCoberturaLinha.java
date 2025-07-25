package br.edu.ufersa.examples.utils;
/*
 * script: https://g.co/gemini/share/913a8d72dd08
 * automatizado: https://g.co/gemini/share/f83ca5d375f1
 */

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class StringUtilsTestCoberturaLinha {

    // Cenário 1: Entradas Nulas ou Vazias para str, open, ou close

    @Test
    public void T_SUB_BETWEEN_001_TestNullStr() {
        // ID do Teste: T_SUB_BETWEEN_001
        // Objetivo: Testar o comportamento quando str é nulo.
        // Entrada: str: null, open: "[", close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween(null, "[", "]");
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void T_SUB_BETWEEN_002_TestNullOpen() {
        // ID do Teste: T_SUB_BETWEEN_002
        // Objetivo: Testar o comportamento quando open é nulo.
        // Entrada: str: "abc[def]ghi", open: null, close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abc[def]ghi", null, "]");
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void T_SUB_BETWEEN_003_TestNullClose() {
        // ID do Teste: T_SUB_BETWEEN_003
        // Objetivo: Testar o comportamento quando close é nulo.
        // Entrada: str: "abc[def]ghi", open: "[", close: null
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abc[def]ghi", "[", null);
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void T_SUB_BETWEEN_004_TestEmptyStr() {
        // ID do Teste: T_SUB_BETWEEN_004
        // Objetivo: Testar o comportamento quando str é uma string vazia.
        // Entrada: str: "", open: "[", close: "]"
        // Saída Esperada: EMPTY_STRING_ARRAY (array vazio estático)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("", "[", "]");
        assertArrayEquals(new String[0], result); // EMPTY_STRING_ARRAY é um new String[0]
    }

    @Test
    public void T_SUB_BETWEEN_005_TestEmptyOpen() {
        // ID do Teste: T_SUB_BETWEEN_005
        // Objetivo: Testar o comportamento quando open é uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "", close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abc[def]ghi", "", "]");
        assertArrayEquals(new String[0], result);
    }

    @Test
    public void T_SUB_BETWEEN_006_TestEmptyClose() {
        // ID do Teste: T_SUB_BETWEEN_006
        // Objetivo: Testar o comportamento quando close é uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "[", close: ""
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abc[def]ghi", "[", "");
        assertArrayEquals(new String[0], result);
    }

    // Cenário 2: Casos de Sucesso com Múltiplas Ocorrências

    @Test
    public void T_SUB_BETWEEN_007_TestMultipleOccurrences() {
        // ID do Teste: T_SUB_BETWEEN_007
        // Objetivo: Testar com múltiplas ocorrências de substrings.
        // Entrada: str: "a[b]c[d]e[f]", open: "[", close: "]"
        // Saída Esperada: {"b", "d", "f"}
        // Ambiente: JVM padrão
        String[] expected = {"b", "d", "f"};
        String[] result = StringUtils.substringsBetween("a[b]c[d]e[f]", "[", "]");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_008_TestOverlappingTags() {
        // ID do Teste: T_SUB_BETWEEN_008
        // Objetivo: Testar com tags de abertura e fechamento que se sobrepõem parcialmente.
        // Entrada: str: "start<tag>middle</tag>end", open: "<tag>", close: "</tag>"
        // Saída Esperada: {"middle"}
        // Ambiente: JVM padrão
        String[] expected = {"middle"};
        String[] result = StringUtils.substringsBetween("start<tag>middle</tag>end", "<tag>", "</tag>");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_009_TestEmptySubstrings() {
        // ID do Teste: T_SUB_BETWEEN_009
        // Objetivo: Testar com tags vazias ao redor de uma string.
        // Entrada: str: "<><><>", open: "<", close: ">"
        // Saída Esperada: {"", "", ""}
        // Ambiente: JVM padrão
        String[] expected = {"", "", ""};
        String[] result = StringUtils.substringsBetween("<><><>", "<", ">");
        assertArrayEquals(expected, result);
    }

    // Cenário 3: Casos Onde Nenhuma Substring é Encontrada

    @Test
    public void T_SUB_BETWEEN_010_TestOpenTagNotFound() {
        // ID do Teste: T_SUB_BETWEEN_010
        // Objetivo: Testar quando a tag de abertura não é encontrada.
        // Entrada: str: "abcdef", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abcdef", "[", "]");
        assertNull(result);
    }

    @Test
    public void T_SUB_BETWEEN_011_TestCloseTagNotFound() {
        // ID do Teste: T_SUB_BETWEEN_011
        // Objetivo: Testar quando a tag de fechamento não é encontrada após uma tag de abertura.
        // Entrada: str: "abc[def", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente: JVM padrão
        String[] result = StringUtils.substringsBetween("abc[def", "[", "]");
        assertNull(result);
    }

    @Test
    public void T_SUB_BETWEEN_012_TestEmptyTagsNoContent() {
        // ID do Teste: T_SUB_BETWEEN_012
        // Objetivo: Testar quando há tags de abertura e fechamento, mas sem conteúdo entre elas, e a lista permanece vazia.
        // Entrada: str: "ab[][]cd", open: "[", close: "]"
        // Saída Esperada: {"", ""}
        // Ambiente: JVM padrão
        String[] expected = {"", ""};
        String[] result = StringUtils.substringsBetween("ab[][]cd", "[", "]");
        assertArrayEquals(expected, result);
    }

    // Cenário 4: Casos de Borda e Detalhes de Implementação

    @Test
    public void T_SUB_BETWEEN_013_TestStrWithOnlyTagsAndSubstring() {
        // ID do Teste: T_SUB_BETWEEN_013
        // Objetivo: Testar quando a string contém apenas as tags e a substring.
        // Entrada: str: "[abc]", open: "[", close: "]"
        // Saída Esperada: {"abc"}
        // Ambiente: JVM padrão
        String[] expected = {"abc"};
        String[] result = StringUtils.substringsBetween("[abc]", "[", "]");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_014_TestStrEndsAfterCloseTag() {
        // ID do Teste: T_SUB_BETWEEN_014
        // Objetivo: Testar quando a string termina logo após a tag de fechamento, sem espaço extra.
        // Entrada: str: "start[end]", open: "[", close: "]"
        // Saída Esperada: {"end"}
        // Ambiente: JVM padrão
        String[] expected = {"end"};
        String[] result = StringUtils.substringsBetween("start[end]", "[", "]");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_015_TestPosEqualToStrLenMinusCloseLen() {
        // ID do Teste: T_SUB_BETWEEN_015
        // Objetivo: Testar quando pos no loop while se torna igual a strLen - closeLen.
        // Entrada: str: "x[y]z", open: "[", close: "]"
        // Saída Esperada: {"y"}
        // Ambiente: JVM padrão
        String[] expected = {"y"};
        String[] result = StringUtils.substringsBetween("x[y]z", "[", "]");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_016_TestSameOpenAndCloseTags() {
        // ID do Teste: T_SUB_BETWEEN_016
        // Objetivo: Testar com tags de abertura e fechamento que são iguais.
        // Entrada: str: "aXbXc", open: "X", close: "X"
        // Saída Esperada: {"b"}
        // Ambiente: JVM padrão
        String[] expected = {"b"};
        String[] result = StringUtils.substringsBetween("aXbXc", "X", "X");
        assertArrayEquals(expected, result);
    }

    @Test
    public void T_SUB_BETWEEN_017_TestLongerTags() {
        // ID do Teste: T_SUB_BETWEEN_017
        // Objetivo: Testar com tags de abertura e fechamento mais longas que a própria substring.
        // Entrada: str: "abc<<<<<def>>>>>ghi", open: "<<<<<", close: ">>>>>"
        // Saída Esperada: {"def"}
        // Ambiente: JVM padrão
        String[] expected = {"def"};
        String[] result = StringUtils.substringsBetween("abc<<<<<def>>>>>ghi", "<<<<<", ">>>>>");
        assertArrayEquals(expected, result);
    }
}
