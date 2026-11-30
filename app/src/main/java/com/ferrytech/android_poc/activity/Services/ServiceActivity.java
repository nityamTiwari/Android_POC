package com.ferrytech.android_poc.activity.Services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.processing.SurfaceProcessorNode;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;
import com.ferrytech.android_poc.activity.ContentProvider.ContentProviderActivity;

public class ServiceActivity extends AppCompatActivity implements BaseActivity {

    private static final String TAG = "My_Services";
    private Button btnStart, btnStop, btnStartBound;
    private Button  btnStopBound, btnStartForeground, btnStopForeground;
    private Button  btnStartBackground, btnStopBackground;

    private MyBoundService myService;
    private boolean isBound = false;


    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            MyBoundService.LocalBinder binder = (MyBoundService.LocalBinder) service;
            myService = binder.getService();
            isBound = true;

            String message = myService.getMessage();
            Log.d(TAG, message);
            Log.d(TAG, "onServiceConnected: Connected");
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            isBound = false;
            myService = null;
            Log.d(TAG, "onServiceDisconnected: Disconnected");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_service);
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
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);

        btnStartBound = findViewById(R.id.btnBoundStart);
        btnStopBound = findViewById(R.id.btnBoundStop);

        btnStartForeground = findViewById(R.id.btnForegroundStart);
        btnStopForeground = findViewById(R.id.btnForegroundStop);

        btnStartBackground = findViewById(R.id.btnBackgroundStart);
        btnStopBackground = findViewById(R.id.btnBackgroundStop);
    }

    @Override
    public void setListner() {
       btnStart.setOnClickListener(v -> {
           Intent intent = new Intent(this,MyService.class);
           startService(intent);
       });

       btnStop.setOnClickListener(v -> {
           Intent intent = new Intent(this,MyService.class);
           stopService(intent);
       });

       btnStartBound.setOnClickListener(v ->{
           Intent intent = new Intent(this, MyBoundService.class);
           bindService(intent,connection, Context.BIND_AUTO_CREATE);

       });

       btnStopBound.setOnClickListener(v -> {
           if(isBound){
               unbindService(connection);
               isBound = false;
               myService = null;
           }
       });

       btnStartForeground.setOnClickListener(v ->{
           Intent intent = new Intent(this, MyForegroundService.class);
//          ContextCompat.startForegroundService(this, intent);
           if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
               startForegroundService(intent);
           }
       });

       btnStopForeground.setOnClickListener(v -> {
           Intent intent = new Intent(this, MyForegroundService.class);
           stopService(intent);
       });

       btnStartBackground.setOnClickListener(v -> {
           Intent intent = new Intent(this , MyBackgroundService.class);
           startService(intent);
       });

       btnStopBackground.setOnClickListener(v -> {
           Intent intent = new Intent(this, MyBackgroundService.class);
           stopService(intent);
       });

    }

    @Override
    protected void onStop() {
        super.onStop();
        if(isBound){
            System.out.println("messgae");
            unbindService(connection);
            isBound = false;
            myService = null;
        }
    }

    @Override
    public void intent() {

    }
}