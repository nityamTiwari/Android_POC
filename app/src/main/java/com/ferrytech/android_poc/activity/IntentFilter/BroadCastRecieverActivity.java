package com.ferrytech.android_poc.activity.IntentFilter;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;;
import androidx.core.view.WindowCompat;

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
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onStart() {
        super.onStart();
        airPlaneBroadCastReciever = new AirPlaneBroadCastReciever();
//        IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
//        registerReceiver(airPlaneBroadCastReciever,filter);
          IntentFilter filter = new IntentFilter(ACTION);
          registerReceiver(airPlaneBroadCastReciever,filter, Context.RECEIVER_NOT_EXPORTED);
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