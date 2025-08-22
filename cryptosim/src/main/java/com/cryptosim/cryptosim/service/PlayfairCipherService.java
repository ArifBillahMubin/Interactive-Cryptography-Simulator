package com.cryptosim.cryptosim.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PlayfairCipherService {

    private char[][] generateMatrix(String key) {
        key = key.toUpperCase().replaceAll("[^A-Z]", "").replace("J", "I");
        LinkedHashSet<Character> unique = new LinkedHashSet<>();
        for (char c : key.toCharArray()) unique.add(c);
        for (char c = 'A'; c <= 'Z'; c++) if (c != 'J') unique.add(c);

        char[][] matrix = new char[5][5];
        Iterator<Character> it = unique.iterator();
        for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) matrix[i][j] = it.next();
        return matrix;
    }

    private int[] findPosition(char[][] matrix, char c) {
        if (c == 'J') c = 'I';
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                if (matrix[i][j] == c) return new int[]{i, j};
        return null;
    }

    public String encrypt(String text, String key) {
        char[][] matrix = generateMatrix(key);
        List<String> digraphs = prepareText(text);
        StringBuilder result = new StringBuilder();

        for (String pair : digraphs) {
            int[] pos1 = findPosition(matrix, pair.charAt(0));
            int[] pos2 = findPosition(matrix, pair.charAt(1));

            if (pos1[0] == pos2[0]) {
                result.append(matrix[pos1[0]][(pos1[1] + 1) % 5]);
                result.append(matrix[pos2[0]][(pos2[1] + 1) % 5]);
            } else if (pos1[1] == pos2[1]) {
                result.append(matrix[(pos1[0] + 1) % 5][pos1[1]]);
                result.append(matrix[(pos2[0] + 1) % 5][pos2[1]]);
            } else {
                result.append(matrix[pos1[0]][pos2[1]]);
                result.append(matrix[pos2[0]][pos1[1]]);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, String key) {
        char[][] matrix = generateMatrix(key);
        List<String> digraphs = new ArrayList<>();
        for (int i = 0; i < text.length(); i += 2) digraphs.add(text.substring(i, i + 2));
        StringBuilder result = new StringBuilder();

        for (String pair : digraphs) {
            int[] pos1 = findPosition(matrix, pair.charAt(0));
            int[] pos2 = findPosition(matrix, pair.charAt(1));

            if (pos1[0] == pos2[0]) {
                result.append(matrix[pos1[0]][(pos1[1] + 4) % 5]);
                result.append(matrix[pos2[0]][(pos2[1] + 4) % 5]);
            } else if (pos1[1] == pos2[1]) {
                result.append(matrix[(pos1[0] + 4) % 5][pos1[1]]);
                result.append(matrix[(pos2[0] + 4) % 5][pos2[1]]);
            } else {
                result.append(matrix[pos1[0]][pos2[1]]);
                result.append(matrix[pos2[0]][pos1[1]]);
            }
        }
        return result.toString();
    }

    private List<String> prepareText(String text) {
        text = text.toUpperCase().replaceAll("[^A-Z]", "").replace("J", "I");
        List<String> digraphs = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char first = text.charAt(i);
            char second = (i + 1 < text.length()) ? text.charAt(i + 1) : 'X';

            if (first == second) {
                digraphs.add("" + first + 'X');
            } else {
                digraphs.add("" + first + second);
                i++;
            }
        }
        if (digraphs.get(digraphs.size() - 1).length() == 1)
            digraphs.set(digraphs.size() - 1, digraphs.get(digraphs.size() - 1) + 'X');

        return digraphs;
    }
}
