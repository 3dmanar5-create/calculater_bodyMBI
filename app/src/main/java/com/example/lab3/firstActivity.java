
package com.example.lab3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class firstActivity extends Activity {

    EditText editText1, editText2;
    TextView txtResult;
    Button btnAdd, btnSub, btnMul, btnDiv, btnClear, btnHome;
    float op1, op2, result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        // Connect views
        editText1 = findViewById(R.id.editText1);
        editText2 = findViewById(R.id.editText2);
        txtResult = findViewById(R.id.txtResult);

        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnClear = findViewById(R.id.btnClear);
        btnHome = findViewById(R.id.btnClear2);

        // Set button listeners
        btnAdd.setOnClickListener(v -> calculate('+'));
        btnSub.setOnClickListener(v -> calculate('-'));
        btnMul.setOnClickListener(v -> calculate('*'));
        btnDiv.setOnClickListener(v -> calculate('/'));

        btnClear.setOnClickListener(v -> {
            editText1.setText("");
            editText2.setText("");
            txtResult.setText("");
        });

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(firstActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void calculate(char operator) {
        if (editText1.getText().toString().isEmpty() ||
                editText2.getText().toString().isEmpty()) {
            txtResult.setText("Enter values");
            return;
        }

        op1 = Float.parseFloat(editText1.getText().toString());
        op2 = Float.parseFloat(editText2.getText().toString());

        switch (operator) {
            case '+': result = op1 + op2; break;
            case '-': result = op1 - op2; break;
            case '*': result = op1 * op2; break;
            case '/':
                if (op2 == 0) {
                    txtResult.setText("Cannot divide by zero");
                    return;
                }
                result = op1 / op2;
                break;
        }

        txtResult.setText(String.valueOf(result));
    }
}

