package app.cronos.mobile;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class AlarmaReceiver extends BroadcastReceiver {
  @Override
  public void onReceive(Context c, Intent in) {
    String id = in.getStringExtra("i"), n = in.getStringExtra("n"), b = in.getStringExtra("b");
    NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
    if (Build.VERSION.SDK_INT >= 26)
      nm.createNotificationChannel(new NotificationChannel(MainActivity.CH, "Avisos de Cron OS", NotificationManager.IMPORTANCE_HIGH));
    Intent open = new Intent(c, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
    PendingIntent pi = PendingIntent.getActivity(c, 0, open, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
    Notification.Builder nb = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, MainActivity.CH) : new Notification.Builder(c);
    nb.setSmallIcon(R.drawable.ic_notif).setContentTitle(n).setContentText(b).setContentIntent(pi).setAutoCancel(true);
    if (Build.VERSION.SDK_INT < 26) nb.setPriority(Notification.PRIORITY_HIGH).setDefaults(Notification.DEFAULT_ALL);
    nm.notify(id == null ? 0 : id.hashCode(), nb.build());
  }
}
