package com.example.task2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.snackbar.Snackbar;

public class FormHomePage extends AppCompatActivity {

    private ImageView backArrow;
    private AppCompatButton submitButton;
    private EditText name;
    private EditText regNo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_home_page);

        backArrow = findViewById(R.id.back_arrow2);
        submitButton = findViewById(R.id.submit_btn);
        name = findViewById(R.id.edt_name);
        regNo = findViewById(R.id.edt_regNo);

        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = name.getText().toString().trim();
                String userRegNo = regNo.getText().toString().trim();

                if (userName.isEmpty()) {
                    Snackbar snackbar = Snackbar.make(v, "The name is required", 3000);
                    snackbar.setTextColor(Color.parseColor("#FB0623"));
                    snackbar.show();
                } else if (userRegNo.isEmpty()) {
                    Snackbar snackbar = Snackbar.make(v, "The reg no is required", 3000);
                    snackbar.setTextColor(Color.parseColor("#FB0623"));
                    snackbar.show();
                } else {
                    Intent intent = new Intent(FormHomePage.this, RegistartionDetails.class);
                    intent.putExtra("name", userName);
                    intent.putExtra("regNo", userRegNo);
                    Snackbar snackbar = Snackbar.make(v, "Registration successful !! "+name.getText(), 3000);
                    snackbar.setTextColor(Color.parseColor("#4CAF50"));
                    snackbar.show();

                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if(!isFinishing()){
                                startActivity(intent);
                                submitButton.setEnabled(true);
                            }
                        }
                    },3000);




                }
            }
        });
    }
}
