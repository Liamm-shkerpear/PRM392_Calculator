package com.example.calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.view.View;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {

    EditText edNumberA, edNumberB;
    TextView tvResult;
    Button btnAdd, btnSub, btnMul, btnDiv, btnBack;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        edNumberA = findViewById(R.id.edNumberA);
        edNumberB = findViewById(R.id.edNumberB);
        tvResult = findViewById(R.id.tvResult);
        btnAdd = findViewById(R.id.btnAdd);
        btnSub = findViewById(R.id.btnSub);
        btnMul = findViewById(R.id.btnMul);
        btnDiv = findViewById(R.id.btnDiv);
        btnBack = findViewById(R.id.btnBack);
        //event
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double a = Double.parseDouble(edNumberA.getText().toString());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double result = a + b;
                tvResult.setText("Result: " + result);
                Toast.makeText(getApplicationContext(), "Result: " + result, Toast.LENGTH_LONG).show();

            }
        });
        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double a = Double.parseDouble(edNumberA.getText().toString());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double result = a - b;
                tvResult.setText("Result: " + result);
                Toast.makeText(getApplicationContext(), "Result: " + result, Toast.LENGTH_LONG).show();

            }
        });
        btnMul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double a = Double.parseDouble(edNumberA.getText().toString());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double result = a * b;
                tvResult.setText("Result: " + result);
                Toast.makeText(getApplicationContext(), "Result: " + result, Toast.LENGTH_LONG).show();

            }
        });
        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double a = Double.parseDouble(edNumberA.getText().toString());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double result = a / b;
                tvResult.setText("Result: " + result);
                Toast.makeText(getApplicationContext(), "Result: " + result, Toast.LENGTH_LONG).show();

            }
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}