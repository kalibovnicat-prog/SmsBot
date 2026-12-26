package com.example.smsiletici;
import android.content.Context;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

class Telegram {
    static void send(Context c, String text) {
        new Thread(() -> {
            try {
                String token = Status.prefs(c).getString("token", "");
                String chatId = Status.prefs(c).getString("chatid", "");
                if (token.isEmpty() || chatId.isEmpty()) return;
                URL url = new URL("https://api.telegram.org/bot" + token + "/sendMessage");
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestMethod("POST");
                con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                con.setDoOutput(true);
                String data = "chat_id=" + URLEncoder.encode(chatId, "UTF-8")
                        + "&text=" + URLEncoder.encode(text, "UTF-8");
                try (OutputStream os = con.getOutputStream()) { os.write(data.getBytes(StandardCharsets.UTF_8)); }
                con.getResponseCode();
                con.disconnect();
            } catch (Exception ignored) {}
        }).start();
    }
}
