package com.cryptosim.cryptosim.controller;

import com.cryptosim.cryptosim.service.AffineCipherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/affine")
@CrossOrigin(origins = "*")
public class AffineCipherController {

    @Autowired
    private AffineCipherService service;

    @PostMapping("/encrypt")
    public Map<String, String> encrypt(@RequestBody Map<String, String> request) {
        String plaintext = request.get("text");
        int a = Integer.parseInt(request.get("a"));
        int b = Integer.parseInt(request.get("b"));
        return Map.of("result", service.encrypt(plaintext, a, b));
    }

    @PostMapping("/decrypt")
    public Map<String, String> decrypt(@RequestBody Map<String, String> request) {
        String ciphertext = request.get("text");
        int a = Integer.parseInt(request.get("a"));
        int b = Integer.parseInt(request.get("b"));
        return Map.of("result", service.decrypt(ciphertext, a, b));
    }
}
