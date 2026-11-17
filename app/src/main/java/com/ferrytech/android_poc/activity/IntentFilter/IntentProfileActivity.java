package com.ferrytech.android_poc.activity.IntentFilter;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class IntentProfileActivity extends AppCompatActivity implements BaseActivity {

    TextView tv ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_intent_profile);
        init();

        String name = getIntent().getStringExtra("USER_NAME");
        int id = getIntent().getIntExtra("USER_ID", 0);
        tv.setText(name);

    }

    @Override
    public void init() {
        setListner();
        setView();
    }

    @Override
    public void updateUI() {

    }

    @Override
    public void setView()  {
        tv = findViewById(R.id.tv_username);
    }

    @Override
    public void setListner() {

    }

    @Override
    public void intent() {

    }
}