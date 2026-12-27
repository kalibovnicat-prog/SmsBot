package com.example.smsiletici;
import android.Manifest;
import android.app.*;
import android.os.*;
import android.provider.Settings;
import android.widget.*;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 96, 48, 48);

        TextView info = new TextView(this);
        info.setText("Açıkken gelen SMS'ler Telegram'a otomatik iletilir.");

        Button test = new Button(this);
        test.setText("Test mesajı gönder");
        test.setOnClickListener(v -> {
            Telegram.send(this, "Test: SMS İletici bu sohbete bağlandı.");
            Toast.makeText(this, "Gönderildi, Telegram'ı kontrol edin", Toast.LENGTH_SHORT).show();
        });

        Button notificationAccess = new Button(this);
        notificationAccess.setText("WhatsApp bildirim izni ver");
        notificationAccess.setOnClickListener(v -> {
            startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));
            Toast.makeText(this, "WhatsApp bildirim erişimini etkinleştirin", Toast.LENGTH_LONG).show();
        });

        boolean configured = !BuildConfig.TELEGRAM_BOT_TOKEN.isEmpty()
                && !BuildConfig.TELEGRAM_CHAT_ID.isEmpty();
        if (!Status.prefs(this).contains("aktif") && configured) {
            Status.prefs(this).edit().putBoolean("aktif", true).apply();
        }

        Switch on = new Switch(this);
        on.setText("SMS iletme");
        on.setChecked(Status.prefs(this).getBoolean("aktif", false));
        on.setOnCheckedChangeListener((v, checked) -> {
            if (checked && !configured) {
                v.setChecked(false);
                Toast.makeText(this, "Telegram ayarları APK derlemesine eklenmemiş", Toast.LENGTH_SHORT).show();
                return;
            }
            Status.prefs(this).edit().putBoolean("aktif", checked).apply();
            Status.update(this);
        });

        root.addView(info); root.addView(test); root.addView(notificationAccess); root.addView(on);
        setContentView(root);
        requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS, "android.permission.POST_NOTIFICATIONS"}, 1);
    }
    @Override public void onRequestPermissionsResult(int r, String[] p, int[] g) { Status.update(this); }
}
