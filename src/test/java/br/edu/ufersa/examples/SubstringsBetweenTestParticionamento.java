package br.edu.ufersa.examples;
/*
 * script: https://g.co/gemini/share/dce2fd0920f4
 * automatizado: https://g.co/gemini/share/e08761824875
 */
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;
public class SubstringsBetweenTestParticionamento {

    private final substringsBetween StringProcessor = new substringsBetween();

    @Test
    public void TC_001_singleSubstringNormalBehavior() {
        System.out.println("ID do Teste: TC_001");
        System.out.println("Objetivo: Verificar o comportamento normal com uma única substring entre as tags.");
        String str = "a[b]c";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"b"};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_001 falhou: Deve retornar uma única substring 'b'", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_002_multipleSubstringsNormalBehavior() {
        System.out.println("ID do Teste: TC_002");
        System.out.println("Objetivo: Verificar o comportamento com múltiplas substrings entre as tags.");
        String str = "a[b]c[d]e";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"b", "d"};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_002 falhou: Deve retornar múltiplas substrings 'b' e 'd'", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_003_emptySubstringAdjacentTags() {
        System.out.println("ID do Teste: TC_003");
        System.out.println("Objetivo: Verificar o comportamento quando as tags são adjacentes (substring vazia).");
        String str = "a[]b";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {""};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_003 falhou: Deve retornar uma substring vazia", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_004_stringContainsOnlyTagsAndSubstring() {
        System.out.println("ID do Teste: TC_004");
        System.out.println("Objetivo: Verificar o comportamento quando a string contém apenas as tags e a substring.");
        String str = "[abc]";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"abc"};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_004 falhou: Deve retornar a substring 'abc'", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_005_multiCharacterTags() {
        System.out.println("ID do Teste: TC_005");
        System.out.println("Objetivo: Verificar o comportamento com tags de múltiplos caracteres.");
        String str = "start_abc_endstart_xyz_end";
        String open = "start_";
        String close = "_end";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"abc", "xyz"};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_005 falhou: Deve retornar 'abc' e 'xyz' com tags de múltiplos caracteres", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_006_noMatchNoSubstring() {
        System.out.println("ID do Teste: TC_006");
        System.out.println("Objetivo: Verificar o comportamento quando não há correspondência (nenhuma substring entre as tags).");
        String str = "abcdefg";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_006 falhou: Deve retornar null quando não há correspondência", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_007_openingTagButNoClosingTag() {
        System.out.println("ID do Teste: TC_007");
        System.out.println("Objetivo: Verificar o comportamento quando há uma tag de abertura, mas não uma de fechamento.");
        String str = "a[b";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_007 falhou: Deve retornar null quando há apenas a tag de abertura", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_008_closingTagButNoOpeningTag() {
        System.out.println("ID do Teste: TC_008");
        System.out.println("Objetivo: Verificar o comportamento quando há uma tag de fechamento, mas não uma de abertura.");
        String str = "b]c";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_008 falhou: Deve retornar null quando há apenas a tag de fechamento", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_009_overlappingOrNestedTags() {
        System.out.println("ID do Teste: TC_009");
        System.out.println("Objetivo: Verificar o comportamento com tags sobrepostas ou aninhadas.");
        System.out.println("(Assumindo que ele busca a próxima ocorrência da tag de fechamento após a tag de abertura).");
        String str = "a[b[c]d]e";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"b[c"}; // Conforme a interpretação de busca linear
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_009 falhou: Deve lidar com tags aninhadas conforme especificado (busca linear)", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    // --- Casos de Teste de Entradas Inválidas ---

    @Test
    public void TC_010_nullStrInput() {
        System.out.println("ID do Teste: TC_010");
        System.out.println("Objetivo: Verificar o comportamento quando str é nulo.");
        String str = null;
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=null, open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_010 falhou: Deve retornar null quando 'str' é nulo", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_011_emptyStrInput() {
        System.out.println("ID do Teste: TC_011");
        System.out.println("Objetivo: Verificar o comportamento quando str é uma string vazia.");
        String str = "";
        String open = "[";
        String close = "]";
        System.out.println("Entrada: str=\"\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {}; // Retorna um array vazio, não null
        System.out.println("Saída Esperada: \"\" (string vazia)");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_011 falhou: Deve retornar um array vazio quando 'str' é uma string vazia", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_012_nullOpenInput() {
        System.out.println("ID do Teste: TC_012");
        System.out.println("Objetivo: Verificar o comportamento quando open é nulo.");
        String str = "a[b]c";
        String open = null;
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=null, close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_012 falhou: Deve retornar null quando 'open' é nulo", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_013_emptyOpenInput() {
        System.out.println("ID do Teste: TC_013");
        System.out.println("Objetivo: Verificar o comportamento quando open é uma string vazia.");
        String str = "a[b]c";
        String open = "";
        String close = "]";
        System.out.println("Entrada: str=\"" + str + "\", open=\"\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_013 falhou: Deve retornar null quando 'open' é uma string vazia", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_014_nullCloseInput() {
        System.out.println("ID do Teste: TC_014");
        System.out.println("Objetivo: Verificar o comportamento quando close é nulo.");
        String str = "a[b]c";
        String open = "[";
        String close = null;
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=null");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_014 falhou: Deve retornar null quando 'close' é nulo", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_015_emptyCloseInput() {
        System.out.println("ID do Teste: TC_015");
        System.out.println("Objetivo: Verificar o comportamento quando close é uma string vazia.");
        String str = "a[b]c";
        String open = "[";
        String close = "";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_015 falhou: Deve retornar null quando 'close' é uma string vazia", actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_016_identicalOpenAndCloseTagsWithSubstrings() {
        System.out.println("ID do Teste: TC_016");
        System.out.println("Objetivo: Verificar o comportamento quando open e close são idênticos e há substrings.");
        System.out.println("(Assumindo que o algoritmo encontra a próxima ocorrência da tag após a tag de abertura para a tag de fechamento)");
        String str = "a_b_c_d_";
        String open = "_";
        String close = "_";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = {"b", "d"};
        System.out.println("Saída Esperada: " + Arrays.toString(expected));
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertArrayEquals("TC_016 falhou: Deve lidar com tags idênticas e múltiplas substrings", expected, actual);
        System.out.println("Resultado: SUCESSO\n");
    }

    @Test
    public void TC_017_identicalOpenAndCloseTagsNoSubstrings() {
        System.out.println("ID do Teste: TC_017");
        System.out.println("Objetivo: Verificar o comportamento quando open e close são idênticos, mas não há substrings.");
        String str = "abc";
        String open = "x";
        String close = "x";
        System.out.println("Entrada: str=\"" + str + "\", open=\"" + open + "\", close=\"" + close + "\"");
        String[] expected = null;
        System.out.println("Saída Esperada: null");
        System.out.println("Ambiente de Teste: Ambiente de execução padrão.");

        String[] actual = substringsBetween.substringsBetween(str, open, close);
        assertNull("TC_017 falhou: Deve retornar null quando tags idênticas não encontram substrings", actual);
        System.out.println("Resultado: SUCESSO\n");
    }
}

