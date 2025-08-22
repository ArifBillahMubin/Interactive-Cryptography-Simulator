package com.cryptosim.cryptosim.service;

import org.springframework.stereotype.Service;
import java.math.BigInteger;

@Service
public class RSAService {

    private BigInteger n, e, d, phi;

    // Generate Public Key from d
    public String generatePublic(int p, int q, int dInput) {
        n = BigInteger.valueOf(p).multiply(BigInteger.valueOf(q));
        phi = BigInteger.valueOf(p - 1).multiply(BigInteger.valueOf(q - 1));

        d = BigInteger.valueOf(dInput);
        e = d.modInverse(phi);

        return "Public Key (e,n): (" + e + "," + n + ")";
    }

    // Generate Private Key from e
    public String generatePrivate(int p, int q, int eInput) {
        n = BigInteger.valueOf(p).multiply(BigInteger.valueOf(q));
        phi = BigInteger.valueOf(p - 1).multiply(BigInteger.valueOf(q - 1));

        e = BigInteger.valueOf(eInput);
        d = e.modInverse(phi);

        return "Private Key (d,n): (" + d + "," + n + ")";
    }
}
