package com.cryptosim.cryptosim.controller;

import com.cryptosim.cryptosim.service.AutokeyCipherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/autokey")
@CrossOrigin(origins = "*")
public class AutokeyCipherController {

    @Autowired
    private AutokeyCipherService service;

    @PostMapping("/encrypt")
    public Map<String, String> encrypt(@RequestBody Map<String, String> request) {
        String plaintext = request.get("text");
        String key = request.get("key");
        return Map.of("result", service.encrypt(plaintext, key));
    }

    @PostMapping("/decrypt")
    public Map<String, String> decrypt(@RequestBody Map<String, String> request) {
        String ciphertext = request.get("text");
        String key = request.get("key");
        return Map.of("result", service.decrypt(ciphertext, key));
    }
}
