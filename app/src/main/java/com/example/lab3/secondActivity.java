package com.example.lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class secondActivity extends AppCompatActivity {
    EditText etWeight, etHeight;
    TextView  tvResult;
    Button btnCalculate , btnHome;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        etWeight = findViewById(R.id.editTextText);
        etHeight = findViewById(R.id.editTextText2);
        btnCalculate = findViewById(R.id.button);
        tvResult = findViewById(R.id.tvResult);
        btnCalculate.setOnClickListener(v -> {

            String weightStr = etWeight.getText().toString();
            String heightStr = etHeight.getText().toString();

            if (!weightStr.isEmpty() && !heightStr.isEmpty()) {

                double weight = Double.parseDouble(weightStr);
                double height = Double.parseDouble(heightStr);

                if (height > 0) {
                    double bmi = weight / (height * height);
                    tvResult.setText("Your BMI is: " + String.format("%.2f", bmi));
                } else {
                    tvResult.setText("Height must be greater than 0");
                }

            } else {
                tvResult.setText("Please enter both values");
            }
        });


        btnHome.setOnClickListener(v -> {
            finish();
        });
    }
}
