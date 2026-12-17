package com.nabil.ninjawhatsapp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import java.net.URLEncoder;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        try {
            CharSequence selected =
                getIntent().getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT);

            if (selected == null) {
                finish();
                return;
            }

            String number = selected.toString().replaceAll("[^0-9]", "");

            if (number.startsWith("05") && number.length() == 10) {
                number = "966" + number.substring(1);
            } else if (number.startsWith("5") && number.length() == 9) {
                number = "966" + number;
            }

            if (!number.matches("9665[0-9]{8}")) {
                Toast.makeText(this, "رقم جوال سعودي غير صحيح",
                    Toast.LENGTH_LONG).show();
                finish();
                return;
            }

            String message = "السلام عليكم، معاكم مندوب نينجا، أنا موجود في الموقع";
            String url = "https://wa.me/" + number +
                "?text=" + URLEncoder.encode(message, "UTF-8");

            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(this, "تعذر فتح واتساب",
                Toast.LENGTH_LONG).show();
        }

        finish();
    }
}
