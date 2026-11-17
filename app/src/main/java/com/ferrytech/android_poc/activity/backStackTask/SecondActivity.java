package com.ferrytech.android_poc.activity.backStackTask;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class SecondActivity extends AppCompatActivity implements BaseActivity {
    Button btnNext;
    private static final String TAG = "BACK_STACK";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        System.out.println("FirstScreenActivity.onCreate");
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_second);
        init();
        Log.d(TAG, getClass().getSimpleName() + " created: " + this);
    }

    @Override
    protected void onNewIntent(Intent intent){
        super.onNewIntent(intent);

        setIntent(intent);
        Log.d(TAG, "New Intent received");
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
        btnNext = findViewById(R.id.btn_Next);
    }
    @Override
    public void setListner() {
        btnNext.setOnClickListener(v -> intent());
    }

    @Override
    public void intent() {
        Intent intent = new Intent(SecondActivity.this, FirstScreenActivity.class);
        startActivity(intent);
        finish();
    }
}