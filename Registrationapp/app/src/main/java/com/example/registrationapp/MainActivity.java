package com.example.registrationapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    // View components
    private TextInputEditText etStudentName;
    private TextInputEditText etAge;
    private TextInputEditText etClassLevel;
    private TextInputEditText etParentContact;
    private MaterialButton btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        initViews();

        // Set Listener for Submit Button (Controller Logic)
        btnSubmit.setOnClickListener(v -> handleRegistration());
    }

    private void initViews() {
        etStudentName = findViewById(R.id.etStudentName);
        etAge = findViewById(R.id.etAge);
        etClassLevel = findViewById(R.id.etClassLevel);
        etParentContact = findViewById(R.id.etParentContact);
        btnSubmit = findViewById(R.id.btnSubmit);
    }

    private void handleRegistration() {
        // Extract data from View
        String name = etStudentName.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();
        String classLevel = etClassLevel.getText().toString().trim();
        String parentContact = etParentContact.getText().toString().trim();

        // Basic Validation
        if (name.isEmpty() || ageStr.isEmpty() || classLevel.isEmpty() || parentContact.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_fill_all), Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);

        // Create Model (MVC pattern)
        Student newStudent = new Student(name, age, classLevel, parentContact);

        
        // For now, we just confirm successful registration as per requirements
        String confirmationMessage = getString(R.string.registration_success, newStudent.getName());
        Toast.makeText(this, confirmationMessage, Toast.LENGTH_LONG).show();

        clearFields();
    }

    private void clearFields() {
        etStudentName.setText("");
        etAge.setText("");
        etClassLevel.setText("");
        etParentContact.setText("");
        etStudentName.requestFocus();
    }
}
