package com.ferrytech.android_poc.activity.activity;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.ferrytech.android_poc.R;

public class StateChangeActivity extends AppCompatActivity {

    private static final String TAG = "ACTIVITY_LIFECYCLE";

    Button btnCount;
    TextView tvCount;

    private static final String STATE_COUNT = "state_count";

    int count;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_state_change);
        init();
        Log.d(TAG, String.valueOf(count));
        if(savedInstanceState != null){
            count = savedInstanceState.getInt(STATE_COUNT, 0);
        }

        updateUI();
    }

    public void init(){
        setView();
        setListner();
    }

    private void setView() {
        btnCount = findViewById(R.id.btn_count);
        tvCount = findViewById(R.id.tv_count);
    }

    private void setListner() {
        btnCount.setOnClickListener(v -> {
                    count++;
                    updateUI();
                }
        );

    }

    public void updateUI(){
        tvCount.setText(String.valueOf(count));
        btnCount.setText("User has clicked " + count + " times >");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_COUNT,count);
    }

}