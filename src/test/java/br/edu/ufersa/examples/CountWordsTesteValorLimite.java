package br.edu.ufersa.examples;

import org.junit.Test;
import static org.junit.Assert.*;

public class CountWordsTesteValorLimite {
    private final CountWords program = new CountWords();

    /**
     * ID do Teste: TW_001
     * Objetivo: Verificar o comportamento do programa com uma string de entrada vazia.
     * Entrada: ""
     * Saída Esperada: 0
     */
    @Test
    public void testTW001_EmptySentence() {
        String input = "";
        int expectedOutput = 0;
        int actualOutput = program.count(input);
        assertEquals("O programa deve retornar 0 para uma sentença vazia.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_002
     * Objetivo: Verificar o comportamento com uma única palavra que não termina em 's' ou 'r'.
     * Entrada: "Teste"
     * Saída Esperada: 0
     */
    @Test
    public void testTW002_SingleWordNoMatch() {
        String input = "Teste";
        int expectedOutput = 0;
        int actualOutput = program.count(input);
        assertEquals("O programa deve retornar 0 para uma palavra que não termina em 's' ou 'r'.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_003
     * Objetivo: Verificar o comportamento com uma única palavra que termina em 's'.
     * Entrada: "Palavras"
     * Saída Esperada: 1
     */
    @Test
    public void testTW003_SingleWordEndsWithS() {
        String input = "Palavras";
        int expectedOutput = 1;
        int actualOutput = program.count(input);
        assertEquals("O programa deve contar 1 para uma palavra que termina em 's'.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_004
     * Objetivo: Verificar o comportamento com uma única palavra que termina em 'r'.
     * Entrada: "Correr"
     * Saída Esperada: 1
     */
    @Test
    public void testTW004_SingleWordEndsWithR() {
        String input = "Correr";
        int expectedOutput = 1;
        int actualOutput = program.count(input);
        assertEquals("O programa deve contar 1 para uma palavra que termina em 'r'.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_005
     * Objetivo: Verificar o comportamento quando a palavra é apenas a letra 's' ou 'r'.
     * Entrada: "s r"
     * Saída Esperada: 2
     */
    @Test
    public void testTW005_WordIsSingleLetter() {
        String input = "s r";
        int expectedOutput = 2;
        int actualOutput = program.count(input);
        assertEquals("O programa deve contar palavras de uma única letra 's' ou 'r'.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_006
     * Objetivo: Verificar se caracteres não-letra delimitam corretamente as palavras.
     * Entrada: "Carros, Casas. Flores-"
     * Saída Esperada: 2 (Carros, Casas)
     */
    @Test
    public void testTW006_NonAlphaDelimiters() {
        String input = "Carros, Casas. Flores-";
        int expectedOutput = 3;
        int actualOutput = program.count(input);
        assertEquals("Delimitadores não-alfabéticos devem separar as palavras corretamente.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_007
     * Objetivo: Verificar que 's' ou 'r' no meio da palavra não são contados.
     * Entrada: "Estudar Curso Verbas"
     * Saída Esperada: 1 (Verbas)
     */
    @Test
    public void testTW007_MidWordSOrR() {
        String input = "Estudar Curso Verbas";
        int expectedOutput = 2;
        int actualOutput = program.count(input);
        assertEquals("Letras 's' ou 'r' no meio da palavra não devem ser contadas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_008
     * Objetivo: Verificar se o programa lida corretamente com maiúsculas e minúsculas nas terminações.
     * Entrada: "casas flores BRASIL CarroS"
     * Saída Esperada: 3 (casas, CarroS, flores)
     */
    @Test
    public void testTW008_CaseInsensitiveEndings() {
        String input = "casas flores BRASIL CarroS";
        int expectedOutput = 3;
        int actualOutput = program.count(input);
        assertEquals("O programa deve ser case-insensitive para as terminações 's' e 'r'.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_009
     * Objetivo: Testar uma frase mais complexa com várias condições.
     * Entrada: "Os meus amigos, que gostam de jogar e correr, compraram vários carros."
     * Saída Esperada: 4 (amigos, jogar, correr, carros)
     */
    @Test
    public void testTW009_ComplexSentence() {
        String input = "Os meus amigos, que gostam de jogar e correr, compraram vários carros.";
        int expectedOutput = 4;
        int actualOutput = program.count(input);
        assertEquals("A contagem deve ser precisa em frases complexas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_010
     * Objetivo: Verificar o desempenho e a correção com uma sentença mais longa.
     * Entrada: Sentença longa.
     * Saída Esperada: 14
     */
    @Test
    public void testTW010_LongSentence() {
        String input = "A tecnologia avança a passos largos, trazendo inovações revolucionárias para todas as áreas das nossas vidas. Empresas buscam soluções cada vez mais eficientes e sustentáveis para os seus processos. Profissionais de diversas áreas precisam se adaptar às novas ferramentas e metodologias para se manterem relevantes no mercado. Os cursos de programação e análise de dados estão em alta, preparando indivíduos para os desafios futuros. Muitos jovens estão interessados em desenvolver habilidades para criar seus próprios softwares ou aplicativos. A inteligência artificial, por exemplo, promete transformar a maneira como interagimos com as máquinas e realizamos tarefas complexas. É fundamental que as pessoas compreendam o impacto dessas transformações para que possam aproveitar ao máximo as oportunidades que surgem.";
        int expectedOutput = 14;
        int actualOutput = program.count(input);
        assertEquals("A contagem deve ser precisa em sentenças longas.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_011
     * Objetivo: Verificar o comportamento quando a entrada consiste apenas em delimitadores não-letra.
     * Entrada: "123 !@# %^&"
     * Saída Esperada: 0
     */
    @Test
    public void testTW011_OnlyDelimiters() {
        String input = "123 !@# %^&";
        int expectedOutput = 0;
        int actualOutput = program.count(input);
        assertEquals("O programa deve retornar 0 se a entrada contém apenas delimitadores.", expectedOutput, actualOutput);
    }

    /**
     * ID do Teste: TW_012
     * Objetivo: Verificar se múltiplos espaços são tratados corretamente como um único delimitador.
     * Entrada: "  Casas   Carros     Cores  "
     * Saída Esperada: 3 (Casas, Carros, Cores)
     */
    @Test
    public void testTW012_MultipleSpaces() {
        String input = "  Casas   Carros     Cores  ";
        int expectedOutput = 3;
        int actualOutput = program.count(input);
        assertEquals("Múltiplos espaços devem ser tratados como um único delimitador de palavra.", expectedOutput, actualOutput);
    }

}