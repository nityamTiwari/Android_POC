package com.ferrytech.android_poc.activity.IntentFilter;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ferrytech.android_poc.R;

public class BroadCastRecieverActivity extends AppCompatActivity {

    Button btnCast;
    private AirPlaneBroadCastReciever airPlaneBroadCastReciever;
    private static final String ACTION = "com.ferrytech.android.MY_EVENT";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_broad_cast_reciever);

        btnCast = findViewById(R.id.btn_cast);
        btnCast.setOnClickListener(v -> {
            Intent intent = new Intent(ACTION);
            sendBroadcast(intent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        airPlaneBroadCastReciever = new AirPlaneBroadCastReciever();
        IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(airPlaneBroadCastReciever,filter);

    }

    @Override
    protected void onStop() {
        super.onStop();
        if(airPlaneBroadCastReciever != null){
        unregisterReceiver(airPlaneBroadCastReciever);
        airPlaneBroadCastReciever = null;
    }
    }
}