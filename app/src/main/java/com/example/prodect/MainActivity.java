package com.example.prodect;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.prodect.R;

public class MainActivity extends AppCompatActivity {

    // Declare variables
    private EditText etProductName, etProductPrice, etProductId,
            etProductGST, etProductQuality, etProductRate;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        initializeViews();

        // Set click listener for submit button
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitProduct();
            }
        });
    }

    // Method to initialize all views
    private void initializeViews() {
        etProductName = findViewById(R.id.etProductName);
        etProductPrice = findViewById(R.id.etProductPrice);
        etProductId = findViewById(R.id.etProductId);
        etProductGST = findViewById(R.id.etProductGST);
        etProductQuality = findViewById(R.id.etProductQuality);
        etProductRate = findViewById(R.id.etProductRate);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    // Method to handle product submission
    private void submitProduct() {
        // Get values from EditText fields
        String productName = etProductName.getText().toString().trim();
        String productPrice = etProductPrice.getText().toString().trim();
        String productId = etProductId.getText().toString().trim();
        String productGST = etProductGST.getText().toString().trim();
        String productQuality = etProductQuality.getText().toString().trim();
        String productRate = etProductRate.getText().toString().trim();

        // Validate input fields
        if (validateInputs(productName, productPrice, productId,
                productGST, productQuality, productRate)) {

            // Display success message with product details
            String message = "Product Submitted Successfully!\n\n" +
                    "Name: " + productName + "\n" +
                    "Price: ₹" + productPrice + "\n" +
                    "ID: " + productId + "\n" +
                    "GST: " + productGST + "%\n" +
                    "Quality: " + productQuality + "\n" +
                    "Rate: " + productRate;

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();

            // Clear all fields after submission
            clearFields();
        }
    }

    // Method to validate all inputs
    private boolean validateInputs(String name, String price, String id,
                                   String gst, String quality, String rate) {

        if (name.isEmpty()) {
            etProductName.setError("Product name is required");
            etProductName.requestFocus();
            return false;
        }

        if (price.isEmpty()) {
            etProductPrice.setError("Price is required");
            etProductPrice.requestFocus();
            return false;
        }

        if (id.isEmpty()) {
            etProductId.setError("Product ID is required");
            etProductId.requestFocus();
            return false;
        }

        if (gst.isEmpty()) {
            etProductGST.setError("GST is required");
            etProductGST.requestFocus();
            return false;
        }

        if (quality.isEmpty()) {
            etProductQuality.setError("Quality is required");
            etProductQuality.requestFocus();
            return false;
        }

        if (rate.isEmpty()) {
            etProductRate.setError("Rate is required");
            etProductRate.requestFocus();
            return false;
        }

        return true;
    }

    // Method to clear all input fields
    private void clearFields() {
        etProductName.setText("");
        etProductPrice.setText("");
        etProductId.setText("");
        etProductGST.setText("");
        etProductQuality.setText("");
        etProductRate.setText("");

        // Set focus back to first field
        etProductName.requestFocus();
    }
}