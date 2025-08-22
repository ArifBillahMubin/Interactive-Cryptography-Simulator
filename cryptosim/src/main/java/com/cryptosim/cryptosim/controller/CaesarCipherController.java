package com.cryptosim.cryptosim.controller;

import com.cryptosim.cryptosim.service.CaesarCipherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/caesar")
@CrossOrigin(origins = "*")
public class CaesarCipherController {

    @Autowired
    private CaesarCipherService service;

    @PostMapping("/encrypt")
    public Map<String, String> encrypt(@RequestBody Map<String, String> request) {
        String plaintext = request.get("text");
        int shift = Integer.parseInt(request.get("shift"));
        return Map.of("result", service.encrypt(plaintext, shift));
    }

    @PostMapping("/decrypt")
    public Map<String, String> decrypt(@RequestBody Map<String, String> request) {
        String ciphertext = request.get("text");
        int shift = Integer.parseInt(request.get("shift"));
        return Map.of("result", service.decrypt(ciphertext, shift));
    }
}

