package com.ferrytech.android_poc.activity.IntentFilter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class AirPlaneBroadCastReciever extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
           if(intent!= null && intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())){
                 boolean isAirPLaneModeOn = intent.getBooleanExtra("state", false);
                 
                 if(isAirPLaneModeOn){
                     Toast.makeText(context, "Airplane mode ON", Toast.LENGTH_SHORT).show();
                 }else{
                     Toast.makeText(context, "Airplane mode OFF", Toast.LENGTH_SHORT).show();
                 }
           }
    }
}
