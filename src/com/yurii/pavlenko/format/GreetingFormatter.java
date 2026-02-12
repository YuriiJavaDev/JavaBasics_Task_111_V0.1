package com.yurii.pavlenko.format;

/**
 * GreetingFormatter: Responsible for string manipulation and formatting.
 */
public class GreetingFormatter {
    /**
     * Generates a personalized greeting message.
     * @param recipientName The name of the user.
     * @return A complete greeting string.
     */
    public static String generateGreetingMessage(String recipientName) {
        // Return a ready-to-use string using concatenation
        return "Hi, " + recipientName + "!";
    }
}