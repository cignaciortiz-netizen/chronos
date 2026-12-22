package app.cronos.mobile;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.RemoteViews;
import org.json.JSONArray;
import org.json.JSONObject;

/** Arma lo que muestran los dos widgets. */
public class Pintor {
  static PendingIntent abrir(Context c) {
    Intent i = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
    return PendingIntent.getActivity(c, 7, i, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
  }

  static PendingIntent marcar(Context c, String k) {
    Intent i = new Intent(c, WidgetDia.class).setAction(WidgetDia.MARCAR).setData(Uri.parse("cronos://marcar/" + Uri.encode(k))).putExtra("k", k);
    return PendingIntent.getBroadcast(c, k.hashCode(), i, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
  }

  static void dia(Context c, AppWidgetManager m, int[] ids) {
    JSONObject o = Datos.leer(c);
    for (int id : ids) {
      RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_dia);
      v.setOnClickPendingIntent(R.id.raiz, abrir(c));
      int[] f = {R.id.f1, R.id.f2, R.id.f3}, ck = {R.id.c1, R.id.c2, R.id.c3}, nm = {R.id.n1, R.id.n2, R.id.n3};
      for (int x : f) v.setViewVisibility(x, View.GONE);
      v.setViewVisibility(R.id.vacio, View.GONE);
      if (o == null) {
        v.setImageViewBitmap(R.id.anillo, Anillo.dibujar(260, 0, "0%"));
        v.setTextViewText(R.id.cuenta, "");
        v.setViewVisibility(R.id.vacio, View.VISIBLE); v.setTextViewText(R.id.vacio, "Abre Cron OS una vez para cargar tu día");
      } else {
        int p = o.optInt("p"), dn = o.optInt("dn"), tot = o.optInt("tot");
        v.setImageViewBitmap(R.id.anillo, Anillo.dibujar(260, p, p + "%"));
        v.setTextViewText(R.id.cuenta, dn + " de " + tot + " hechas");
        JSONArray t = o.optJSONArray("t");
        int n = t == null ? 0 : Math.min(3, t.length());
        if (Datos.viejo(c)) { v.setViewVisibility(R.id.vacio, View.VISIBLE); v.setTextViewText(R.id.vacio, "Abre Cron OS para actualizar tu día"); n = 0; }
        else if (n == 0) { v.setViewVisibility(R.id.vacio, View.VISIBLE); v.setTextViewText(R.id.vacio, tot > 0 ? "¡Día completo! 🎉" : "Hoy no tienes misiones"); }
        for (int i = 0; i < n; i++) {
          JSONObject q = t.optJSONObject(i); if (q == null) continue;
          v.setViewVisibility(f[i], View.VISIBLE);
          v.setTextViewText(nm[i], q.optString("n"));
          v.setOnClickPendingIntent(ck[i], marcar(c, q.optString("k")));
        }
      }
      m.updateAppWidget(id, v);
    }
  }

  static void anillo(Context c, AppWidgetManager m, int[] ids) {
    JSONObject o = Datos.leer(c);
    for (int id : ids) {
      RemoteViews v = new RemoteViews(c.getPackageName(), R.layout.widget_anillo);
      v.setOnClickPendingIntent(R.id.raiz, abrir(c));
      if (o == null) { v.setImageViewBitmap(R.id.anillo, Anillo.dibujar(300, 0, "0%")); v.setTextViewText(R.id.l1, "Cron OS"); v.setTextViewText(R.id.l2, "Ábrela para cargar tu día"); }
      else {
        int p = o.optInt("p");
        v.setImageViewBitmap(R.id.anillo, Anillo.dibujar(300, p, p + "%"));
        v.setTextViewText(R.id.l1, o.optInt("dn") + " de " + o.optInt("tot") + " misiones");
        int fo = o.optInt("f");
        v.setTextViewText(R.id.l2, Datos.viejo(c) ? "Abre la app para actualizar" : (fo > 0 ? fo + " min de foco hoy" : "Aún sin foco hoy"));
      }
      m.updateAppWidget(id, v);
    }
  }
}
