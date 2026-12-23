package app.cronos.mobile;

import android.webkit.JavascriptInterface;

public class Bridge {
  private final MainActivity a;
  Bridge(MainActivity a) { this.a = a; }
  @JavascriptInterface
  public void aviso(String title, String body, String tag) { a.show(title, body, tag); }
  @JavascriptInterface
  public void widget(String json) { Datos.guardar(a.getApplicationContext(), json); }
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
}
