package br.edu.ufersa.examples;

public class CountWords {
    public int count(String str) {
        int words = 0;
        char last = ' ';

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
            if (!Character.isLetter(str.charAt(i)) && (last == 's' || last == 'r')) {
                words++;
            }
            last = str.charAt(i);
        }

        if (last == 'r' || last == 's')
            words++;

        return words;
    }
}