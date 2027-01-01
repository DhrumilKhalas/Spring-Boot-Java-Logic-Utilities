package com.example.assignment_one;

// Importing necessary Spring packages for Controller, Model, and RequestMapping
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashSet;
import java.util.Set;

@Controller // Marks this class as a Spring MVC Controller
public class UniqueCharactersController {

    // The @GetMapping annotation maps HTTP GET requests to the method below
    @GetMapping("/checkUniqueCharacters")
    public String checkUniqueCharacters(@RequestParam(value = "inputString") String inputString, Model model) {

        // Check if the input string has all unique characters
        boolean hasUniqueCharacters = areUniqueCharacters(inputString);

        // Add the result to the model to be displayed in the view
        model.addAttribute("result",
                String.format("Does the string '%s' have all unique characters: %b", inputString, hasUniqueCharacters));

        // Return the name of the view to display the result
        return "result_uniqueCharacters";
    }

    // Track every character seen so far in a HashSet. Working with Unicode code points
    // supports any character, including accented letters and emoji, not just ASCII.
    private boolean areUniqueCharacters(String str) {
        Set<Integer> seen = new HashSet<>();
        return str.codePoints().allMatch(seen::add); // add() returns false for a repeated character
    }
}
