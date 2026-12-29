package app.cronos.mobile;

import android.webkit.JavascriptInterface;

public class Bridge {
  private final MainActivity a;
  Bridge(MainActivity a) { this.a = a; }
  @JavascriptInterface
  public void aviso(String title, String body, String tag) { if (!Alarmas.duplicado(a, title, body)) a.show(title, body, tag); }
  @JavascriptInterface
  public void widget(String json) { Datos.guardar(a.getApplicationContext(), json); }
  @JavascriptInterface
  public void programar(String json) { Alarmas.guardar(a.getApplicationContext(), json); }
  @JavascriptInterface
  public boolean alarmasExactas() {
    if (android.os.Build.VERSION.SDK_INT < 31) return true;
    return ((android.app.AlarmManager) a.getSystemService(android.content.Context.ALARM_SERVICE)).canScheduleExactAlarms();
  }
  @JavascriptInterface
  public void permisoAlarmas() {
    if (android.os.Build.VERSION.SDK_INT < 31) return;
    android.content.Intent i = new android.content.Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, android.net.Uri.parse("package:" + a.getPackageName()));
    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK); a.startActivity(i);
  }
  @JavascriptInterface
  public int version() {
    try { return a.getPackageManager().getPackageInfo(a.getPackageName(), 0).versionCode; } catch (Exception e) { return 0; }
  }
  @JavascriptInterface
  public boolean puedeInstalar() {
    return android.os.Build.VERSION.SDK_INT < 26 || a.getPackageManager().canRequestPackageInstalls();
  }
  @JavascriptInterface
  public void permisoInstalar() {
    android.content.Intent i = new android.content.Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, android.net.Uri.parse("package:" + a.getPackageName()));
    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK); a.startActivity(i);
  }
  @JavascriptInterface
  public void actualizar(String url) { new Thread(new Descarga(a, url)).start(); }
  @JavascriptInterface
  public String pendientes() { return Datos.pendientes(a.getApplicationContext()); }
  @JavascriptInterface
  public String rapidos() { return Rapidos.leer(a.getApplicationContext()); }
  @JavascriptInterface
  public void rapidosOk(String ids) { Rapidos.confirmar(a.getApplicationContext(), ids); }
}
