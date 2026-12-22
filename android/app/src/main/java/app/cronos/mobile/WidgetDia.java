package app.cronos.mobile;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;

public class WidgetDia extends AppWidgetProvider {
  static final String MARCAR = "app.cronos.mobile.MARCAR";
  @Override public void onUpdate(Context c, AppWidgetManager m, int[] ids) { Pintor.dia(c, m, ids); }
  @Override public void onReceive(Context c, Intent i) {
    if (MARCAR.equals(i.getAction())) { String k = i.getStringExtra("k"); if (k != null) Datos.marcar(c, k); return; }
    super.onReceive(c, i);
  }
}
