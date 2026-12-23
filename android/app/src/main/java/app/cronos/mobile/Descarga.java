package app.cronos.mobile;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/** Descarga el APK nuevo y se lo entrega al instalador del sistema (misma firma = se instala encima). */
public class Descarga implements Runnable {
  private final Context ctx; private final String url;
  Descarga(Context c, String u) { ctx = c.getApplicationContext(); url = u; }
  @Override
  public void run() {
    try {
      HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
      c.setConnectTimeout(15000); c.setReadTimeout(30000); c.connect();
      if (c.getResponseCode() != 200) return;
      PackageInstaller pi = ctx.getPackageManager().getPackageInstaller();
      PackageInstaller.SessionParams p = new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
      if (android.os.Build.VERSION.SDK_INT >= 31) p.setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_NOT_REQUIRED);
      int id = pi.createSession(p);
      PackageInstaller.Session s = pi.openSession(id);
      InputStream in = c.getInputStream();
      OutputStream out = s.openWrite("cron-os", 0, -1);
      byte[] b = new byte[16384]; int n;
      while ((n = in.read(b)) > 0) out.write(b, 0, n);
      s.fsync(out); out.close(); in.close();
      Intent it = new Intent(ctx, Instalador.class).setAction("app.cronos.mobile.INSTALAR");
      int fl = PendingIntent.FLAG_UPDATE_CURRENT | (android.os.Build.VERSION.SDK_INT >= 31 ? (1 << 25) : 0);
      s.commit(PendingIntent.getBroadcast(ctx, id, it, fl).getIntentSender());
    } catch (Exception e) { /* si falla, la app sigue funcionando; se reintenta luego */ }
  }
}
