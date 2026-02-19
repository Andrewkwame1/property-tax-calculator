package com.example.propertytaxcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    private EditText editTextActualValue;
    private TextView textViewAssessmentValue;
    private TextView textViewPropertyTax;

    // Constants for calculation
    private static final double ASSESSMENT_PERCENTAGE = 0.60;
    private static final double TAX_RATE_PER_100 = 0.64;

    // Format for currency display
    private final DecimalFormat currencyFormat = new DecimalFormat("$#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables to XML elements
        editTextActualValue = findViewById(R.id.editTextActualValue);
        Button buttonCalculate = findViewById(R.id.buttonCalculate);
        textViewAssessmentValue = findViewById(R.id.textViewAssessmentValue);
        textViewPropertyTax = findViewById(R.id.textViewPropertyTax);

        // Set up button click listener
        buttonCalculate.setOnClickListener(v -> calculateTax());
    }

    /**
     * Calculates assessment value and property tax
     */
    private void calculateTax() {
        // Get the input value
        String inputText = editTextActualValue.getText().toString();

        // Validate input
        if (inputText.isEmpty()) {
            Toast.makeText(this, "Please enter a property value", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            // Convert input to number
            double actualValue = Double.parseDouble(inputText);

            // Validate positive number
            if (actualValue < 0) {
                Toast.makeText(this, "Please enter a positive value", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculate assessment value (60% of actual value)
            double assessmentValue = actualValue * ASSESSMENT_PERCENTAGE;

            // Calculate property tax ($0.64 per $100 of assessment value)
            double propertyTax = (assessmentValue / 100.0) * TAX_RATE_PER_100;

            // Display results
            textViewAssessmentValue.setText(currencyFormat.format(assessmentValue));
            textViewPropertyTax.setText(currencyFormat.format(propertyTax));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
        }
    }
}
