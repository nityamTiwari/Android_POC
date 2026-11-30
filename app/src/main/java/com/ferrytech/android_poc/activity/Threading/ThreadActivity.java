package com.ferrytech.android_poc.activity.Threading;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class ThreadActivity extends AppCompatActivity implements BaseActivity {

    private static final String TAG = "My_Thread";
    private Button btnMainThread, btnCheckThread, btnBackgroundThread;
    private TextView tvThreadResult, tvDataLoad;

    private Handler mainHandler = new Handler(Looper.getMainLooper());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_thread);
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
        btnMainThread = findViewById(R.id.btnMainThread);
        btnCheckThread = findViewById(R.id.btnCheckThread);
        btnBackgroundThread = findViewById(R.id.btnBackgroundThread);
        tvDataLoad = findViewById(R.id.tvDataLoad);
        tvThreadResult = findViewById(R.id.tvThreadResult);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void setListner() {
        btnMainThread.setOnClickListener(v->{
            Log.d(TAG, "Button Clicked");
            tvDataLoad.setText("Please wait for 3 second....");

            mainHandler.postDelayed(() ->{
                tvDataLoad.setText("3 second completed");
                Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
            }, 3000);
        });

        btnCheckThread.setOnClickListener(v -> {
            tvThreadResult.setText("Current thread: " + Thread.currentThread().getName());
            Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
        });

        btnBackgroundThread.setOnClickListener(v ->{
            tvDataLoad.setText("Background task running...");

            Log.d(TAG, "Current thread: " + Thread.currentThread().getName());

            @SuppressLint("ThreadConstraint")
            Thread thread = new Thread(() ->{
                try {
                    Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
                    Thread.sleep(5000);
                }catch (InterruptedException e){
                    Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
                    return;
                }
                String result = "Data load Successfully!";
                tvThreadResult.setText("Current thread: " + Thread.currentThread().getName());

                mainHandler.post(() ->{
                    tvDataLoad.setText(result);
                    Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
                });
            });

            thread.start();
        });

    }

    @Override
    public void intent() {

    }
}