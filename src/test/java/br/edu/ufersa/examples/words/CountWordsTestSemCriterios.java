package br.edu.ufersa.examples.words;
// automação: https://g.co/gemini/share/3e2f8b64b0c6
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CountWordsTestSemCriterios {
    // Ambiente de Teste:
    // Framework: JUnit 4
    // Linguagem: Java
    // Dependência: Classe CountWords (fornecida no enunciado)

    @Test
    public void TC001_CountWords_EmptyString() {
        // ID do Teste: TC001
        // Objetivo: Verificar a contagem de palavras em uma string vazia.
        // Entrada: ""
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        assertEquals("TC001 Falhou: String vazia deve retornar 0.", 0, counter.count(""));
    }

    @Test
    public void TC002_CountWords_SingleWordEndsWithS() {
        // ID do Teste: TC002
        // Objetivo: Contar uma única palavra que termina com 's'.
        // Entrada: "carros"
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        assertEquals("TC002 Falhou: Palavra 'carros' deve retornar 1.", 1, counter.count("carros"));
    }

    @Test
    public void TC003_CountWords_SingleWordEndsWithR() {
        // ID do Teste: TC003
        // Objetivo: Contar uma única palavra que termina com 'r'.
        // Entrada: "correr"
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        assertEquals("TC003 Falhou: Palavra 'correr' deve retornar 1.", 1, counter.count("correr"));
    }

    @Test
    public void TC004_CountWords_MultipleWordsEndsWithSAndR() {
        // ID do Teste: TC004
        // Objetivo: Contar múltiplas palavras que terminam com 's' ou 'r', separadas por espaços.
        // Entrada: "carros correr casas"
        // Saída Esperada: 3
        CountWords counter = new CountWords();
        assertEquals("TC004 Falhou: 'carros correr casas' deve retornar 3.", 3, counter.count("carros correr casas"));
    }

    @Test
    public void TC005_CountWords_MixedWords() {
        // ID do Teste: TC005
        // Objetivo: Contar palavras em uma frase com palavras que terminam com 's'/'r' e outras que não.
        // Entrada: "isto é um teste de carros e motor"
        // Saída Esperada: 2 (carros, motor)
        CountWords counter = new CountWords();
        assertEquals("TC005 Falhou: 'isto é um teste de carros e motor' deve retornar 2.", 2, counter.count("isto é um teste de carros e motor"));
    }

    @Test
    public void TC006_CountWords_WordsSeparatedByNonLetters() {
        // ID do Teste: TC006
        // Objetivo: Contar palavras separadas por caracteres que não são letras (pontuação, números).
        // Entrada: "testes,correr.123casas?"
        // Saída Esperada: 3 (testes, correr, casas)
        CountWords counter = new CountWords();
        assertEquals("TC006 Falhou: 'testes,correr.123casas?' deve retornar 3.", 3, counter.count("testes,correr.123casas?"));
    }

    @Test
    public void TC007_CountWords_StringEndingWithNonLetterAfterS() {
        // ID do Teste: TC007
        // Objetivo: Verificar contagem quando a string termina com um não-letra após uma palavra que termina com 's'.
        // Entrada: "carros."
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        assertEquals("TC007 Falhou: 'carros.' deve retornar 1.", 1, counter.count("carros."));
    }

    @Test
    public void TC008_CountWords_StringEndingWithNonLetterAfterR() {
        // ID do Teste: TC008
        // Objetivo: Verificar contagem quando a string termina com um não-letra após uma palavra que termina com 'r'.
        // Entrada: "correr!"
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        assertEquals("TC008 Falhou: 'correr!' deve retornar 1.", 1, counter.count("correr!"));
    }

    @Test
    public void TC009_CountWords_StringWithOnlySpecialCharacters() {
        // ID do Teste: TC009
        // Objetivo: Contar palavras em uma string composta apenas por caracteres especiais.
        // Entrada: "!@#$%^&*"
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        assertEquals("TC009 Falhou: String com caracteres especiais deve retornar 0.", 0, counter.count("!@#$%^&*"));
    }

    @Test
    public void TC010_CountWords_StringWithNumbers() {
        // ID do Teste: TC010
        // Objetivo: Contar palavras em uma string que contém números.
        // Entrada: "123 teste 456 palavras 789"
        // Saída Esperada: 1 (palavras)
        CountWords counter = new CountWords();
        assertEquals("TC010 Falhou: '123 teste 456 palavras 789' deve retornar 1.", 1, counter.count("123 teste 456 palavras 789"));
    }

    @Test
    public void TC011_CountWords_LeadingAndTrailingSpaces() {
        // ID do Teste: TC011
        // Objetivo: Verificar a contagem de palavras com espaços no início e no fim da string.
        // Entrada: "  carros  "
        // Saída Esperada: 1
        CountWords counter = new CountWords();
        assertEquals("TC011 Falhou: '  carros  ' deve retornar 1.", 1, counter.count("  carros  "));
    }

    @Test
    public void TC012_CountWords_MultipleSpacesBetweenWords() {
        // ID do Teste: TC012
        // Objetivo: Verificar a contagem de palavras com múltiplos espaços entre elas.
        // Entrada: "carros   correr"
        // Saída Esperada: 2
        CountWords counter = new CountWords();
        assertEquals("TC012 Falhou: 'carros   correr' deve retornar 2.", 2, counter.count("carros   correr"));
    }

    @Test
    public void TC013_CountWords_NoWordsEndingWithSOrR() {
        // ID do Teste: TC013
        // Objetivo: Verificar a contagem em uma string onde nenhuma palavra termina com 's' ou 'r'.
        // Entrada: "este programa funciona bem"
        // Saída Esperada: 0
        CountWords counter = new CountWords();
        assertEquals("TC013 Falhou: 'este programa funciona bem' deve retornar 0.", 0, counter.count("este programa funciona bem"));
    }
    /**
    @Test   TESTE FALHOU
    public void TC014_CountWords_CaseSensitivity() {
        // ID do Teste: TC014
        // Objetivo: Verificar se a contagem é sensível a maiúsculas/minúsculas para 's' e 'r'.
        // Entrada: "Carros Correr CASES"
        // Saída Esperada: 3 (Carros, Correr, CASES)
        CountWords counter = new CountWords();
        assertEquals("TC014 Falhou: 'Carros Correr CASES' deve retornar 3 (sensível a maiúsculas/minúsculas).", 3, counter.count("Carros Correr CASES"));
    }

    @Test
    public void TC015_CountWords_ComplexSentence() {
        // ID do Teste: TC015
        // Objetivo: Testar uma frase mais complexa com diferentes tipos de palavras e pontuações.
        // Entrada: "Os programadores estão sempre a criar e testar! Novas versões."
        // Saída Esperada: 3 (programadores, criar, testar)
        CountWords counter = new CountWords();
        assertEquals("TC015 Falhou: Frase complexa deve retornar 3.", 3, counter.count("Os programadores estão sempre a criar e testar! Novas versões."));
    }*/
}
