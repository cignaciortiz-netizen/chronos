package app.cronos.mobile;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import org.json.JSONArray;
import org.json.JSONObject;

/** Programa avisos en el propio teléfono (AlarmManager): suenan con la app cerrada y sobreviven a reinicios. */
public class Alarmas {
  static SharedPreferences sp(Context c) { return c.getSharedPreferences("alarmas", Context.MODE_PRIVATE); }

  static void guardar(Context c, String json) {
    sp(c).edit().putString("lista", json).apply();
    programar(c);
  }

  static PendingIntent pi(Context c, String id, String n, String b, int flags) {
    Intent i = new Intent(c, AlarmaReceiver.class).setAction("app.cronos.mobile.ALARMA");
    i.putExtra("i", id).putExtra("n", n).putExtra("b", b);
    return PendingIntent.getBroadcast(c, id.hashCode(), i, flags | PendingIntent.FLAG_IMMUTABLE);
  }

  static void programar(Context c) {
    try {
      AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
      SharedPreferences s = sp(c);
      // 1) cancelar lo programado antes
      String prev = s.getString("ids", "");
      if (prev.length() > 0) for (String id : prev.split("\n")) {
        if (id.length() > 0) am.cancel(pi(c, id, "", "", PendingIntent.FLAG_UPDATE_CURRENT));
      }
      // 2) programar lo futuro (máx. 60)
      JSONArray a = new JSONArray(s.getString("lista", "[]"));
      // recordatorios del widget que la app todavía no recibe (mismo id que usará la web: no se duplican)
      JSONArray q = new JSONArray(Rapidos.leer(c));
      for (int k = q.length() - 1; k >= 0; k--) {
        JSONObject r = q.getJSONObject(k);
        a = primero(new JSONObject().put("i", "r" + r.getString("id")).put("t", r.getLong("dueAt")).put("n", r.getString("title")).put("b", "Recordatorio"), a);
      }
      long now = System.currentTimeMillis();
      boolean exacta = Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms();
      StringBuilder ids = new StringBuilder();
      int n = 0;
      for (int k = 0; k < a.length() && n < 60; k++) {
        JSONObject o = a.getJSONObject(k);
        long t = o.getLong("t");
        if (t <= now + 1000) continue;
        String id = o.getString("i");
        PendingIntent p = pi(c, id, o.optString("n"), o.optString("b"), PendingIntent.FLAG_UPDATE_CURRENT);
        if (exacta) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t, p);
        else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t, p);
        ids.append(id).append('\n');
        n++;
      }
      s.edit().putString("ids", ids.toString()).apply();
    } catch (Exception e) { /* nunca romper la app por un aviso */ }
  }

  /** Antepone un aviso (así nunca queda fuera del máximo de 60) y quita el repetido de la lista. */
  static JSONArray primero(JSONObject o, JSONArray a) throws org.json.JSONException {
    JSONArray n = new JSONArray().put(o);
    for (int i = 0; i < a.length(); i++) if (!o.getString("i").equals(a.getJSONObject(i).optString("i"))) n.put(a.get(i));
    return n;
  }

  /** ¿La web quiere mostrar un aviso que ya cubre una alarma nativa cercana? (evita duplicados) */
  static boolean duplicado(Context c, String title, String body) {
    try {
      JSONArray a = new JSONArray(sp(c).getString("lista", "[]"));
      long now = System.currentTimeMillis();
      String txt = ((title == null ? "" : title) + " " + (body == null ? "" : body)).toLowerCase();
      for (int k = 0; k < a.length(); k++) {
        JSONObject o = a.getJSONObject(k);
        String nm = o.optString("k", "").toLowerCase();
        if (nm.length() > 0 && Math.abs(o.getLong("t") - now) < 240000 && txt.contains(nm)) return true;
      }
    } catch (Exception e) { }
    return false;
  }
}
