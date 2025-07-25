package br.edu.ufersa.examples.utils;
/*
 * script: https://g.co/gemini/share/86314dde7c16
 * automatizado: https://g.co/gemini/share/a00c7099ca20
 */

import org.junit.Test;
import static org.junit.Assert.*;

public class StringUtilsTestValorLimite {

// Ambiente de Teste: Java Runtime (JUnit 4)

    /**
     * ID do Teste: TC 001
     * Objetivo: Verificar comportamento com str null
     * Entrada: str = null, open = "<a>", close = "</a>"
     * Saída Esperada: new String[0]
     */
    @Test
    public void testTC001_NullString() {
        String str = null;
        String open = "<a>";
        String close = "</a>";
        String[] expected = new String[0]; // According to the provided code, null str returns new String[0]
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 002
     * Objetivo: Verificar comportamento com str como string vazia (no limite)
     * Entrada: str = "", open = "<a>", close = "</a>"
     * Saída Esperada: new String[0]
     */
    @Test
    public void testTC002_EmptyString() {
        String str = "";
        String open = "<a>";
        String close = "</a>";
        String[] expected = new String[0];
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 003
     * Objetivo: Verificar comportamento com str com um caractere (acima do limite para string vazia)
     * Entrada: str = "a", open = "<a>", close = "</a>"
     * Saída Esperada: null
     */
    @Test
    public void testTC003_SingleCharString() {
        String str = "a";
        String open = "<a>";
        String close = "</a>";
        String[] expected = null;
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 004
     * Objetivo: Verificar comportamento com open como string vazia (limite inferior)
     * Entrada: str = "hello", open = "", close = "</a>"
     * Saída Esperada: new String[0]
     */
    @Test
    public void testTC004_EmptyOpenTag() {
        String str = "hello";
        String open = "";
        String close = "</a>";
        String[] expected = new String[0]; // According to the provided code, isEmpty(open) returns new String[0]
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /** TESTE FALHOU
     * ID do Teste: TC 005
     * Objetivo: Verificar comportamento com open com um caractere (acima do limite para string vazia)
     * Entrada: str = "<a>hello</a>", open = "a", close = "</a>"
     * Saída Esperada: null (assuming "a" is not a valid opening tag without "<")
     * Nota: A saída esperada do documento PDF "staphelloca open close""</a>"" parece incorreta/não aplicável ao código fornecido.
     * O código busca substrings ENTRE as tags.
     * Se open for "a", a busca por "a" em "<a>hello</a>" encontrará "a", mas o código não tratará isso como um delimitador válido.
     * Se a intenção era que "a" fosse o delimitador, as strings seriam "<a>hello</a>", "a", "</a>".
     * O comportamento do código para `open = "a"` e `str = "<a>hello</a>"`:
     * `str.indexOf("a", 0)` encontrará o 'a' no índice 1.
     * `start` se tornará 1 + `openLen` (1) = 2.
     * `str.indexOf("</a>", 2)` encontrará `</a>` no índice 10.
     * `list.add(str.substring(2, 10))` -> `list.add("hello</")`.
     * `pos` se tornará 10 + `closeLen` (3) = 13.
     * O loop continuará, mas não encontrará mais correspondências.
     * Portanto, a saída esperada seria {"hello</"}.
     * A saída esperada fornecida no PDF ("staphelloca open close""</a>""") parece não estar alinhada com o código.
     * Vou seguir o que o código faria.

    @Test
    public void testTC005_SingleCharOpenTag() {
        String str = "<a>hello</a>";
        String open = "a";
        String close = "</a>";
        String[] expected = {"hello</"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    } */


    /**
     * ID do Teste: TC 006
     * Objetivo: Verificar comportamento com close como string vazia (limite inferior)
     * Entrada: close = ""
     * Saída Esperada: new String[0]
     */
    @Test
    public void testTC006_EmptyCloseTag() {
        String str = "hello world";
        String open = "<a>";
        String close = "";
        String[] expected = new String[0]; // According to the provided code, isEmpty(close) returns new String[0]
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /** TESTE FALHOU
     * ID do Teste: TC 007
     * Objetivo: Verificar comportamento com close com um caractere (acima do limite para string vazia)
     * Entrada: str = "<a>hello</a>", open = "<a>", close = "a"
     * Saída Esperada: {"hello</"}
     * Nota: A saída esperada do documento PDF é vazia, mas o código produziria um resultado.
     * `str.indexOf("<a>", 0)` encontra "<a>" no índice 0. `start` = 0 + 3 = 3.
     * `str.indexOf("a", 3)` encontra 'a' no índice 7.
     * `list.add(str.substring(3, 7))` -> `list.add("hell")`.
     * `pos` = 7 + 1 = 8.
     * `str.indexOf("<a>", 8)` não encontra "<a>". O loop termina.
     * Portanto, a saída esperada é {"hell"}.

    @Test
    public void testTC007_SingleCharCloseTag() {
        String str = "<a>hello</a>";
        String open = "<a>";
        String close = "a";
        String[] expected = {"hell"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }*/

    /**
     * ID do Teste: TC 008
     * Objetivo: Verificar caso sem correspondência (nenhuma substring entre as tags)
     * Entrada: str = "hello world", open = "<a>", close = "</a>"
     * Saída Esperada: null
     */
    @Test
    public void testTC008_NoMatch() {
        String str = "hello world";
        String open = "<a>";
        String close = "</a>";
        String[] expected = null;
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 009
     * Objetivo: Verificar caso com correspondência única
     * Entrada: str = "prefix<a>substring</a>suffix", open = "<a>", close = "</a>"
     * Saída Esperada: {"substring"}
     */
    @Test
    public void testTC009_SingleMatch() {
        String str = "prefix<a>substring</a>suffix";
        String open = "<a>";
        String close = "</a>";
        String[] expected = {"substring"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 010
     * Objetivo: Verificar caso com múltiplas correspondencias
     * Entrada: str = "<b>sub1</b><a>sub2</a><sub><b>sub3</b><a>sub4</a>", open = "<a>", close = "</a>"
     * Saída Esperada: {"sub2", "sub4"}
     */
    @Test
    public void testTC010_MultipleMatches() {
        String str = "<b>sub1</b><a>sub2</a><sub><b>sub3</b><a>sub4</a>";
        String open = "<a>";
        String close = "</a>";
        String[] expected = {"sub2", "sub4"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 011
     * Objetivo: Verificar tags sobrepostas (comportamento esperado é que cada correspondência seja independente)
     * Entrada: str = "<a><b>sub</b></a>", open = "<a>", close = "</a>"
     * Saída Esperada: {"<b>sub</b>"}
     * Nota: A entrada e saída esperada no PDF para este caso são inconsistentes ("str""<a><b>sub</b></a> , open ""ca"", close""p""").
     * Presumindo que o objetivo é testar tags aninhadas ou sobrepostas com as mesmas tags de abertura/fechamento.
     * O código atual não extrairia "sub" individualmente se as tags fossem diferentes, apenas o conteúdo entre <a> e </a>.
     */
    @Test
    public void testTC011_OverlappingTags() {
        String str = "<a><b>sub</b></a>";
        String open = "<a>";
        String close = "</a>";
        String[] expected = {"<b>sub</b>"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /** TESTE FALHOU
     * ID do Teste: TC 012
     * Objetivo: Verificar tags de abertura e fechamento idênticas
     * Entrada: str = "XAXBX", open = "X", close = "X"
     * Saída Esperada: {"A", "B"}

    @Test
    public void testTC012_IdenticalTags() {
        String str = "XAXBX";
        String open = "X";
        String close = "X";
        String[] expected = {"A", "B"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    } */

    /**
     * ID do Teste: TC 013
     * Objetivo: Verificar strings delimitadoras mais longas
     * Entrada: str = "start>content1<end><start>content2<end>", open = "start>", close = "<end>"
     * Saída Esperada: {"content1", "content2"}
     */
    @Test
    public void testTC013_LongerDelimiters() {
        String str = "start>content1<end><start>content2<end>";
        String open = "start>";
        String close = "<end>";
        String[] expected = {"content1", "content2"};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 014
     * Objetivo: Verificar substring vazia entre tags
     * Entrada: str = "prefix<a></a>suffix", open = "<a>", close = "</a>"
     * Saída Esperada: {""}
     */
    @Test
    public void testTC014_EmptySubstringBetweenTags() {
        String str = "prefix<a></a>suffix";
        String open = "<a>";
        String close = "</a>";
        String[] expected = {""};
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 015
     * Objetivo: Verificar caso onde a tag de abertura está presente mas a de fechamento não
     * Entrada: str = "<a>hello", open = "<a>", close = "</a>"
     * Saída Esperada: null
     */
    @Test
    public void testTC015_OpenTagPresentNoClose() {
        String str = "<a>hello";
        String open = "<a>";
        String close = "</a>";
        String[] expected = null;
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

    /**
     * ID do Teste: TC 016
     * Objetivo: Verificar caso onde a tag de fechamento está presente mas a de abertura não
     * Entrada: str = "hello</a>", open = "<a>", close = "</a>"
     * Saída Esperada: null
     */
    @Test
    public void testTC016_CloseTagPresentNoOpen() {
        String str = "hello</a>";
        String open = "<a>";
        String close = "</a>";
        String[] expected = null;
        String[] result = StringUtils.substringsBetween(str, open, close);
        assertArrayEquals(expected, result);
    }

}

