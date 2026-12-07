// Genera index.html (minificado) a partir de app.html (fuente).
// Uso: node build.js <ruta-repo> (desde agente/: node build.js ..) [--out <archivo>]
const fs = require('fs');
const path = require('path');
const { minify } = require('terser');
const CleanCSS = require('clean-css');

(async () => {
  const repo = process.argv[2];
  if (!repo) { console.error('Uso: node build.js <ruta-repo> (desde agente/: node build.js ..) [--out archivo]'); process.exit(1); }
  const oi = process.argv.indexOf('--out');
  const outFile = oi > -1 ? process.argv[oi + 1] : path.join(repo, 'index.html');
  const src = fs.readFileSync(path.join(repo, 'app.html'), 'utf8');

  const s0 = src.indexOf('<style>'), s1 = src.indexOf('</style>');
  const j0 = src.lastIndexOf('<script>'), j1 = src.lastIndexOf('</script>');
  if (s0 < 0 || s1 < 0 || j0 < 0 || j1 < 0) throw new Error('No encontré <style> o <script> en app.html');

  const css = new CleanCSS({ level: 1 }).minify(src.slice(s0 + 7, s1));
  if (css.errors.length) throw new Error('CSS: ' + css.errors.join('; '));
  const js = await minify(src.slice(j0 + 8, j1), { compress: true, mangle: true, format: { comments: false } });
  if (js.error) throw js.error;

  const out = src.slice(0, s0 + 7) + css.styles + src.slice(s1, j0 + 8) + js.code + src.slice(j1);
  const stamp = new Date().toLocaleString('sv-SE', { timeZone: 'America/Santiago' }).slice(5, 16).replace(' ', ' ');
  fs.writeFileSync(outFile, out.split('__BUILD__').join(stamp));
  console.log('OK', outFile, out.length, 'bytes');
})().catch(e => { console.error('ERROR', e.message || e); process.exit(1); });
