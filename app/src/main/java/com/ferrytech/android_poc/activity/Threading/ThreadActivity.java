package com.ferrytech.android_poc.activity.Threading;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class ThreadActivity extends AppCompatActivity implements BaseActivity {

    private static final String TAG = "My_Thread";
    private Button btnMainThread, btnCheckThread;
    private TextView tvThreadResult;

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
        tvThreadResult = findViewById(R.id.tvThreadResult);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void setListner() {

        btnMainThread.setOnClickListener(v->{
            Log.d(TAG, "Button Clicked");
             tvThreadResult.setText( "Running on: " + Thread.currentThread().getName());
        });
        btnCheckThread.setOnClickListener(v -> {
            Log.d(TAG, "Current thread: " + Thread.currentThread().getName());
        });
    }

    @Override
    public void intent() {

    }
}