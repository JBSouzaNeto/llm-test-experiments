package br.edu.ufersa.examples.utils;
/*
 * script: https://g.co/gemini/share/92a8cc7226ae
 * automatizado: https://g.co/gemini/share/919a15589ae5
 */

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class StringUtilsTestCoberturaCondicao {

    @Test
    public void T001_testStrNull() {
        // ID do Teste: T001
        // Objetivo: Verificar o retorno quando str é nulo.
        // Entrada: str: null, open: "[", close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween(null, "[", "]"));
    }

    @Test
    public void T002_testStrNotNull() {
        // ID do Teste: T002
        // Objetivo: Verificar o comportamento quando str não é nulo.
        // Entrada: str: "abc[def]ghi", open: "[", close: "]"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc[def]ghi", "[", "]"));
    }

    @Test
    public void T003_testOpenNull() {
        // ID do Teste: T003
        // Objetivo: Verificar o retorno quando open é nulo.
        // Entrada: str: "abc[def]ghi", open: null, close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween("abc[def]ghi", null, "]"));
    }

    @Test
    public void T004_testOpenEmpty() {
        // ID do Teste: T004
        // Objetivo: Verificar o retorno quando open é uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "", close: "]"
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween("abc[def]ghi", "", "]"));
    }

    @Test
    public void T005_testOpenNotEmpty() {
        // ID do Teste: T005
        // Objetivo: Verificar o comportamento quando open não é nulo ou vazio.
        // Entrada: str: "abc<def>ghi", open: "<", close: ">"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc<def>ghi", "<", ">"));
    }

    @Test
    public void T006_testCloseNull() {
        // ID do Teste: T006
        // Objetivo: Verificar o retorno quando close é nulo.
        // Entrada: str: "abc[def]ghi", open: "[", close: null
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween("abc[def]ghi", "[", null));
    }

    @Test
    public void T007_testCloseEmpty() {
        // ID do Teste: T007
        // Objetivo: Verificar o retorno quando close é uma string vazia.
        // Entrada: str: "abc[def]ghi", open: "[", close: ""
        // Saída Esperada: new String[0] (array vazio)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween("abc[def]ghi", "[", ""));
    }

    @Test
    public void T008_testCloseNotEmpty() {
        // ID do Teste: T008
        // Objetivo: Verificar o comportamento quando close não é nulo ou vazio.
        // Entrada: str: "abc{def}ghi", open: "{", close: "}"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc{def}ghi", "{", "}"));
    }

    // --- Condição: strLen == 0 (Dentro do método substringsBetween) ---

    @Test
    public void T009_testStrLengthZero() {
        // ID do Teste: T009
        // Objetivo: Verificar o retorno quando str tem comprimento zero.
        // Entrada: str: "", open: "a", close: "b"
        // Saída Esperada: new String[0] (array vazio - EMPTY_STRING_ARRAY)
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[0], StringUtils.substringsBetween("", "a", "b"));
    }

    /**@Test
    public void T010_testStrLengthGreaterThanZeroNoMatch() {
        // ID do Teste: T010
        // Objetivo: Verificar o comportamento quando str tem comprimento maior que zero e não há matches.
        // Entrada: str: "test", open: "t", close: "t"
        // Saída Esperada: null (sem matches)
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("test", "t", "t"));
    }*/

    // --- Condição: pos < strLen - closeLen (Loop while) ---

    @Test
    public void T011_testLoopEnters() {
        // ID do Teste: T011
        // Objetivo: Verificar o loop quando pos é menor que strLen - closeLen (loop entra).
        // Entrada: str: "<a><b>", open: "<", close: ">"
        // Saída Esperada: ["a", "b"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"a", "b"}, StringUtils.substringsBetween("<a><b>", "<", ">"));
    }

    @Test
    public void T012_testLoopDoesNotEnterOrTerminates() {
        // ID do Teste: T012
        // Objetivo: Verificar o loop quando pos é maior ou igual a strLen - closeLen (loop não entra ou termina).
        // Entrada: str: "abc", open: "x", close: "y"
        // Saída Esperada: null
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("abc", "x", "y"));
    }

    @Test
    public void T013_testStringTooShortForCloseDelimiter() {
        // ID do Teste: T013
        // Objetivo: Verificar o loop quando a string é curta demais para conter um delimitador de fechamento.
        // Entrada: str: "ab", open: "a", close: "bcd" (closeLen = 3)
        // Saída Esperada: null
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("ab", "a", "bcd"));
    }

    // --- Condição: start < 0 (Dentro do loop while, str.indexOf(open, pos)) ---

    @Test
    public void T014_testOpenDelimiterNotFound() {
        // ID do Teste: T014
        // Objetivo: Verificar quando o delimitador de abertura não é encontrado (start < 0).
        // Entrada: str: "abcde", open: "x", close: "y"
        // Saída Esperada: null
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("abcde", "x", "y"));
    }

    @Test
    public void T015_testOpenDelimiterFound() {
        // ID do Teste: T015
        // Objetivo: Verificar quando o delimitador de abertura é encontrado (start >= 0).
        // Entrada: str: "abc[def]ghi", open: "[", close: "]"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc[def]ghi", "[", "]"));
    }

    // --- Condição: end < 0 (Dentro do loop while, str.indexOf(close, start)) ---

    @Test
    public void T016_testCloseDelimiterNotFound() {
        // ID do Teste: T016
        // Objetivo: Verificar quando o delimitador de fechamento não é encontrado (end < 0).
        // Entrada: str: "abc[def", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("abc[def", "[", "]"));
    }

    @Test
    public void T017_testCloseDelimiterFound() {
        // ID do Teste: T017
        // Objetivo: Verificar quando o delimitador de fechamento é encontrado (end >= 0).
        // Entrada: str: "abc[def]", open: "[", close: "]"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc[def]", "[", "]"));
    }

    // --- Condição: list.isEmpty() (Após o loop while) ---

    @Test
    public void T018_testListEmptyAfterLoop() {
        // ID do Teste: T018
        // Objetivo: Verificar quando nenhuma substring é encontrada (list está vazia).
        // Entrada: str: "abcdef", open: "[", close: "]"
        // Saída Esperada: null
        // Ambiente: JVM Padrão
        assertNull(StringUtils.substringsBetween("abcdef", "[", "]"));
    }

    @Test
    public void T019_testListNotEmptyAfterLoop() {
        // ID do Teste: T019
        // Objetivo: Verificar quando pelo menos uma substring é encontrada (list não está vazia).
        // Entrada: str: "abc[def]ghi", open: "[", close: "]"
        // Saída Esperada: ["def"]
        // Ambiente: JVM Padrão
        assertArrayEquals(new String[]{"def"}, StringUtils.substringsBetween("abc[def]ghi", "[", "]"));
    }
}
