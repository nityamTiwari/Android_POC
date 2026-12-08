package com.ferrytech.android_poc.activity;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ferrytech.android_poc.Mvvm.IntentLauncher;
import com.ferrytech.android_poc.R;
import com.ferrytech.android_poc.activity.ContentProvider.ContentProviderActivity;
import com.ferrytech.android_poc.activity.IntentFilter.BroadCastRecieverActivity;
import com.ferrytech.android_poc.activity.IntentFilter.IntentFilterActivity;
import com.ferrytech.android_poc.activity.Services.ServiceActivity;
import com.ferrytech.android_poc.activity.Threading.ThreadActivity;
import com.ferrytech.android_poc.activity.activity.CustomActivity;
import com.ferrytech.android_poc.activity.activity.MainActivity2;
import com.ferrytech.android_poc.activity.activity.StateChangeActivity;
import com.ferrytech.android_poc.activity.backStackTask.MainBackActivity;
import com.ferrytech.android_poc.adapter.MyAdapter;
import com.ferrytech.android_poc.model.AndroidModel;
import com.ferrytech.android_poc.model.BaseAndroidModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MyAdapter adapter;
    private ArrayList<BaseAndroidModel> arrContacts = new ArrayList<>();
    private Context context;
    private int counter =0;
    private static final String TAG = "ACTIVITY_LIFECYCLE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        counter++;

        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        context = this;

        arrContacts = createContactList();

        adapter = new MyAdapter(context, arrContacts);
        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(adapter);

        Log.d(TAG, "onCreate()");
    }

    private ArrayList<BaseAndroidModel> createContactList() {
        ArrayList<BaseAndroidModel> arrayContacts = new ArrayList<>();
        arrayContacts.add(new AndroidModel("Recycler View", ContactActivity.class));
        arrayContacts.add(new AndroidModel("Grid-Recycler-View", GridRvActivity.class));
        arrayContacts.add(new AndroidModel("Notification", NotificationActivity.class));
        arrayContacts.add(new AndroidModel(" Retrofit Api calling", MyApiActivity.class));
        arrayContacts.add(new AndroidModel(" OkHTTP Api calling", MyApiActivity.class));
        arrayContacts.add(new AndroidModel(" Fragment + Data passing", FragmentActivity.class));
        arrayContacts.add(new AndroidModel(" Fragment + callback", CallbackActivity.class));
        arrayContacts.add(new AndroidModel(" Permissions ", PermissionActivity.class));
        arrayContacts.add(new AndroidModel(" Student Mvc", StudentActivity.class));
        arrayContacts.add(new AndroidModel(" MVVM", SampleMVVM.class));
        arrayContacts.add(new AndroidModel(" MVVM + RETROFIT", ContactMVVMActivity.class));
        arrayContacts.add(new AndroidModel(" Room + APi calling", UserDetails.class));
        arrayContacts.add(new AndroidModel(" Http + API Calling", HttpConnectionActivity.class));
        arrayContacts.add(new AndroidModel(" Custom Font POC", FontActivity.class));
        arrayContacts.add(new AndroidModel(" Custom Font MVVM", FontActivity2.class));
        arrayContacts.add(new AndroidModel(" Dynamic Font-Download", DynamicFontActivity.class));
        arrayContacts.add(new BaseAndroidModel(" LOGIN-SIGNUP", new IntentLauncher(context, LoginActivity.class)));


        arrayContacts.add(new AndroidModel("Banner Using API + Containers + Dynamic", BannerActivity.class));
        arrayContacts.add(new AndroidModel(" Custom aspect Ratio control ON Camera 2", CameraActivity.class));
        arrayContacts.add(new AndroidModel(" Capture image in different Ratio", PIctureActivity.class));
        arrayContacts.add(new AndroidModel(" Dynamic Floating Action Button", FloatingActionButton.class));
        arrayContacts.add(new AndroidModel(" Dynamic Floating Button - Array ", DynamicFloatingButton.class));
        arrayContacts.add(new AndroidModel("New Jetpack Compose Feature", NewFeatureActivity.class));
        arrayContacts.add(new AndroidModel("Flip Book Poc", FlipBookActivity.class));
        arrayContacts.add(new AndroidModel("WEBVIEW BRIDGE", WebViewActivity.class));
        arrayContacts.add(new AndroidModel("WEBVIEW", SimpleWebViewActivity.class));
        arrayContacts.add(new AndroidModel("CUSTOM ACTIVITY", CustomActivity.class));
        arrayContacts.add(new AndroidModel("ANDROID ACTIVITY LIFECYCLE & INTENT", MainActivity2.class));
        arrayContacts.add(new AndroidModel("STATE CHANGE AND STATE RESTORATION", StateChangeActivity.class));
        arrayContacts.add(new AndroidModel("BACK STACK & TASK", MainBackActivity.class));
        arrayContacts.add(new AndroidModel("INTENT FILTER", IntentFilterActivity.class));
        arrayContacts.add(new AndroidModel("BROADCAST RECEIVER", BroadCastRecieverActivity.class));
        arrayContacts.add(new AndroidModel("CONTENT PROVIDER", ContentProviderActivity.class));
        arrayContacts.add(new AndroidModel("SERVICES", ServiceActivity.class));
        arrayContacts.add(new AndroidModel("THREADING - UI & MAIN THREAD", ThreadActivity.class));
        arrayContacts.add(new AndroidModel("GREETING FROM COMPOSE", GreetingActivity.class));
        arrayContacts.add(new AndroidModel("NAVIGATION FROM COMPOSE", NavigationActivity.class));
        arrayContacts.add(new AndroidModel("VIEWMODEL & STATE-FLOW", ViewModelActivity.class));
        arrayContacts.add(new AndroidModel("COROUTINES", CoroutineActivity.class));
        arrayContacts.add(new AndroidModel("JETPACK COMPOSE HUB", ComposeHubActivity.class));






//      arrayContacts.add(new AndroidModel("Banner Using API", CallbackActivity.class));


        arrayContacts.add(new BaseAndroidModel("Say Hello", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "Say Hello", Toast.LENGTH_SHORT).show();
            }
        }));

        return arrayContacts;
    }

    @Override
    protected void onStart() {
        super.onStart();
        counter++;
        Log.d(TAG, "onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        counter++;
        Log.d(TAG, String.valueOf(counter));
        Log.d(TAG, "onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause()");

    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop()");

    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart()");

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy()");

    }
}