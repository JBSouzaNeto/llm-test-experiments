package br.edu.ufersa.examples.poker;
/*
 * script: https://g.co/gemini/share/b9ee4cc003ed
 * automatizado: https://g.co/gemini/share/de39a15e4937
 */

import org.junit.Test;
import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PlanningPokerTestParticionamento {
        private PlanningPoker planningPoker = new PlanningPoker();


        // --- Casos de Teste Válidos ---

        /**
         * ID do Teste: TP_PP_001
         * Objetivo: Verificar se o método retorna corretamente os desenvolvedores com as estimativas mais baixas e mais altas em uma lista com múltiplas estimativas únicas.
         * Entrada: [{"name": "Alice", "estimate": 5}, {"name": "Bob", "estimate": 8}, {"name": "Charlie", "estimate": 3}, {"name": "David", "estimate": 13}]
         * Saída Esperada: ["Charlie", "David"]
         */
        @Test
        public void testMultipleUniqueEstimates() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("Alice", 5),
                    new Estimate("Bob", 8),
                    new Estimate("Charlie", 3),
                    new Estimate("David", 13)
            );
            List<String> expectedOutput = Arrays.asList("Charlie", "David");
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_001: Múltiplas Estimativas Únicas", expectedOutput, actualOutput);
        }

        /**
         * ID do Teste: TP_PP_002
         * Objetivo: Verificar se o método retorna corretamente os desenvolvedores com as estimativas mais baixas e mais altas em uma lista com exatamente duas estimativas únicas.
         * Entrada: [{"name": "Eve", "estimate": 1}, {"name": "Frank", "estimate": 20}]
         * Saída Esperada: ["Eve", "Frank"]
         */
        @Test
        public void testTwoUniqueEstimates() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("Eve", 1),
                    new Estimate("Frank", 20)
            );
            List<String> expectedOutput = Arrays.asList("Eve", "Frank");
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_002: Duas Estimativas Únicas", expectedOutput, actualOutput);
        }

        /**
         * ID do Teste: TP_PP_003
         * Objetivo: Verificar se o método retorna corretamente os desenvolvedores com as estimativas mais baixas e mais altas quando há estimativas repetidas, mas os extremos são únicos.
         * Entrada: [{"name": "Grace", "estimate": 8}, {"name": "Heidi", "estimate": 5}, {"name": "Ivan", "estimate": 8}, {"name": "Judy", "estimate": 3}]
         * Saída Esperada: ["Judy", "Grace"]
         */
        @Test
        public void testRepeatedEstimatesUniqueExtremes() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("Grace", 8),
                    new Estimate("Heidi", 5),
                    new Estimate("Ivan", 8),
                    new Estimate("Judy", 3)
            );
            List<String> expectedOutput = Arrays.asList("Judy", "Grace");
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_003: Estimativas Repetidas (Extremos Únicos)", expectedOutput, actualOutput);
        }

        /**
         * ID do Teste: TP_PP_004
         * Objetivo: Verificar se o método retorna corretamente os desenvolvedores com as estimativas mais baixas e mais altas quando todas as estimativas são iguais.
         * Entrada: [{"name": "Liam", "estimate": 5}, {"name": "Mia", "estimate": 5}, {"name": "Noah", "estimate": 5}]
         * Saída Esperada: ["Liam", "Noah"] (ou qualquer par de nomes válidos se a ordem não importar,
         * assumindo os nomes do primeiro e último da lista para este cenário)
         */
        @Test
        public void testAllEstimatesEqual() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("Liam", 5),
                    new Estimate("Mia", 5),
                    new Estimate("Noah", 5)
            );
            // A saída esperada aqui é uma interpretação, já que "mais baixas e mais altas"
            // para estimativas iguais pode ser ambíguo. Optamos por retornar o primeiro
            // e o último nome da lista, pois todos têm a mesma estimativa.
            List<String> expectedOutput = Arrays.asList("Liam", "Noah");
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_004: Todas as Estimativas Iguais", expectedOutput, actualOutput);
        }

        // --- Casos de Teste Inválidos ---

        /**
         * ID do Teste: TP_PP_005
         * Objetivo: Verificar o comportamento do método quando uma lista vazia é fornecida.
         * Entrada: []
         * Saída Esperada: Lançar uma exceção ou retornar uma lista vazia, dependendo da especificação.
         * Para este exemplo, esperamos uma lista vazia.
         */
        @Test
        public void testEmptyList() {
            List<Estimate> estimates = Collections.emptyList();
            List<String> expectedOutput = Collections.emptyList(); // Ou espera-se uma exceção
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_005: Lista Vazia", expectedOutput, actualOutput);
        }

        /**
         * ID do Teste: TP_PP_006
         * Objetivo: Verificar o comportamento do método quando uma lista com apenas uma estimativa é fornecida.
         * Entrada: [{"name": "Olivia", "estimate": 10}]
         * Saída Esperada: Lançar uma exceção ou retornar uma lista vazia, dependendo da especificação.
         * Para este exemplo, esperamos uma lista vazia.
         */
        @Test
        public void testSingleEstimateList() {
            List<Estimate> estimates = Collections.singletonList(new Estimate("Olivia", 10));
            List<String> expectedOutput = Collections.emptyList(); // Ou espera-se uma exceção
            List<String> actualOutput = planningPoker.identifyExtremes(estimates);
            assertEquals("TP_PP_006: Lista com Uma Estimativa", expectedOutput, actualOutput);
        }

        /**
         * ID do Teste: TP_PP_007
         * Objetivo: Verificar se o método lida corretamente com estimativas não numéricas.
         * (Neste exemplo, assumimos que a estimativa é int, então esta classe de equivalência
         * seria mais relevante se a entrada fosse String ou Object e houvesse conversão).
         * Como a classe Estimate usa 'int', vamos simular com uma entrada inválida
         * que, na prática, seria pega em um nível anterior (parsing).
         * Para este caso, vamos testar o que acontece se a "estimativa" for um valor que
         * causaria um erro lógico, se não for estritamente um problema de tipo.
         * Ou, se a entrada viesse como String, o teste abaixo simularia a falha de parsing.
         *
         * Nota: Como o campo 'estimate' em `Estimate` é `int`, uma "estimativa não numérica"
         * não pode ser diretamente passada. Este teste ilustra como você lidaria com isso se
         * a entrada viesse de uma fonte externa (ex: JSON) e precisasse ser validada antes de
         * criar o objeto `Estimate`. Para fins deste teste, vamos focar em como
         * a *conversão* falharia se a entrada original não fosse numérica.
         *
         * Para o escopo deste teste, onde `Estimate` já espera um `int`,
         * este caso de teste não se aplica diretamente ao método `identifyExtremes`
         * a menos que ele execute validação adicional de estimativas (ex: > 0).
         * Se a entrada fosse `Map<String, Object>`, poderíamos ter este cenário.
         * Para simular, vamos usar uma lista onde a estimativa é "inválida" dentro do domínio.
         * No entanto, a especificação fala em "não numérica", o que seria um erro de tipo.
         *
         * A maneira mais correta de testar isso é esperar que a conversão falhe *antes* de
         * o método `identifyExtremes` ser chamado, ou que `identifyExtremes` lance
         * uma exceção de argumento inválido se receber um `Estimate` com um valor
         * numérico inválido (ex: negativo se estimativas forem sempre positivas).
         *
         * Para este teste, vou assumir que o sistema upstream falharia antes de chegar aqui,
         * ou que o método `identifyExtremes` deve lançar uma exceção se a entrada for
         * conceitualmente "não numérica" (ex: Integer.MIN_VALUE como um flag de erro).
         * Como não há indicação clara, vou fazer um teste que, se o método for robusto,
         * talvez lance uma exceção para um valor irreal, ou simplesmente ignore.
         *
         * Como o campo é int, não podemos passar diretamente "abc".
         * Se a estimativa não numérica for um erro de parsing anterior, o teste seria assim:
         */
        @Test(expected = NumberFormatException.class) // Isso é para testar a conversão *antes*
        public void testNonNumericEstimates_ParsingError() {
            // Isso simula o ponto onde uma String "abc" seria convertida para int.
            // O método identifyExtremes espera uma lista de Estimate com 'int'
            // então, essa validação ocorreria fora do escopo do método, geralmente.
            // Para simular, se a sua aplicação fosse ler de um JSON:
            // ObjectMapper mapper = new ObjectMapper();
            // String json = "[{\"name\": \"Peter\", \"estimate\": \"abc\"}]";
            // mapper.readValue(json, new TypeReference<List<Estimate>>(){});
            // Este teste específico é mais sobre a validação de entrada antes de formar o DTO.
            // Para fins deste teste, dado que o `estimate` é `int`, não podemos injetar "não numérico".
            // Vamos pular este teste específico ou adaptar para uma validação de domínio,
            // ex: estimativas negativas se não permitidas.

            // Se a lógica do PlanningPoker.identifyExtremes devesse lidar com valores
            // que, embora numericamente válidos para 'int', são conceitualmente "não numéricos"
            // (ex: -1, 0, se o domínio for 1-20), então este teste seria diferente.
            // Dado o contexto original, parece se referir a tipos de dados.
            fail("TP_PP_007: Este teste seria para a camada de parsing/validação de entrada, não para identifyExtremes diretamente com 'int'.");
        }

        /**
         * ID do Teste: TP_PP_008
         * Objetivo: Verificar se o método lida corretamente com nomes de desenvolvedores nulos.
         * Entrada: [{"name": null, "estimate": 8}, {"name": "Quinn", "estimate": 13}]
         * Saída Esperada: Lançar uma exceção (IllegalArgumentException, NullPointerException)
         */
        @Test(expected = IllegalArgumentException.class)
        public void testNullDeveloperName() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate(null, 8),
                    new Estimate("Quinn", 13)
            );
            planningPoker.identifyExtremes(estimates);
        }

        /**
         * ID do Teste: TP_PP_009
         * Objetivo: Verificar se o método lida corretamente com nomes de desenvolvedores vazios.
         * Entrada: [{"name": "", "estimate": 8}, {"name": "Ryan", "estimate": 13}]
         * Saída Esperada: Lançar uma exceção (IllegalArgumentException)
         */
        @Test(expected = IllegalArgumentException.class)
        public void testEmptyDeveloperName() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("", 8),
                    new Estimate("Ryan", 13)
            );
            planningPoker.identifyExtremes(estimates);
        }

        /**
         * ID do Teste: TP_PP_010
         * Objetivo: Verificar se o método lida corretamente com nomes de desenvolvedores com espaços em branco.
         * Entrada: [{"name": "   ", "estimate": 8}, {"name": "Sophia", "estimate": 13}]
         * Saída Esperada: Lançar uma exceção (IllegalArgumentException)
         */
        @Test(expected = IllegalArgumentException.class)
        public void testBlankDeveloperName() {
            List<Estimate> estimates = Arrays.asList(
                    new Estimate("   ", 8),
                    new Estimate("Sophia", 13)
            );
            planningPoker.identifyExtremes(estimates);
        }
}
