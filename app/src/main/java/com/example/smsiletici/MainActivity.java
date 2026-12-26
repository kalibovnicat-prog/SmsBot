package com.example.smsiletici;
import android.Manifest;
import android.app.*;
import android.os.*;
import android.text.InputType;
import android.widget.*;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 96, 48, 48);

        TextView info = new TextView(this);
        info.setText("Açıkken gelen TÜM SMS'ler (banka kodları dahil) aşağıdaki Telegram botu ile size iletilir. Bot token'ını ve chat id'nizi kimseyle paylaşmayın.");

        EditText token = new EditText(this);
        token.setHint("Bot Token (BotFather'dan)");
        token.setText(Status.prefs(this).getString("token", ""));

        EditText chatId = new EditText(this);
        chatId.setHint("Chat ID (örn: @userinfobot ile öğrenin)");
        chatId.setInputType(InputType.TYPE_CLASS_TEXT);
        chatId.setText(Status.prefs(this).getString("chatid", ""));

        Button test = new Button(this);
        test.setText("Test mesajı gönder");
        test.setOnClickListener(v -> {
            Status.prefs(this).edit()
                .putString("token", token.getText().toString().trim())
                .putString("chatid", chatId.getText().toString().trim())
                .apply();
            Telegram.send(this, "Test: SMS İletici bu sohbete bağlandı.");
            Toast.makeText(this, "Gönderildi, Telegram'ı kontrol edin", Toast.LENGTH_SHORT).show();
        });

        Switch on = new Switch(this);
        on.setText("SMS iletme");
        on.setChecked(Status.prefs(this).getBoolean("aktif", false));
        on.setOnCheckedChangeListener((v, checked) -> {
            String t = token.getText().toString().trim();
            String id = chatId.getText().toString().trim();
            if (checked && (t.isEmpty() || id.isEmpty())) { v.setChecked(false); Toast.makeText(this, "Önce token ve chat id girin", Toast.LENGTH_SHORT).show(); return; }
            Status.prefs(this).edit().putBoolean("aktif", checked).putString("token", t).putString("chatid", id).apply();
            token.setEnabled(!checked); chatId.setEnabled(!checked);
            Status.update(this);
        });
        token.setEnabled(!on.isChecked()); chatId.setEnabled(!on.isChecked());

        root.addView(info); root.addView(token); root.addView(chatId); root.addView(test); root.addView(on);
        setContentView(root);
        requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS, "android.permission.POST_NOTIFICATIONS"}, 1);
    }
    @Override public void onRequestPermissionsResult(int r, String[] p, int[] g) { Status.update(this); }
}
