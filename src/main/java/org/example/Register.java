package org.example;

public class Register {

    public boolean register(String username, String email, String password) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        if (username.length() < 3 || username.length() > 20) {
            return false;
        }

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        if (!email.contains("@") || !email.contains(".")) {
            return false;
        }

        if (email.length() > 50) {
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        if (password.length() < 6 || password.length() > 20) {
            return false;
        }

        return true;
    }
}