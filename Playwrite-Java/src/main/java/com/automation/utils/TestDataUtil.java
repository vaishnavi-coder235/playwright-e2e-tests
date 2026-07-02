package com.automation.utils;

import com.github.javafaker.Faker;
import java.util.UUID;

/**
 * Test Data Utility - generates test data
 */
public class TestDataUtil {
    private static final Faker faker = new Faker();

    /**
     * Generate random email
     */
    public static String generateEmail() {
        return faker.internet().emailAddress();
    }

    /**
     * Generate random username
     */
    public static String generateUsername() {
        return faker.name().username();
    }

    /**
     * Generate random password
     */
    public static String generatePassword() {
        return faker.internet().password(12, 20, true, true, true);
    }

    /**
     * Generate random phone number
     */
    public static String generatePhoneNumber() {
        return faker.phoneNumber().cellPhone();
    }

    /**
     * Generate random first name
     */
    public static String generateFirstName() {
        return faker.name().firstName();
    }

    /**
     * Generate random last name
     */
    public static String generateLastName() {
        return faker.name().lastName();
    }

    /**
     * Generate random company name
     */
    public static String generateCompanyName() {
        return faker.company().name();
    }

    /**
     * Generate random address
     */
    public static String generateAddress() {
        return faker.address().fullAddress();
    }

    /**
     * Generate UUID
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * Generate random number
     */
    public static int generateRandomNumber(int min, int max) {
        return faker.number().numberBetween(min, max);
    }

    /**
     * Generate random string
     */
    public static String generateRandomString(int length) {
        return faker.letterify("?" + "?".repeat(length - 1));
    }

    /**
     * Generate test user object
     */
    public static TestUser generateTestUser() {
        return TestUser.builder()
            .username(generateUsername())
            .email(generateEmail())
            .password(generatePassword())
            .firstName(generateFirstName())
            .lastName(generateLastName())
            .phone(generatePhoneNumber())
            .build();
    }
}

