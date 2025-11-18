package com.example.calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MinMaxActivity extends AppCompatActivity {
    EditText edNumberA, edNumberB, edNumberC;
    TextView tvResult;
    Button btnMin, btnMax, btnBack;

    @SuppressLint("MissingInflatedID")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_min_max);

        edNumberA = findViewById(R.id.edNumberA);
        edNumberB = findViewById(R.id.edNumberB);
        edNumberC = findViewById(R.id.edNumberC);
        btnMin = findViewById(R.id.btnMin);
        btnMax = findViewById(R.id.btnMax);
        btnBack = findViewById(R.id.btnBack);
        tvResult = findViewById(R.id.tvResult);

        //event
        btnMax.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(edNumberA.getText().toString().trim());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double c = Double.parseDouble(edNumberC.getText().toString());
                if (a >= b && a >= c) {
                    tvResult.setText("Result: " + a);
                    Toast.makeText(getApplicationContext(), "Result: " + a, Toast.LENGTH_LONG).show();
                }
                else if (b >= a && b >= c) {
                    tvResult.setText("Result: " + b);
                    Toast.makeText(getApplicationContext(), "Result: " + b, Toast.LENGTH_LONG).show();
                }
                else {
                    tvResult.setText("Result: " + c);
                    Toast.makeText(getApplicationContext(), "Result: " + c, Toast.LENGTH_LONG).show();
                }
            }
        });

        btnMin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double a = Double.parseDouble(edNumberA.getText().toString());
                double b = Double.parseDouble(edNumberB.getText().toString());
                double c = Double.parseDouble(edNumberC.getText().toString());
                if (a <= b && a <= c) {
                    tvResult.setText("Result: " + a);
                } else if (b <= a && b <= c) {
                    tvResult.setText("Result: " + b);
                }
                else {
                    tvResult.setText("Result: " + c);
                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}