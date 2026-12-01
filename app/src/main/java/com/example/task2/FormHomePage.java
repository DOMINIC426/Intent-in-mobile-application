package com.example.task2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class FormHomePage extends AppCompatActivity {

    private ImageView backArrow;
    private AppCompatButton submitButton;
    private EditText name;
    private EditText regNo;
    private Spinner courseSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_home_page);

        backArrow = findViewById(R.id.back_arrow2);
        courseSpinner = findViewById(R.id.courses_spinner);
        submitButton = findViewById(R.id.submit_btn);
        name = findViewById(R.id.edt_name);
        regNo = findViewById(R.id.edt_regNo);

        // 1. the list of courses
        ArrayList<String> courses = new ArrayList<>();
        courses.add("Select course");
        courses.add("Software");
        courses.add("Computer science");
        courses.add("MTA");

        // 2. Pass 'courses' (the ArrayList) into the ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                courses
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        courseSpinner.setAdapter(adapter);





/////    BACK ARROW BUTTON *************************************************************

        backArrow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        /// SUBMIT FORM BUTTON ***************************************************************

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String userName = name.getText().toString().trim();
                String userRegNo = regNo.getText().toString().trim();
                String selectedCourse = courseSpinner.getSelectedItem().toString();

                if (userName.isEmpty()) {
                    Snackbar snackbar = Snackbar.make(v, "The name is required", 3000);
                    snackbar.setTextColor(Color.parseColor("#FB0623"));
                    snackbar.show();
                } else if (userRegNo.isEmpty()) {
                    Snackbar snackbar = Snackbar.make(v, "The reg no is required", 3000);
                    snackbar.setTextColor(Color.parseColor("#FB0623"));
                    snackbar.show();
                } else if (courseSpinner.getSelectedItemPosition() == 0) {
                    Snackbar snackbar = Snackbar.make(v, "Please select a course", 3000);
                    snackbar.setTextColor(Color.parseColor("#FB0623"));
                    snackbar.show();
                } else {
                    submitButton.setEnabled(false);

                    Intent intent = new Intent(FormHomePage.this, RegistartionDetails.class);
                    intent.putExtra("name", userName);
                    intent.putExtra("regNo", userRegNo);
                    intent.putExtra("course", selectedCourse);

                    Snackbar snackbar = Snackbar.make(v, "Registration successful !! " + userName, 3000);
                    snackbar.setTextColor(Color.parseColor("#4CAF50"));
                    snackbar.show();


                    ///// HOLD AND WAIT FUNCTION / PAUSE FUNCTION BEFORE MOVE TO NEXT INTENT

                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (!isFinishing()) {
                                startActivity(intent);
                                submitButton.setEnabled(true);
                            }
                        }
                    }, 3000);
                }
            }
        });
    }
}
