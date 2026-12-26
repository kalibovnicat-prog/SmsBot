package com.example.smsiletici;
import android.app.*;
import android.content.*;

class Status {
    static SharedPreferences prefs(Context c) { return c.getSharedPreferences("ayar", Context.MODE_PRIVATE); }

    static void update(Context c) {
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel("durum", "İletme durumu", NotificationManager.IMPORTANCE_DEFAULT));
        if (!prefs(c).getBoolean("aktif", false)) { nm.cancel(1); return; }
        PendingIntent open = PendingIntent.getActivity(c, 0, new Intent(c, MainActivity.class), PendingIntent.FLAG_IMMUTABLE);
        nm.notify(1, new Notification.Builder(c, "durum")
            .setSmallIcon(android.R.drawable.ic_dialog_email)
            .setContentTitle("SMS iletme AÇIK (Telegram)")
            .setContentText("Mesajlar Telegram'a iletiliyor")
            .setContentIntent(open).setOngoing(true).setOnlyAlertOnce(true).build());
    }
}
