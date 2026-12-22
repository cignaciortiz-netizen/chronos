package app.cronos.mobile;

import android.content.Intent;
import android.graphics.Bitmap;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class Cliente extends WebViewClient {
  private final MainActivity a;
  Cliente(MainActivity a) { this.a = a; }
  @Override public void onPageStarted(WebView v, String u, Bitmap f) { v.evaluateJavascript(MainActivity.JS, null); }
  @Override public void onPageFinished(WebView v, String u) { v.evaluateJavascript(MainActivity.JS, null); }
  @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
    String h = r.getUrl().getHost();
    if (h != null && (h.endsWith("github.io") || h.endsWith("supabase.co"))) return false;
    a.startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl()));
    return true;
  }
}
