package com.ferrytech.android_poc.activity.Services;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

import androidx.annotation.Nullable;

public class MyBackgroundService extends Service {
    private static final String TAG = "My_Services";
    private Handler handler;
    private int counter = 0;

    private Runnable backgroundTask = new Runnable() {
        @Override
        public void run() {
            counter++;

            Log.d(TAG, "Background task running... Count: " + counter);
            handler.postDelayed(this, 3000);
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        System.out.println("MyBackgroundService.onCreate");
        Log.d(TAG, "onCreate: Background Service Created");

        handler = new Handler(Looper.getMainLooper());
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand: Background Service Started");

        handler.removeCallbacks(backgroundTask);

        handler.post(backgroundTask);
        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        Log.d(TAG, "onDestroy: Background Service Destroyed");

        // Stop repeating task
        handler.removeCallbacks(backgroundTask);
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
