package com.serenity.util;

import com.serenity.exception.RegistrationException;

import java.util.regex.Pattern;

public class ValidationUtil {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    // Sri Lankan phone number format: e.g. 0771234567 or +94771234567
    private static final String PHONE_REGEX = "^(?:\\+94|0)[7][0-9]{8}$";
    private static final Pattern PHONE_PATTERN = Pattern.compile(PHONE_REGEX);

    public static void validateEmail(String email) {
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new RegistrationException("Invalid email format.");
        }
    }

    public static void validatePhone(String phone) {
        if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
            throw new RegistrationException("Invalid Sri Lankan phone number format.");
        }
    }

    public static void validateRequired(String field, String fieldName) {
        if (field == null || field.trim().isEmpty()) {
            throw new RegistrationException(fieldName + " is required.");
        }
    }
}
