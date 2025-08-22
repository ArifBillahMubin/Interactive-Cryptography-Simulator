package com.cryptosim.cryptosim.service;

import org.springframework.stereotype.Service;

@Service
public class AffineCipherService {

    public String encrypt(String text, int a, int b) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char)(((a * (c - 'A') + b) % 26) + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char)(((a * (c - 'a') + b) % 26) + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public String decrypt(String text, int a, int b) {
        int a_inv = modInverse(a, 26);
        if (a_inv == -1) return "Invalid 'a' (No Inverse Exists)";

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                result.append((char)((((c - 'A' - b + 26) * a_inv) % 26) + 'A'));
            } else if (Character.isLowerCase(c)) {
                result.append((char)((((c - 'a' - b + 26) * a_inv) % 26) + 'a'));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    private int modInverse(int a, int m) {
        a = a % m;
        for (int x = 1; x < m; x++) {
            if ((a * x) % m == 1) return x;
        }
        return -1; // No inverse exists
    }
}
