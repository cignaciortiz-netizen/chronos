package app.cronos.mobile;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/** Ventana flotante: escribir (o dictar), elegir cuándo y guardar. No carga la app. */
public class RapidoActivity extends Activity implements View.OnClickListener, TextView.OnEditorActionListener,
    DatePickerDialog.OnDateSetListener, TimePickerDialog.OnTimeSetListener {
  private EditText texto;
  private TextView[] chips;
  private long[] horas = new long[4];
  private int sel = 0;

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    setContentView(R.layout.rapido);
    getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
    getWindow().setGravity(Gravity.BOTTOM);
    getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
    texto = (EditText) findViewById(R.id.texto);
    texto.setOnEditorActionListener(this);
    chips = new TextView[]{(TextView) findViewById(R.id.c1), (TextView) findViewById(R.id.c2), (TextView) findViewById(R.id.c3), (TextView) findViewById(R.id.c4)};
    horas[0] = System.currentTimeMillis() + 3600000L;
    Calendar h = aLas(0, 19);
    if (h.getTimeInMillis() < System.currentTimeMillis() + 3600000L) { h = aLas(0, 22); chips[1].setText("Hoy 22:00"); }
    if (h.getTimeInMillis() < System.currentTimeMillis() + 600000L) chips[1].setVisibility(View.GONE);
    horas[1] = h.getTimeInMillis();
    horas[2] = aLas(1, 9).getTimeInMillis();
    for (TextView t : chips) t.setOnClickListener(this);
    findViewById(R.id.guardar).setOnClickListener(this);
    findViewById(R.id.mic).setOnClickListener(this);
    if (b != null) { sel = b.getInt("sel"); long x = b.getLong("x"); if (x > 0) otra(x); }
    pintar();
    texto.requestFocus();
  }

  @Override protected void onSaveInstanceState(Bundle o) { super.onSaveInstanceState(o); o.putInt("sel", sel); o.putLong("x", horas[3]); }

  private Calendar aLas(int dias, int hora) {
    Calendar c = Calendar.getInstance();
    c.add(Calendar.DAY_OF_MONTH, dias);
    c.set(Calendar.HOUR_OF_DAY, hora); c.set(Calendar.MINUTE, 0); c.set(Calendar.SECOND, 0); c.set(Calendar.MILLISECOND, 0);
    return c;
  }

  private void pintar() {
    for (int i = 0; i < chips.length; i++) {
      chips[i].setBackgroundResource(i == sel ? R.drawable.chip_on : R.drawable.chip);
      chips[i].setTextColor(i == sel ? 0xFF1A1006 : 0xFFD8D0C5);
    }
  }

  private String cuando(long t) { return new SimpleDateFormat("EEE d MMM, HH:mm", new Locale("es", "CL")).format(t); }

  private void otra(long t) { horas[3] = t; chips[3].setText(cuando(t)); }

  @Override public void onClick(View v) {
    int id = v.getId();
    if (id == R.id.guardar) { guardar(); return; }
    if (id == R.id.mic) { dictar(); return; }
    for (int i = 0; i < 3; i++) if (v == chips[i]) { sel = i; pintar(); return; }
    Calendar c = Calendar.getInstance();
    if (horas[3] > 0) c.setTimeInMillis(horas[3]); else c.add(Calendar.DAY_OF_MONTH, 1);
    DatePickerDialog d = new DatePickerDialog(this, this, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
    d.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
    d.show();
  }

  private int[] fecha = new int[3];

  @Override public void onDateSet(DatePicker p, int y, int m, int d) {
    fecha = new int[]{y, m, d};
    new TimePickerDialog(this, this, 9, 0, true).show();
  }

  @Override public void onTimeSet(TimePicker p, int h, int m) {
    Calendar c = Calendar.getInstance();
    c.set(fecha[0], fecha[1], fecha[2], h, m, 0);
    c.set(Calendar.MILLISECOND, 0);
    if (c.getTimeInMillis() <= System.currentTimeMillis()) { Toast.makeText(this, "Esa hora ya pasó", Toast.LENGTH_SHORT).show(); return; }
    otra(c.getTimeInMillis());
    sel = 3;
    pintar();
  }

  private void dictar() {
    try {
      Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
      i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
      i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-CL");
      startActivityForResult(i, 5);
    } catch (Exception e) { Toast.makeText(this, "Usa el micrófono del teclado", Toast.LENGTH_SHORT).show(); }
  }

  @Override protected void onActivityResult(int req, int res, Intent data) {
    if (req != 5 || res != RESULT_OK || data == null) return;
    ArrayList<String> r = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
    if (r == null || r.isEmpty()) return;
    String prev = texto.getText().toString().trim();
    texto.setText(prev.length() > 0 ? prev + " " + r.get(0) : r.get(0));
    texto.setSelection(texto.length());
  }

  @Override public boolean onEditorAction(TextView v, int actionId, KeyEvent ev) {
    if (actionId == EditorInfo.IME_ACTION_DONE || (ev != null && ev.getAction() == KeyEvent.ACTION_DOWN)) { guardar(); return true; }
    return false;
  }

  private void guardar() {
    String s = texto.getText().toString().trim();
    if (s.length() == 0) { texto.setError("Escribe qué recordar"); return; }
    long t = sel == 0 ? System.currentTimeMillis() + 3600000L : horas[sel];
    if (!Rapidos.agregar(getApplicationContext(), s, t)) { Toast.makeText(this, "No se pudo guardar", Toast.LENGTH_LONG).show(); return; }
    Alarmas.programar(getApplicationContext());
    Toast.makeText(this, "✓ Te aviso " + cuando(t), Toast.LENGTH_LONG).show();
    finish();
  }
}
