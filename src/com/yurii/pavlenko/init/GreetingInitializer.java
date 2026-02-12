package com.yurii.pavlenko.init;

import com.yurii.pavlenko.format.GreetingFormatter;
import com.yurii.pavlenko.print.ConsolePrinter;

/**
 * GreetingInitializer: Handles data setup and workflow.
 */
public class GreetingInitializer {
    public static void startGreetingSession() {
        // Calling the method with the name "Alice"
        String greeting = GreetingFormatter.generateGreetingMessage("Alice");

        // Display the returned string
        ConsolePrinter.print(greeting);
    }
}