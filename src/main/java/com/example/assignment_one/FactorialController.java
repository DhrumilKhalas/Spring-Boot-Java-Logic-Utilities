package com.example.assignment_one;

// Importing necessary Spring packages for Controller, Model, and RequestMapping
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigInteger;

@Controller // Marks this class as a Spring MVC Controller
public class FactorialController {

    // Upper limit that keeps the result readable on the page (1000! already has 2,568 digits)
    private static final int MAX_INPUT = 1000;

    // The @GetMapping annotation maps HTTP GET requests to the method below
    @GetMapping("/processFactorial")
    public String processFactorial(@RequestParam(value = "inputNumber") Integer inputNumber, Model model) {

        model.addAttribute("inputNumber", inputNumber);

        // Validate on the server too, in case the browser check is bypassed
        if (inputNumber < 0) {
            model.addAttribute("result", "not defined for negative numbers.");
        } else if (inputNumber > MAX_INPUT) {
            model.addAttribute("result", "too large to display. Please enter a number up to " + MAX_INPUT + ".");
        } else {
            // BigInteger avoids the overflow that long has above 20!
            model.addAttribute("result", factorial(inputNumber));
        }

        // Return the name of the view to display the result
        return "result_factorial";
    }

    // Calculate n! iteratively with BigInteger so large results stay exact
    private BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
