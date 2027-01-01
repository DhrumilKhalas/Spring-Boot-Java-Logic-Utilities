# Java Logic Utilities with Spring Boot

A **Spring Boot MVC** web app that runs **7 classic Java programming exercises** in the browser. Each utility has its own form on the home page, its own controller and a **Thymeleaf** result page, with **JavaScript validation** before submitting.

## Utilities

| Utility | Endpoint | What it does |
|---|---|---|
| Palindrome check | `/processPalindrome` | Reverses the string with `StringBuilder` and compares it case-insensitively |
| Factorial | `/processFactorial` | Calculates n! with a recursive method |
| URL encoding | `/processUrlEncoding` | Replaces every space with `%20` |
| Substring check | `/checkSubstring` | Checks whether the second string appears inside the first |
| Unique characters | `/checkUniqueCharacters` | Checks for repeated characters in one pass, using a 128-slot boolean array (one per ASCII character) |
| Matrix transpose | `/processMatrixTranspose` | Parses a matrix typed as rows of space-separated values and swaps its rows and columns |
| GRASP principles | `/showGRASPExplanation` | Explains 6 object-oriented design principles: Creator, Information Expert, High Cohesion, Polymorphism, Pure Fabrication and Indirection |

## How it works

- Each utility is a separate `@Controller` class with a `@GetMapping` endpoint that reads the input with `@RequestParam`, runs the logic in a private method and passes the result to its Thymeleaf template through the `Model`.
- `validation.js` checks each form before it is submitted, for example that fields aren't empty and that the factorial input is a positive number.

## Tech stack

Java 17, Spring Boot, Spring Web (MVC), Thymeleaf, HTML, CSS, JavaScript, Maven

## How to run

Requires **Java 17** or newer.

```bash
./mvnw spring-boot:run
```

Then open `http://localhost:8080` and try any of the utilities.

## Project structure

```
src/main/java/com/example/assignment_one/
  JavaLogicUtilitiesWithSpringBoot.java   Application entry point
  *Controller.java                        One controller per utility
src/main/resources/
  templates/index.html                    Home page with all input forms
  templates/result_*.html                 One result page per utility
  static/                                 CSS, validation script and icons
```
