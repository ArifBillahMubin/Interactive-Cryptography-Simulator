package com.cryptosim.cryptosim.controller;

import com.cryptosim.cryptosim.service.RSAService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/rsa")
@CrossOrigin("*")
public class RSAController {

    @Autowired
    private RSAService rsaService;

    @PostMapping("/generate/public")
    public String generatePublic(@RequestBody Map<String, String> body) {
        int p = Integer.parseInt(body.get("p"));
        int q = Integer.parseInt(body.get("q"));
        int d = Integer.parseInt(body.get("d"));
        return rsaService.generatePublic(p, q, d);
    }

    @PostMapping("/generate/private")
    public String generatePrivate(@RequestBody Map<String, String> body) {
        int p = Integer.parseInt(body.get("p"));
        int q = Integer.parseInt(body.get("q"));
        int e = Integer.parseInt(body.get("e"));
        return rsaService.generatePrivate(p, q, e);
    }
}

