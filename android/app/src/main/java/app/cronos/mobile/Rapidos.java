package app.cronos.mobile;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

/** Cola de recordatorios creados desde el widget. Se guardan aquí hasta que la app confirma que ya los tiene. */
public class Rapidos {
  static SharedPreferences sp(Context c) { return c.getSharedPreferences("rapidos", Context.MODE_PRIVATE); }

  static synchronized String leer(Context c) { return sp(c).getString("q", "[]"); }

  static synchronized boolean agregar(Context c, String titulo, long t) {
    try {
      JSONArray a = new JSONArray(leer(c));
      long ahora = System.currentTimeMillis();
      String id = "w" + Long.toString(ahora, 36);
      a.put(new JSONObject().put("id", id).put("title", titulo).put("dueAt", t).put("createdAt", ahora));
      // commit (no apply): la ventana se cierra justo después y no puede perderse
      return sp(c).edit().putString("q", a.toString()).commit();
    } catch (Exception e) { return false; }
  }

  static synchronized void confirmar(Context c, String idsJson) {
    try {
      JSONArray ok = new JSONArray(idsJson), a = new JSONArray(leer(c)), n = new JSONArray();
      for (int i = 0; i < a.length(); i++) {
        JSONObject o = a.getJSONObject(i);
        boolean listo = false;
        for (int k = 0; k < ok.length(); k++) if (ok.getString(k).equals(o.optString("id"))) listo = true;
        if (!listo) n.put(o);
      }
      sp(c).edit().putString("q", n.toString()).commit();
    } catch (Exception e) { }
  }
}
