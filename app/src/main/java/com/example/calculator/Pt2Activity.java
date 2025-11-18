package com.example.calculator;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;import android.widget.TextView;
import android.widget.Toast;

import java.text.DecimalFormat;

public class Pt2Activity extends AppCompatActivity {

    private EditText edNumberA, edNumberB, edNumberC;
    private Button btnSolve, btnBack;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pt2);
        inputViews();

        //event
        btnSolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                pt2Solution();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    // Get input
    private void inputViews() {
        edNumberA = findViewById(R.id.edNumberA);
        edNumberB = findViewById(R.id.edNumberB);
        edNumberC = findViewById(R.id.edNumberC);
        btnSolve = findViewById(R.id.btnSolve);
        btnBack = findViewById(R.id.btnBack);
        tvResult = findViewById(R.id.tvResult);
    }

    // Solve
    private void pt2Solution() {
        // get string from edit text
        String strA = edNumberA.getText().toString().trim();
        String strB = edNumberB.getText().toString().trim();
        String strC = edNumberC.getText().toString().trim();

        // check input
        if (strA.isEmpty() || strB.isEmpty() || strC.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 3 hệ số a, b, c", Toast.LENGTH_SHORT).show();
            return;
        }

        // parse Double
        double a = Double.parseDouble(strA);
        double b = Double.parseDouble(strB);
        double c = Double.parseDouble(strC);

        // format number
        DecimalFormat df = new DecimalFormat("#.##");

        // solve
        // TH 1: a = 0 (pt bậc nhất bx + c = 0)
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    tvResult.setText("Phương trình có vô số nghiệm");
                } else {
                    tvResult.setText("Phương trình vô nghiệm");
                }
            } else {
                double x = -c / b;
                tvResult.setText("Phương trình bậc nhất có nghiệm: x = " + df.format(x));
            }
        }
        // TH 2: a != 0 (đúng là phương trình bậc hai)
        else {
            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                tvResult.setText("Phương trình vô nghiệm");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                tvResult.setText("Phương trình có nghiệm kép: x1 = x2 = " + df.format(x));
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                tvResult.setText("Phương trình có 2 nghiệm phân biệt:\nx1 = " + df.format(x1) + "\nx2 = " + df.format(x2));
            }
        }
    }
}
