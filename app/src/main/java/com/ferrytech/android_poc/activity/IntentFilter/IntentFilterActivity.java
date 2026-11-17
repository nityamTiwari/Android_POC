package com.ferrytech.android_poc.activity.IntentFilter;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class IntentFilterActivity extends AppCompatActivity implements BaseActivity {

    Button btnNext;
    Button btnDialer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_intent_filter);
        init();
    }
    @Override
    public void init() {
        setView();
        setListner();
    }

    @Override
    public void updateUI() {
    }

    @Override
    public void setView() {
        btnNext = findViewById(R.id.btnOpenProfile);
        btnDialer = findViewById(R.id.btnPhone);
    }

    @Override
    public void setListner() {
           btnNext.setOnClickListener(v ->{
               intent();
                   }
                   );
           btnDialer.setOnClickListener(v ->{
               Intent intent = new Intent(Intent.ACTION_DIAL);
               intent.setData(Uri.parse("tel:9458787485"));
               startActivity(intent);
           });
    }

    @Override
    public void intent() {
        //custom intent
        Intent intent = new Intent("com.ferrytech.OPEN_PROFILE");
        intent.putExtra("USER_NAME", "FerryTech User");
        intent.putExtra("USER_ID", 101);
        startActivity(intent);
    }


}
