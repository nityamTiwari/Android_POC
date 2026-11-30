package com.ferrytech.android_poc.activity.Services;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

import androidx.annotation.Nullable;

public class MyBoundService extends Service {

    private static final String TAG = "My_Services";

    private final IBinder binder = new LocalBinder();

    public  class LocalBinder extends Binder{
        MyBoundService  getService(){
            return MyBoundService.this;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        Log.d(TAG, "onDestroy: Bound Service");
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    public String getMessage(){
        return "Hello from Bound Service";
    }


}
