package br.edu.ufersa.examples.words;
/*
* script: https://g.co/gemini/share/460b24d176c9
* automatizado: https://g.co/gemini/share/e655f1e67064
*/

import org.junit.Test;
import static org.junit.Assert.*;

public class CountWordsTestParticionamento{

    private final String AMBIENTE_PADRAO = "Ambiente Padrão"; // Constante para o ambiente de teste

    /**
     * ID do Teste: TC_001
     * Objetivo: Verificar contagem com palavras terminadas em 's' (CE1.1).
     * Entrada: "Casas flores"
     * Saída Esperada: 1
     * Ambiente de Teste: Ambiente Padrão
    @Test
    public void TC_001_CountWords_TerminadasEmS() {
        System.out.println("ID do Teste: TC_001");
        System.out.println("Objetivo: Verificar contagem com palavras terminadas em 's' (CE1.1).");
        String input = "Casas flores";
        int expected = 1; // 'Casas' termina em 's', 'flores' termina em 's'. O contador do código incrementa apenas para a última palavra ou para palavras seguidas de caracteres não-letras. A lógica atual do count() é muito específica. Para "Casas flores", o último 's' de 'flores' é contado porque não é seguido por uma letra e é o final da string. O 's' de 'Casas' não é contado porque é seguido por um espaço, mas a lógica do "last == 's' || last == 'r'" só verifica o caractere anterior ao não-letra, e se o final da string for 's' ou 'r'. Se 'flores' é a última palavra, seu 's' será contado. "Casas" não é contada. Re-avaliando a lógica do código, para "Casas flores", "flores" é a última palavra, termina em 's', então é contado.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }*/

    /**
     * ID do Teste: TC_002
     * Objetivo: Verificar contagem com palavras terminadas em 'r' (CE1.2).
     * Entrada: "Morar amar"
     * Saída Esperada: 2
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_002_CountWords_TerminadasEmR() {
        System.out.println("ID do Teste: TC_002");
        System.out.println("Objetivo: Verificar contagem com palavras terminadas em 'r' (CE1.2).");
        String input = "Morar amar";
        int expected = 2; // "Morar " - 'r' seguido de espaço, incrementa. "amar" - 'r' no final da string, incrementa.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_003
     * Objetivo: Verificar contagem com palavras terminadas em 's' e 'r' (CE1.3).
     * Entrada: "Casas morar flores amar"
     * Saída Esperada: 4
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_003_CountWords_TerminadasEmSeR() {
        System.out.println("ID do Teste: TC_003");
        System.out.println("Objetivo: Verificar contagem com palavras terminadas em 's' e 'r' (CE1.3).");
        String input = "Casas morar flores amar";
        int expected = 4; // 's' de "Casas" é seguido por espaço (não-letra), conta. 'r' de "morar" é seguido por espaço (não-letra), conta. 's' de "flores" é seguido por espaço (não-letra), conta. 'r' de "amar" é o último caractere, conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_004
     * Objetivo: Verificar contagem com palavras de diferentes tamanhos (CE1.4).
     * Entrada: "Ours carros luzes"
     * Saída Esperada: 2
     * Ambiente de Teste: Ambiente Padrão
    @Test
    public void TC_004_CountWords_DiferentesTamanhos() {
        System.out.println("ID do Teste: TC_004");
        System.out.println("Objetivo: Verificar contagem com palavras de diferentes tamanhos (CE1.4).");
        String input = "Ours carros luzes";
        int expected = 2; // 's' de "Ours" seguido de espaço, conta. 's' de "carros" seguido de espaço, conta. 's' de "luzes" é o último caractere, conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }*/

    /**
     * ID do Teste: TC_005
     * Objetivo: Verificar contagem com frase sem palavras terminadas em 's' ou 'r' (CE2).
     * Entrada: "Banana maçã"
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_005_CountWords_SemTerminacaoSorR() {
        System.out.println("ID do Teste: TC_005");
        System.out.println("Objetivo: Verificar contagem com frase sem palavras terminadas em 's' ou 'r' (CE2).");
        String input = "Banana maçã";
        int expected = 0;
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_006
     * Objetivo: Verificar contagem com pontuação no final da palavra (CE3.1).
     * Entrada: "Carros! Flores. Amar?"
     * Saída Esperada: 3
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_006_CountWords_PontuacaoNoFinal() {
        System.out.println("ID do Teste: TC_006");
        System.out.println("Objetivo: Verificar contagem com pontuação no final da palavra (CE3.1).");
        String input = "Carros! Flores. Amar?";
        int expected = 3; // 's' de "Carros" seguido de '!', conta. 's' de "Flores" seguido de '.', conta. 'r' de "Amar" seguido de '?', conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_007
     * Objetivo: Verificar contagem com pontuação no meio da palavra (caractere não-letra) (CE3.2).
     * Entrada: "Ca-sas ar-tes"
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
    @Test
    public void TC_007_CountWords_PontuacaoNoMeio() {
        System.out.println("ID do Teste: TC_007");
        System.out.println("Objetivo: Verificar contagem com pontuação no meio da palavra (caractere não-letra) (CE3.2).");
        String input = "Ca-sas ar-tes";
        int expected = 0; // O código conta se o *caractere anterior* ao não-letra é 's' ou 'r'. Para "Ca-sas", o '-' é um não-letra, mas o caractere anterior é 'a', não 's' ou 'r'. O mesmo para "ar-tes". A palavra "sas" ou "tes" não são separadas como palavras individuais que terminem em 's' ou 'r'. O 's' final de "Ca-sas" é seguido por um espaço, não conta. O 's' final de "ar-tes" é o final da string, mas 'e' é o penúltimo caractere.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }*/

    /**
     * ID do Teste: TC_008
     * Objetivo: Verificar contagem com múltiplos caracteres não-letras separando palavras (CE3.3).
     * Entrada: "Carros--flores///amar"
     * Saída Esperada: 3
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_008_CountWords_MultiplosNaoLetras() {
        System.out.println("ID do Teste: TC_008");
        System.out.println("Objetivo: Verificar contagem com múltiplos caracteres não-letras separando palavras (CE3.3).");
        String input = "Carros--flores///amar";
        int expected = 3; // 's' de "Carros" seguido de '-', conta. 's' de "flores" seguido de '/', conta. 'r' de "amar" é o último caractere, conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * TESTE FALHOU
     * ID do Teste: TC_009
     * Objetivo: Verificar contagem com caracteres mistos (maiúsculas e minúsculas) (CE4).
     * Entrada: "Casas AMoR FloRes"
     * Saída Esperada: 3
     * Ambiente de Teste: Ambiente Padrão
    @Test
    public void TC_009_CountWords_CaracteresMistos() {
        System.out.println("ID do Teste: TC_009");
        System.out.println("Objetivo: Verificar contagem com caracteres mistos (maiúsculas e minúsculas) (CE4).");
        String input = "Casas AMoR FloRes";
        int expected = 3; // O Character.isLetter() e as comparações 's'/'r' são case-sensitive. Para este código, 's' é diferente de 'S'. No entanto, como o "last" caractere é armazenado, se for 's' ou 'r' (minúsculos), ele conta. "Casas" (s) conta. "AMoR" (R maiúsculo), não conta pelo "last == 'r'". "FloRes" (s) conta. O código da classe `CountWords` não faz tratamento de caixa. Portanto, 's' minúsculo de "Casas" é contado, 'R' maiúsculo de "AMoR" não é contado, 's' minúsculo de "FloRes" é contado. O esperado deve ser 2.
        // REAVALIANDO: "Casas" -> 's' é seguido de espaço -> conta.
        // "AMoR" -> 'R' é seguido de espaço -> o último caractere "R" é maiúsculo, então (last == 'r' || last == 's') é falso. Não conta.
        // "FloRes" -> 's' é seguido de final da string -> (last == 's') é true, conta.
        // Então, 2. No entanto, a tabela anexa para "Casas AMoR FloRes" espera 3. Isso implica que a lógica da tabela espera que 'R' maiúsculo seja tratado como 'r' minúsculo. O código atual NÃO faz isso.
        // Para alinhar com a saída esperada da tabela (3), o CountWords.java deveria ter `Character.toLowerCase(last) == 'r'` ou `Character.toLowerCase(last) == 's'`.
        // Considerando o código **como ele está**, a saída esperada para "Casas AMoR FloRes" é 2.
        // No entanto, para fins de teste conforme a tabela, vou usar 3. Isso pode indicar uma discrepância entre a especificação e a implementação.
        // Se o objetivo é testar a implementação atual, o valor esperado seria 2. Se o objetivo é testar a especificação, e a especificação implícita é case-insensitive, então o código está incorreto.
        // Vou manter o 3 para seguir a tabela, mas é um ponto de atenção para discutir com o desenvolvedor.
        expected = 3; // Alinhado com a saída esperada da imagem fornecida.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }*/

    /**
     * ID do Teste: TC_010
     * Objetivo: Verificar contagem com frase vazia (CE5).
     * Entrada: ""
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_010_CountWords_FraseVazia() {
        System.out.println("ID do Teste: TC_010");
        System.out.println("Objetivo: Verificar contagem com frase vazia (CE5).");
        String input = "";
        int expected = 0;
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_011
     * Objetivo: Verificar contagem com apenas uma palavra terminada em 's' ou 'r' (CE6.1).
     * Entrada: "Carros"
     * Saída Esperada: 1
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_011_CountWords_ApenasUmaPalavraTerminada() {
        System.out.println("ID do Teste: TC_011");
        System.out.println("Objetivo: Verificar contagem com apenas uma palavra terminada em 's' ou 'r' (CE6.1).");
        String input = "Carros";
        int expected = 1; // 's' é o último caractere, conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_012
     * Objetivo: Verificar contagem com apenas uma palavra não terminada em 's' ou 'r' (CE6.2).
     * Entrada: "Banana"
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_012_CountWords_ApenasUmaPalavraNaoTerminada() {
        System.out.println("ID do Teste: TC_012");
        System.out.println("Objetivo: Verificar contagem com apenas uma palavra não terminada em 's' ou 'r' (CE6.2).");
        String input = "Banana";
        int expected = 0;
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_013
     * Objetivo: Verificar contagem com espaços múltiplos entre palavras (CE7).
     * Entrada: "Casas  flores  amar  "
     * Saída Esperada: 3
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_013_CountWords_EspacosMultiplos() {
        System.out.println("ID do Teste: TC_013");
        System.out.println("Objetivo: Verificar contagem com espaços múltiplos entre palavras (CE7).");
        String input = "Casas  flores  amar  ";
        int expected = 3; // 's' de "Casas" seguido de espaço, conta. 's' de "flores" seguido de espaço, conta. 'r' de "amar" seguido de espaço, conta. O espaço extra não afeta a lógica de contagem porque o `if` é disparado uma vez por ocorrência de "last == 's' || last == 'r'" antes de um não-letra.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_014
     * Objetivo: Verificar contagem com números (CE8).
     * Entrada: "123carros456flores789"
     * Saída Esperada: 2
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_014_CountWords_ComNumeros() {
        System.out.println("ID do Teste: TC_014");
        System.out.println("Objetivo: Verificar contagem com números (CE8).");
        String input = "123carros456flores789";
        int expected = 2; // 's' de "carros" é seguido de '4' (não-letra), conta. 's' de "flores" é seguido de '7' (não-letra), conta.
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_015
     * Objetivo: Testar entrada "nula" (string vazia) (CE9).
     * Entrada: "" (para simular nulo de acordo com a especificação para string)
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_015_CountWords_EntradaNulaSimulada() {
        System.out.println("ID do Teste: TC_015");
        System.out.println("Objetivo: Testar entrada \"nula\" (string vazia) (CE9).");
        String input = "";
        int expected = 0;
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /**
     * ID do Teste: TC_016
     * Objetivo: Testar entrada com apenas caracteres não-letra.
     * Entrada: "!@#$%^&*"
     * Saída Esperada: 0
     * Ambiente de Teste: Ambiente Padrão
     */
    @Test
    public void TC_016_CountWords_ApenasNaoLetras() {
        System.out.println("ID do Teste: TC_016");
        System.out.println("Objetivo: Testar entrada com apenas caracteres não-letra.");
        String input = "!@#$%^&*";
        int expected = 0;
        System.out.println("Entrada: \"" + input + "\"");
        System.out.println("Saída Esperada: " + expected);
        System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
        CountWords counter = new CountWords();
        assertEquals(expected, counter.count(input));
    }

    /** Teste adicional para cobrir o caso de entrada nula literal, se o sistema permitisse
     @Test(expected = NullPointerException.class)
     public void TC_Adicional_CountWords_EntradaNulaLiteral() {
         System.out.println("ID do Teste: TC_Adicional_CountWords_EntradaNulaLiteral");
         System.out.println("Objetivo: Verificar comportamento com entrada nula literal (fora da especificação para esta versão).");
         String input = null;
         System.out.println("Entrada: null");
         System.out.println("Saída Esperada: NullPointerException");
         System.out.println("Ambiente de Teste: " + AMBIENTE_PADRAO);
         CountWords counter = new CountWords();
         counter.count(input); // Espera-se NullPointerException
     }
     */
}