package com.example.smsiletici;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class WhatsAppNotificationListener extends NotificationListenerService {
    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null) return;
        String packageName = sbn.getPackageName();
        if (!"com.whatsapp".equals(packageName)
                && !"com.whatsapp.w4b".equals(packageName)) return;
        if (!Status.prefs(this).getBoolean("aktif", false)) return;

        Notification notification = sbn.getNotification();
        if (notification == null) return;

        Bundle extras = notification.extras;
        CharSequence title = extras == null ? null : extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence text = extras == null ? null : extras.getCharSequence(Notification.EXTRA_TEXT);
        CharSequence bigText = extras == null ? null : extras.getCharSequence(Notification.EXTRA_BIG_TEXT);

        String message = bigText != null ? bigText.toString()
                : text != null ? text.toString() : "";
        if (message.trim().isEmpty()) return;

        String source = "WhatsApp";
        if ("com.whatsapp.w4b".equals(packageName)) source = "WhatsApp Business";
        if (title != null && !title.toString().trim().isEmpty()) {
            Telegram.send(this, source + " - " + title + "\n\n" + message);
        } else {
            Telegram.send(this, source + "\n\n" + message);
        }
    }
}
