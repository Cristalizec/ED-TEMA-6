package com.amilcarsystems.hashsecurity.entity;

import java.security.MessageDigest;

public class PasswordHash {

    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b)); // hex
            }
            return sb.toString();

        } catch (Exception e) {
            return null;
        }
    }
}
