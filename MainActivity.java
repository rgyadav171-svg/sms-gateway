package com.smsgateway.app;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private static final int SMS_PERMISSION_CODE = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Screen hamesha on rakhna
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings ws = webView.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setAllowFileAccess(true);
        ws.setCacheMode(WebSettings.LOAD_DEFAULT);
        ws.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);

        // Java <-> JS bridge
        webView.addJavascriptInterface(new SmsBridge(), "AndroidSMS");

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.evaluateJavascript("window.hasNativeBridge = true;", null);
            }
        });

        webView.loadUrl("file:///android_asset/index.html");

        // SMS permission maango
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                new String[]{Manifest.permission.SEND_SMS}, SMS_PERMISSION_CODE);
        }
    }

    public class SmsBridge {

        @JavascriptInterface
        public boolean send(String phone, String message) {
            if (ContextCompat.checkSelfPermission(MainActivity.this,
                    Manifest.permission.SEND_SMS) != PackageManager.PERMISSION_GRANTED) {
                toast("SMS permission nahi hai!");
                return false;
            }
            try {
                phone = phone.trim().replaceAll("[^+0-9]", "");
                SmsManager sm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                    ? getSystemService(SmsManager.class)
                    : SmsManager.getDefault();

                if (message.length() > 160) {
                    ArrayList<String> parts = sm.divideMessage(message);
                    sm.sendMultipartTextMessage(phone, null, parts, null, null);
                } else {
                    sm.sendTextMessage(phone, null, message, null, null);
                }
                toast("SMS bheja → " + phone);
                return true;
            } catch (Exception e) {
                toast("SMS Error: " + e.getMessage());
                return false;
            }
        }

        @JavascriptInterface
        public String getVersion() { return "1.0.0"; }
    }

    private void toast(final String msg) {
        runOnUiThread(() ->
            Toast.makeText(MainActivity.this, msg, Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onRequestPermissionsResult(int code,
            @NonNull String[] perms, @NonNull int[] results) {
        super.onRequestPermissionsResult(code, perms, results);
        if (code == SMS_PERMISSION_CODE) {
            String msg = (results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED)
                ? "✅ SMS permission mili!" : "❌ SMS permission deny kiya!";
            Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true); // App band na ho, background mein jaye
    }
}
