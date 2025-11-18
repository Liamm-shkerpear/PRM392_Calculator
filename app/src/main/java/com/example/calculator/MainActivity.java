package com.example.calculator;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnCalculator, btnMinMax, btnPt2, btnLogin;

    private ActivityResultLauncher<Intent> loginLauncher;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Log.d("//=====", "onCreate");
        btnCalculator = findViewById(R.id.btnCalculator);
        btnMinMax = findViewById(R.id.btnMinMax);
        btnPt2 = findViewById(R.id.btnPt2);
        btnLogin = findViewById(R.id.btnLogin);

        //enable button
        setButtonsEnabled(false);

        //register login launcher
        loginLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        // check if RESULT_OK -> login successful
                        if (result.getResultCode() == AppCompatActivity.RESULT_OK) {
                            Log.d("//=====", "Login successful, enabling buttons.");
                            setButtonsEnabled(true);
                            btnLogin.setEnabled(false);
                        }
                    }
                });

        //event
        btnCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CalculatorActivity.class);
                startActivity(intent);
            }
        });

        btnMinMax.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MinMaxActivity.class);
                startActivity(intent);
            }
        });

        btnPt2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, Pt2Activity.class);
                startActivity(intent);
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                loginLauncher.launch(intent);
            }
        });

    }

    private void setButtonsEnabled(boolean isEnabled) {
        btnCalculator.setEnabled(isEnabled);
        btnMinMax.setEnabled(isEnabled);
        btnPt2.setEnabled(isEnabled);
        // Hieu ung
        float alpha = isEnabled ? 1.0f : 0.5f;
        btnCalculator.setAlpha(alpha);
        btnMinMax.setAlpha(alpha);
        btnPt2.setAlpha(alpha);
    }
}