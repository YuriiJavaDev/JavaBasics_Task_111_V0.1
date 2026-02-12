# AI Assistant Greeting (JavaBasics_Task_111_V0.1)

## 📖 Description
This project implements the core logic for an intelligent assistant's personalized greeting feature. It focuses on the effective use of return values to transfer processed data between architectural layers, allowing for flexible message handling.

## 📋 Requirements Compliance
**Develop a personalized greeting function that returns a formatted String.**

**Requirements:**
- Create a `generateGreetingMessage` method that accepts a `String recipientName`.
- The method must **return** a formatted string: "Hi, <name>!".
- Implement a multi-package architecture: `runner`, `init`, `format`, `print`.
- Test the system in the `main` block with the name "Alice".

## 🚀 Architectural Stack
- **Layered Architecture**: Decoupling the data source, formatting logic, and output delivery.
- **Value Return Pattern**: Using the `return` keyword to pass state between static methods across different packages.

## 🏗️ Implementation Details
- **String Formatting**: Utilizing Java's string concatenation to merge static templates with dynamic user input.
- **Process Flow**: The `SolutionApp` class triggers the `GreetingInitializer`, which coordinates the data exchange between the `GreetingFormatter` and `ConsolePrinter`.

## 📋 Expected result
```text
Hi, Alice!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    ├── runner/
                    │    └── SolutionApp.java          # Application Runner
                    ├── init/
                    │    └── GreetingInitializer.java # Process Manager
                    ├── format/
                    │    └── GreetingFormatter.java   # Formatting Logic
                    └── print/
                         └── ConsolePrinter.java      # Output Handler

Code
```java
package com.yurii.pavlenko.format;

public class GreetingFormatter {
    public static String generateGreetingMessage(String recipientName) {
        return "Hi, " + recipientName + "!";
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
