package com.example.task2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistartionDetails extends AppCompatActivity {

    private ImageView backArrow;
    private TextView username;
    private TextView registrationNo;
    private TextView programme;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registartion_details);

        registrationNo = findViewById(R.id.txt_regNo);
        username = findViewById(R.id.txt_name);
        backArrow = findViewById(R.id.back_arrow);


         backArrow.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View v) {
                 finish();
             }
         });

        Intent intent = getIntent();
        String name = intent.getExtras().getString("name").toString();
        String regNo = intent.getExtras().getString("regNo").toString();

        registrationNo.setText(regNo);
        username.setText(name);





    }
}