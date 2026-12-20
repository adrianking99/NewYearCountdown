package com.adrianking.newyear;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.JavascriptInterface;
import android.content.Intent;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(android.graphics.Color.rgb(8, 12, 28));
        getWindow().setNavigationBarColor(android.graphics.Color.rgb(8, 12, 28));
        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        webView.addJavascriptInterface(new ShareBridge(), "Android");
        webView.setBackgroundColor(android.graphics.Color.rgb(8, 12, 28));
        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    public class ShareBridge {
        @JavascriptInterface
        public void share(String message) {
            runOnUiThread(() -> {
                Intent sendIntent = new Intent(Intent.ACTION_SEND);
                sendIntent.setType("text/plain");
                sendIntent.putExtra(Intent.EXTRA_TEXT, message);
                startActivity(Intent.createChooser(sendIntent, "Share New Year wishes"));
            });
        }
    }

    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
