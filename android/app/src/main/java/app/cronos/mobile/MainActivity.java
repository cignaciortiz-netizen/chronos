package app.cronos.mobile;

import android.Manifest;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.app.Notification;

/** Cron OS: envoltorio de la web (siempre carga la versión publicada) con avisos nativos. */
public class MainActivity extends Activity {
  static final String URL = "https://cignaciortiz-netizen.github.io/chronos/";
  static final String CH = "cronos_avisos";
  WebView web;
  int nid = 1;

  // Reemplaza la API de notificaciones web por avisos nativos de Android
  public static final String JS =
    "(function(){if(window.__cronosNative)return;window.__cronosNative=1;"
  + "var N=function(t,o){o=o||{};try{AndroidBridge.aviso(String(t),String(o.body||''),String(o.tag||''));}catch(e){}};"
  + "N.permission='granted';N.requestPermission=function(c){if(c)c('granted');return Promise.resolve('granted');};"
  + "window.Notification=N;"
  + "if(window.ServiceWorkerRegistration){ServiceWorkerRegistration.prototype.showNotification=function(t,o){N(t,o);return Promise.resolve();};}"
  + "})();";

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().setStatusBarColor(Color.parseColor("#0c0a09"));
    getWindow().setNavigationBarColor(Color.parseColor("#0c0a09"));
    if (Build.VERSION.SDK_INT >= 26) {
      NotificationChannel c = new NotificationChannel(CH, "Avisos de Cron OS", NotificationManager.IMPORTANCE_HIGH);
      ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(c);
    }
    if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED)
      requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
    web = new WebView(this);
    web.setBackgroundColor(Color.parseColor("#0c0a09"));
    setContentView(web);
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setTextZoom(100);
    s.setDatabaseEnabled(true);
    s.setMediaPlaybackRequiresUserGesture(false);
    s.setCacheMode(WebSettings.LOAD_DEFAULT);
    web.addJavascriptInterface(new Bridge(this), "AndroidBridge");
    web.setWebChromeClient(new WebChromeClient());
    web.setWebViewClient(new Cliente(this));
    if (b != null) web.restoreState(b); else web.loadUrl(URL);
  }

  void show(String title, String body, String tag) {
    Intent i = new Intent(this, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
    PendingIntent pi = PendingIntent.getActivity(this, 0, i, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
    Notification.Builder nb = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(this, CH) : new Notification.Builder(this);
    nb.setSmallIcon(R.drawable.ic_notif).setContentTitle(title).setContentText(body).setContentIntent(pi).setAutoCancel(true);
    if (Build.VERSION.SDK_INT < 26) nb.setPriority(Notification.PRIORITY_HIGH).setDefaults(Notification.DEFAULT_ALL);
    int id = (tag != null && tag.length() > 0) ? tag.hashCode() : nid++;
    ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).notify(id, nb.build());
  }

  @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); web.saveState(o); }
  @Override public void onBackPressed() { if (web.canGoBack()) web.goBack(); else super.onBackPressed(); }
  // No se pausa la web al pasar a segundo plano para que los recordatorios sigan sonando
  @Override protected void onPause() { super.onPause(); }
}
