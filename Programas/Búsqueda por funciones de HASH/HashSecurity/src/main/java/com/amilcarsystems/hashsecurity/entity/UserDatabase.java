package com.amilcarsystems.hashsecurity.entity;

import java.util.HashMap;

public class UserDatabase {

    private HashMap<String, String> users = new HashMap<>();

    public void register(String username, String hashedPassword) {
        users.put(username, hashedPassword);
    }

    public boolean login(String username, String password) {
        if (!users.containsKey(username)) return false;

        String storedHash = users.get(username);
        String enteredHash = PasswordHash.hash(password);

        return storedHash.equals(enteredHash);
    }

    public HashMap<String, String> getAll() {
        return users;
    }
}
