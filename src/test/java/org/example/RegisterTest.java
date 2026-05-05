package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterTest {

    Register register;

    @BeforeEach
    void setUp() {
        register = new Register();
    }

    @AfterEach
    void tearDown() {
        register = null;
    }

    @Test
    void validInputTest() {
        assertTrue(register.register("ahmet", "ahmet@gmail.com", "123456"));
    }

    @Test
    void emptyUsernameTest() {
        assertFalse(register.register("", "ahmet@gmail.com", "123456"));
    }

    @Test
    void nullUsernameTest() {
        assertFalse(register.register(null, "ahmet@gmail.com", "123456"));
    }

    @Test
    void usernameOnlySpacesTest() {
        assertFalse(register.register("   ", "ahmet@gmail.com", "123456"));
    }

    @Test
    void usernameTooShortTest() {
        assertFalse(register.register("ab", "ahmet@gmail.com", "123456"));
    }

    @Test
    void usernameBoundaryMinLengthTest() {
        assertTrue(register.register("abc", "ahmet@gmail.com", "123456"));
    }

    @Test
    void usernameTooLongTest() {
        assertFalse(register.register("abcdefghijklmnopqrstu", "ahmet@gmail.com", "123456"));
    }

    @Test
    void emptyEmailTest() {
        assertFalse(register.register("ahmet", "", "123456"));
    }

    @Test
    void nullEmailTest() {
        assertFalse(register.register("ahmet", null, "123456"));
    }

    @Test
    void invalidEmailWithoutAtTest() {
        assertFalse(register.register("ahmet", "ahmetgmail.com", "123456"));
    }

    @Test
    void invalidEmailWithoutDotTest() {
        assertFalse(register.register("ahmet", "ahmet@gmailcom", "123456"));
    }

    @Test
    void passwordTooShortTest() {
        assertFalse(register.register("ahmet", "ahmet@gmail.com", "12345"));
    }

    @Test
    void passwordBoundaryMinLengthTest() {
        assertTrue(register.register("ahmet", "ahmet@gmail.com", "123456"));
    }

    @Test
    void nullPasswordTest() {
        assertFalse(register.register("ahmet", "ahmet@gmail.com", null));
    }

    @Test
    void passwordTooLongTest() {
        assertFalse(register.register("ahmet", "ahmet@gmail.com", "123456789012345678901"));
    }
}