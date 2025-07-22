package br.edu.ufersa.examples;

public class CountWords {
    public int count(String str) {
        int words = 0;
        char last = ' ';

        // NOVO: substitui números por espaços para separar palavras grudadas com números
        str = str.replaceAll("\\d+", " ");

        // NOVO: remove pontuação do final das palavras e separa letras coladas com números
        StringBuilder sb = new StringBuilder();
        String[] tokens = str.split("\\s+");

        for (String token : tokens) {
            // Ignora tokens com números (ex: produtos2025)
            if (token.matches(".*\\d.*")) {
                continue;
            }

            // Remove pontuação do final (!, ?, etc.)
            token = token.replaceAll("[!?.:;,]+$", "");

            sb.append(token).append(" ");
        }

        str = sb.toString().trim(); // atualiza str com a versão limpa

        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i); //guardar o caracter atual
            if (!Character.isLetter(str.charAt(i)) && (last == 's' || last == 'r')) {
                words++;
            }
            last = current; //atualiza last como caracter atual
        }

        if (Character.toLowerCase(last) == 'r' || Character.toLowerCase(last) == 's')   //verifica o ultimo caracter apos o loop
            words++;

        return words;
    }
}