package com.ferrytech.android_poc.activity.activity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.R;

public class DetailsActivity extends AppCompatActivity {

    TextView textView;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_details);

        findViewByid();

        btnBack.setOnClickListener(v -> finish());
    }

    public void findViewByid() {
        textView = findViewById(R.id.tv_details);
        btnBack = findViewById(R.id.btn_back);
    }

}