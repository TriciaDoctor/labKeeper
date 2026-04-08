package com.lab.keeper;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BcryptTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String raw = "admin123";
        String encoded = encoder.encode(raw);
        System.out.println("=== BCrypt Result ===");
        System.out.println("Raw: " + raw);
        System.out.println("Encoded: " + encoded);
        System.out.println("Matches: " + encoder.matches(raw, encoded));
    }
}
