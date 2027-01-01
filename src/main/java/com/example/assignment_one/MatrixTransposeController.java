package com.example.assignment_one;

// Importing necessary Spring packages for Controller, Model, and RequestMapping
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;

@Controller // Marks this class as a Spring MVC Controller
public class MatrixTransposeController {

    // The @GetMapping annotation maps HTTP GET requests to the method below
    @GetMapping("/processMatrixTranspose")
    public String processMatrixTranspose(@RequestParam(value = "matrixInput") String matrixInput, Model model) {

        String[][] matrix = parseMatrixInput(matrixInput);

        // Show a clear message instead of crashing when the input isn't a valid matrix
        if (matrix == null) {
            model.addAttribute("originalMatrix", matrixInput);
            model.addAttribute("result",
                    "Invalid matrix: please enter at least one row, with the same number of values in every row.");
            return "result_matrixTranspose";
        }

        // Transpose the matrix
        String[][] transposedMatrix = transposeMatrix(matrix);

        // Add the original matrix and transposed result to the model
        model.addAttribute("originalMatrix", matrixToString(matrix));
        model.addAttribute("result", matrixToString(transposedMatrix));

        // Return the name of the view to display the result
        return "result_matrixTranspose";
    }

    // Convert the input text (rows on separate lines, values separated by spaces) into a 2D array.
    // Returns null if the input is empty or the rows have different lengths.
    private String[][] parseMatrixInput(String matrixInput) {
        String[] rows = Arrays.stream(matrixInput.split("\\r?\\n"))
                .map(String::trim)
                .filter(row -> !row.isEmpty()) // ignore blank lines
                .toArray(String[]::new);

        if (rows.length == 0) {
            return null;
        }

        int numCols = rows[0].split("\\s+").length;
        String[][] matrix = new String[rows.length][];

        for (int i = 0; i < rows.length; i++) {
            String[] values = rows[i].split("\\s+");
            if (values.length != numCols) {
                return null; // uneven rows can't be transposed
            }
            matrix[i] = values;
        }
        return matrix;
    }

    // Swap rows and columns: element (i, j) moves to (j, i)
    private String[][] transposeMatrix(String[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        String[][] transposed = new String[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }

    // Convert a 2D array back to text, with spaces between values and a new line after each row
    private String matrixToString(String[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < matrix.length; i++) {
            builder.append(String.join(" ", matrix[i]));
            if (i < matrix.length - 1) {
                builder.append("\n");
            }
        }
        return builder.toString();
    }
}
