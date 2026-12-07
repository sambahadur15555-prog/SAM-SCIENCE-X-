package com.samlab.sciencelab;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.JavascriptInterface;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.Context;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private WebView webView;
    private ProgressDb db;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(5, 12, 15));
        getWindow().setNavigationBarColor(Color.rgb(5, 12, 15));
        getWindow().getDecorView().setSystemUiVisibility(0);
        db = new ProgressDb(this);
        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(5, 12, 15));
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAllowContentAccess(true);
        webView.addJavascriptInterface(new Bridge(), "SamNative");
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url.startsWith("https://") || url.startsWith("http://")) {
                    openExternal(url);
                    return true;
                }
                return false;
            }
        });
        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    private void openExternal(String url) {
        try {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(i);
        } catch (Exception e) {
            Toast.makeText(this, "No app found to open this link.", Toast.LENGTH_SHORT).show();
        }
    }

    public class Bridge {
        @JavascriptInterface public void saveProgress(String key, int value) {
            db.save(key, value);
        }
        @JavascriptInterface public int getProgress(String key) {
            return db.get(key);
        }
        @JavascriptInterface public void openUrl(String url) {
            if (url == null) return;
            if (url.startsWith("https://") || url.startsWith("http://")) {
                runOnUiThread(() -> openExternal(url));
            }
        }
        @JavascriptInterface public String appVersion() { return "1.0.0"; }
    }

    @Override public void onBackPressed() {
        if (webView != null) {
            webView.evaluateJavascript("window.samGoBack && window.samGoBack()", null);
        } else {
            super.onBackPressed();
        }
    }

    static class ProgressDb extends SQLiteOpenHelper {
        ProgressDb(Context c) { super(c, "sam_science_x.db", null, 1); }
        @Override public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE progress (k TEXT PRIMARY KEY, v INTEGER NOT NULL)");
        }
        @Override public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {}
        synchronized void save(String key, int value) {
            android.content.ContentValues cv = new android.content.ContentValues();
            cv.put("k", key); cv.put("v", value);
            getWritableDatabase().insertWithOnConflict("progress", null, cv, SQLiteDatabase.CONFLICT_REPLACE);
        }
        synchronized int get(String key) {
            android.database.Cursor c = getReadableDatabase().rawQuery("SELECT v FROM progress WHERE k=?", new String[]{key});
            try { return c.moveToFirst() ? c.getInt(0) : 0; } finally { c.close(); }
        }
    }
}
