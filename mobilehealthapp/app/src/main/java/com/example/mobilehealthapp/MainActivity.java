package com.example.mobilehealthapp;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etPatientName, etPatientAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private MaterialButton btnSubmit;
    private TextView tvSummary;
    private MaterialCardView cvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind UI Components
        etPatientName = findViewById(R.id.etName);
        etPatientAge = findViewById(R.id.etAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);
        rgSeverity = findViewById(R.id.rgSeverity);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvSummary = findViewById(R.id.tvSummary);
        cvSummary = findViewById(R.id.cvSummary);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleFormSubmission();
            }
        });
    }

    private void handleFormSubmission() {
        String name = etPatientName.getText().toString().trim();
        String age = etPatientAge.getText().toString().trim();

        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_fill_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        List<String> symptomsList = new ArrayList<>();
        if (cbFever.isChecked()) symptomsList.add(getString(R.string.symptom_fever));
        if (cbCough.isChecked()) symptomsList.add(getString(R.string.symptom_cough));
        if (cbHeadache.isChecked()) symptomsList.add(getString(R.string.symptom_headache));
        if (cbStomachPain.isChecked()) symptomsList.add(getString(R.string.symptom_stomach_pain));

        if (symptomsList.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_select_symptom), Toast.LENGTH_SHORT).show();
            return;
        }

        int severityId = rgSeverity.getCheckedRadioButtonId();
        if (severityId == -1) {
            Toast.makeText(this, getString(R.string.error_select_severity), Toast.LENGTH_SHORT).show();
            return;
        }
        RadioButton selectedRb = findViewById(severityId);
        String severityLevel = selectedRb.getText().toString();

        // Construct Assessment Data
        StringBuilder resultData = new StringBuilder();
        resultData.append("Patient: ").append(name).append("\n");
        resultData.append("Age: ").append(age).append(" yrs\n\n");
        resultData.append("Symptoms Recorded:\n");
        for (String s : symptomsList) {
            resultData.append(" • ").append(s).append("\n");
        }
        resultData.append("\nAssessment Status: ").append(severityLevel.toUpperCase());

        // Update UI Summary
        tvSummary.setText(resultData.toString());
        cvSummary.setVisibility(View.VISIBLE);
        
        // Smooth scroll view focus
        cvSummary.requestFocus();
    }
}
