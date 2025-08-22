package com.cryptosim.cryptosim.service;
import org.springframework.stereotype.Service;

@Service
public class MultiplicativeCipherService {

    public String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char)(((c - 'A') * key % 26) + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char)(((c - 'a') * key % 26) + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, int key) {
        int inverse = modInverse(key, 26);
        if (inverse == -1) return "Invalid Key (No Multiplicative Inverse)";

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char)(((c - 'A') * inverse % 26 + 26) % 26 + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char)(((c - 'a') * inverse % 26 + 26) % 26 + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    private int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1)
                return x;
        }
        return -1; // No inverse exists
    }
}

