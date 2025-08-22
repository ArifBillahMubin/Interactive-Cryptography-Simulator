package com.cryptosim.cryptosim.controller;

import com.cryptosim.cryptosim.service.MultiplicativeCipherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/multiplicative")
@CrossOrigin(origins = "*")
public class MultiplicativeCipherController {

    @Autowired
    private MultiplicativeCipherService service;

    @PostMapping("/encrypt")
    public Map<String, String> encrypt(@RequestBody Map<String, String> request) {
        String plaintext = request.get("text");
        int key = Integer.parseInt(request.get("key"));
        return Map.of("result", service.encrypt(plaintext, key));
    }

    @PostMapping("/decrypt")
    public Map<String, String> decrypt(@RequestBody Map<String, String> request) {
        String ciphertext = request.get("text");
        int key = Integer.parseInt(request.get("key"));
        return Map.of("result", service.decrypt(ciphertext, key));
    }
}

