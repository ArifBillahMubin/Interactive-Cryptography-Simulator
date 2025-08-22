package com.cryptosim.cryptosim.service;

import org.springframework.stereotype.Service;

@Service
public class CaesarCipherService {

    public String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        shift = shift % 26;

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char) ((c - 'A' + shift + 26) % 26 + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char) ((c - 'a' + shift + 26) % 26 + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, int shift) {
        return encrypt(text, -shift);  // Just reverse shift for decryption
    }
}

