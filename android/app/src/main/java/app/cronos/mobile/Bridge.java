package app.cronos.mobile;

import android.webkit.JavascriptInterface;

public class Bridge {
  private final MainActivity a;
  Bridge(MainActivity a) { this.a = a; }
  @JavascriptInterface
  public void aviso(String title, String body, String tag) { a.show(title, body, tag); }
}
