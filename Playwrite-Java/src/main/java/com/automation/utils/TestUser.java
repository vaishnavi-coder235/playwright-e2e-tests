package com.automation.utils;

import lombok.Builder;
import lombok.Data;

/**
 * Test User - model for test user data
 */
@Data
@Builder
public class TestUser {
    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private String city;
    private String zipCode;
    private String country;
}

