package com.ferrytech.android_poc.activity.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.R;

public class DetailsActivity extends AppCompatActivity {

    TextView textView;
    TextView tvName;
    TextView tvAge;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_details);

        findViewByid();
        String name = getIntent().getStringExtra("USER_NAME");
        int age = getIntent().getIntExtra("USER_AGE", 0);

        tvName.setText("Welcome " + name);
        tvAge.setText("Age: " + age);

        btnBack.setOnClickListener(v -> finish());
    }

    public void findViewByid() {
        textView = findViewById(R.id.tv_details);
        btnBack = findViewById(R.id.btn_back);
        tvAge = findViewById(R.id.tv_age);
        tvName = findViewById(R.id.tv_name);
    }

}