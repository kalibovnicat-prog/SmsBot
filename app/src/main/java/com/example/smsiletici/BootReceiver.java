package com.example.smsiletici;
import android.content.*;

public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) { Status.update(c); }
}
