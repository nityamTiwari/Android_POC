package com.ferrytech.android_poc.activity.ContentProvider;

import android.Manifest;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;

import com.ferrytech.android_poc.BaseActivity;
import com.ferrytech.android_poc.R;

public class ContentProviderActivity extends AppCompatActivity implements BaseActivity {

    Button btnReadContacts;
    TextView tvContacts;

    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult( new ActivityResultContracts.RequestPermission(),
                    isGranted ->{
                        if(isGranted){
                            readContacts();
                        }else{
                            Toast.makeText(this, "Contacts permission denied", Toast.LENGTH_SHORT).show();
                        }
                    }
            );
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_content_provider);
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
           btnReadContacts = findViewById(R.id.btnReadContacts);
           tvContacts = findViewById(R.id.tvContacts);
    }

    @Override
    public void setListner() {
           btnReadContacts.setOnClickListener(v ->{
               if(ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS) == PackageManager.PERMISSION_GRANTED){
                   readContacts();
               }else {
                   permissionLauncher.launch(Manifest.permission.READ_CONTACTS);
               }
           });
    }

    public void readContacts(){
        StringBuilder builder = new StringBuilder();

        Cursor cursor = getContentResolver().
                query(
                ContactsContract.Contacts.CONTENT_URI,
                        null,
                        null,
                        null,
                        ContactsContract.Contacts.DISPLAY_NAME + " ASC"
        );

        if(cursor != null){
            try{
                while (cursor.moveToNext()){
                    String name = cursor.getString(cursor.getColumnIndexOrThrow(ContactsContract.Contacts.DISPLAY_NAME));
                    builder.append(name).append("\n");
                }
            }finally {
                cursor.close();
            }
        }

        tvContacts.setText( builder.length() == 0 ? "No contacts found" : builder.toString());
    }

    @Override
    public void intent() {

    }
}