package app.cronos.mobile;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

/** Guarda el resumen del día que manda la web y las marcas hechas desde los widgets. */
public class Datos {
  static SharedPreferences sp(Context c) { return c.getSharedPreferences("widgets", Context.MODE_PRIVATE); }

  static void guardar(Context c, String json) {
    sp(c).edit().putString("j", json).putLong("ts", System.currentTimeMillis()).apply();
    refrescar(c);
  }

  static JSONObject leer(Context c) {
    try { String j = sp(c).getString("j", null); return j == null ? null : new JSONObject(j); } catch (Exception e) { return null; }
  }

  static boolean viejo(Context c) { return System.currentTimeMillis() - sp(c).getLong("ts", 0) > 20L * 3600 * 1000; }

  /** Marca una tarea desde el widget: la anota para la web y actualiza el resumen al instante. */
  static void marcar(Context c, String k) {
    try {
      JSONArray p = new JSONArray(sp(c).getString("p", "[]")); p.put(k);
      JSONObject o = leer(c); SharedPreferences.Editor ed = sp(c).edit().putString("p", p.toString());
      if (o != null) {
        JSONArray t = o.optJSONArray("t"), n = new JSONArray();
        boolean hubo = false;
        if (t != null) for (int i = 0; i < t.length(); i++) { if (!hubo && k.equals(t.getJSONObject(i).optString("k"))) hubo = true; else n.put(t.get(i)); }
        if (hubo) {
          int tot = o.optInt("tot"), dn = Math.min(tot, o.optInt("dn") + 1);
          o.put("t", n).put("dn", dn).put("p", tot > 0 ? Math.round(dn * 100f / tot) : 0);
          ed.putString("j", o.toString());
        }
      }
      ed.apply();
    } catch (Exception e) { }
    refrescar(c);
  }

  static String pendientes(Context c) {
    String p = sp(c).getString("p", "[]"); sp(c).edit().remove("p").apply(); return p;
  }

  static void refrescar(Context c) {
    AppWidgetManager m = AppWidgetManager.getInstance(c);
    int[] a = m.getAppWidgetIds(new ComponentName(c, WidgetDia.class));
    if (a.length > 0) Pintor.dia(c, m, a);
    int[] b = m.getAppWidgetIds(new ComponentName(c, WidgetAnillo.class));
    if (b.length > 0) Pintor.anillo(c, m, b);
  }
}
