package com.nabil.ninjawhatsapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class ProcessTextActivity extends Activity {
    private static final String MESSAGE = "السلام عليكم، معاكم مندوب نينجا، أنا موجود في الموقع";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        CharSequence selected = getIntent().getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT);
        String phone = normalizeSaudiMobile(selected == null ? "" : selected.toString());

        if (phone == null) {
            Toast.makeText(this, "حدد رقم جوال سعودي صحيحاً أولاً", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        try {
            String encodedMessage = URLEncoder.encode(MESSAGE, StandardCharsets.UTF_8.name());
            Uri uri = Uri.parse("https://wa.me/" + phone + "?text=" + encodedMessage);
            Intent whatsapp = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(whatsapp);
        } catch (Exception e) {
            Toast.makeText(this, "تعذر فتح واتساب", Toast.LENGTH_LONG).show();
        }
        finish();
    }

    private String normalizeSaudiMobile(String input) {
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c >= '0' && c <= '9') digits.append(c);
            else if (c >= '\u0660' && c <= '\u0669') digits.append((char) ('0' + c - '\u0660'));
            else if (c >= '\u06F0' && c <= '\u06F9') digits.append((char) ('0' + c - '\u06F0'));
        }
        String n = digits.toString();
        if (n.startsWith("00966")) n = n.substring(2);
        if (n.startsWith("966")) n = n.substring(3);
        if (n.startsWith("05") && n.length() == 10) n = n.substring(1);
        if (n.startsWith("5") && n.length() == 9) return "966" + n;
        return null;
    }
}
