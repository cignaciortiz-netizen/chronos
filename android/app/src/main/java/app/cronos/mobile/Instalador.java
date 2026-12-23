package app.cronos.mobile;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;

public class Instalador extends BroadcastReceiver {
  @Override
  public void onReceive(Context c, Intent i) {
    int st = i.getIntExtra(PackageInstaller.EXTRA_STATUS, -1);
    if (st == PackageInstaller.STATUS_PENDING_USER_ACTION) {
      Intent conf = (Intent) i.getParcelableExtra(Intent.EXTRA_INTENT);
      if (conf != null) { conf.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); c.startActivity(conf); }
    }
  }
}
