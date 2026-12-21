package com.heroacademy.hisham;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.view.View;
import android.view.WindowManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;

public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
  web = new WebView(this);
  web.setBackgroundColor(0xFFFFFFFF);
  web.setWebViewClient(new WebViewClient() {
   @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
    if(url.startsWith("file:///android_asset/") || url.startsWith("about:")) return false;
    return true;
   }
  });
  web.setWebChromeClient(new WebChromeClient());
  WebSettings settings=web.getSettings();
  settings.setJavaScriptEnabled(true);
  settings.setDomStorageEnabled(true);
  settings.setDatabaseEnabled(true);
  settings.setAllowFileAccess(true);
  settings.setAllowContentAccess(false);
  settings.setAllowFileAccessFromFileURLs(false);
  settings.setAllowUniversalAccessFromFileURLs(false);
  settings.setBuiltInZoomControls(false);
  settings.setDisplayZoomControls(false);
  settings.setDefaultTextEncodingName("UTF-8");
  web.setOverScrollMode(View.OVER_SCROLL_NEVER);
  setContentView(web);
  web.loadUrl("file:///android_asset/index.html");
 }
 @Override public void onBackPressed() {if(web!=null && web.canGoBack())web.goBack();else super.onBackPressed();}
 @Override protected void onDestroy() {if(web!=null)web.destroy();super.onDestroy();}
}
