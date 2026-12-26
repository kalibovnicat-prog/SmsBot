package com.example.smsiletici;
import android.app.NotificationManager;
import android.content.*;
import android.provider.Telephony;
import android.telephony.SmsMessage;

public class SmsReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        if (!Telephony.Sms.Intents.SMS_RECEIVED_ACTION.equals(i.getAction())) return;
        if (!Status.prefs(c).getBoolean("aktif", false)) return;
        if (!c.getSystemService(NotificationManager.class).areNotificationsEnabled()) return;

        StringBuilder body = new StringBuilder();
        String from = "";
        for (SmsMessage m : Telephony.Sms.Intents.getMessagesFromIntent(i)) {
            from = m.getDisplayOriginatingAddress();
            body.append(m.getDisplayMessageBody());
        }
        Telegram.send(c, "Gönderen: " + from + "\n\n" + body);
    }
}
