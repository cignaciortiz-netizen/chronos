package app.cronos.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Tras reiniciar el teléfono (o actualizar la app) vuelve a programar los avisos guardados. */
public class ArranqueReceiver extends BroadcastReceiver {
  @Override
  public void onReceive(Context c, Intent i) { Alarmas.programar(c); }
}
