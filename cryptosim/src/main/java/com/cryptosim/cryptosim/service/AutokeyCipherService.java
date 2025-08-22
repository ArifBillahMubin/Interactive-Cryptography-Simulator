package com.cryptosim.cryptosim.service;

import org.springframework.stereotype.Service;

@Service
public class AutokeyCipherService {

    public String encrypt(String text, String keyStr) {
        StringBuilder result = new StringBuilder();
        int key = Integer.parseInt(keyStr);
        text = text.toUpperCase();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int p = c - 'A';
                int k = (i == 0) ? key : (text.charAt(i - 1) - 'A'); // Use plaintext
                char encryptedChar = (char) (((p + k) % 26) + 'A');
                result.append(encryptedChar);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, String keyStr) {
        StringBuilder result = new StringBuilder();
        int key = Integer.parseInt(keyStr);
        text = text.toUpperCase();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                int cVal = c - 'A';
                int kVal = (i == 0) ? key : (result.charAt(i - 1) - 'A'); 
                char decryptedChar = (char) (((cVal - kVal + 26) % 26) + 'A');
                result.append(decryptedChar);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}

