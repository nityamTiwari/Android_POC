package com.ferrytech.android_poc.activity.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ferrytech.android_poc.R;

public class MainActivity2 extends AppCompatActivity {

    Button btnDetails;
    EditText edtname;
    EditText edtage;

    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        findViewById();

        btnDetails.setOnClickListener(v ->
                intent()
        );
        btnSubmit.setOnClickListener(v ->
                intent()
        );
    }

   public void findViewById(){
       btnDetails = findViewById(R.id.btn_open_details);
       edtname = findViewById(R.id.edt_name);
       edtage = findViewById(R.id.edt_age);
       btnSubmit = findViewById(R.id.btn_submit);
   }

   public void intent(){
        String name = edtname.getText().toString();
        int age = Integer.parseInt(edtage.getText().toString());

       Intent intent = new Intent(MainActivity2.this, DetailsActivity.class);
       intent.putExtra("USER_NAME", name);
       intent.putExtra("USER_AGE", age);

       startActivity(intent);
//       finish();
   }
}