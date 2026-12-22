package app.cronos.mobile;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.Typeface;

/** Dibuja el anillo de avance (ámbar sobre fondo oscuro) como imagen. */
public class Anillo {
  static Bitmap dibujar(int px, int pct, String centro) {
    Bitmap b = Bitmap.createBitmap(px, px, Bitmap.Config.ARGB_8888);
    Canvas c = new Canvas(b);
    float w = px * 0.105f, m = w / 2f + px * 0.02f;
    RectF r = new RectF(m, m, px - m, px - m);
    Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(w); p.setStrokeCap(Paint.Cap.ROUND);
    p.setColor(0x24FFFFFF); c.drawArc(r, 0, 360, false, p);
    if (pct > 0) {
      c.save(); c.rotate(-90, px / 2f, px / 2f);
      p.setShader(new SweepGradient(px / 2f, px / 2f, new int[]{0xFFC46A0A, 0xFFFFB23D, 0xFFFFD58A, 0xFFFFB23D}, new float[]{0f, 0.45f, 0.95f, 1f}));
      c.drawArc(r, 0, Math.max(3, Math.min(360, pct * 3.6f)), false, p); c.restore();
    }
    Paint t = new Paint(Paint.ANTI_ALIAS_FLAG);
    t.setColor(0xFFF5F0E8); t.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD)); t.setTextAlign(Paint.Align.CENTER);
    t.setTextSize(px * (centro.length() > 3 ? 0.25f : 0.30f));
    c.drawText(centro, px / 2f, px / 2f + t.getTextSize() * 0.34f, t);
    return b;
  }
}
