package com.ferrytech.android_poc.activity.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ferrytech.android_poc.R;

public class MainActivity2 extends AppCompatActivity {

    Button btnDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        findViewById();

        btnDetails.setOnClickListener(v -> intent());
    }

   public void findViewById(){
       btnDetails = findViewById(R.id.btn_open_details);
   }

   public void intent(){
       Intent intent = new Intent(MainActivity2.this, DetailsActivity.class);
       startActivity(intent);
//       finish();
   }
}