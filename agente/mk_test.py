import io,sys
s=io.open(sys.argv[1],encoding='utf8').read()
mock='''<script>(function(){const of=window.fetch;window.__log=[];
window.fetch=async function(u,o){u=String(u);
 if(u.includes('/rest/v1/chronos')){
  const db=JSON.parse(localStorage.getItem('mock_remote')||'{}');
  if(o&&o.method==='POST'){const b=JSON.parse(o.body);db[b.user_id]={data:b.data,updated_at:b.updated_at};localStorage.setItem('mock_remote',JSON.stringify(db));window.__log.push(new Date().toISOString().slice(11,19)+' POST '+b.user_id.slice(-9));return new Response('',{status:201});}
  if(o&&o.method==='PATCH'){const q=decodeURIComponent(u),id=(q.match(/user_id=eq\.([^&]+)/)||[])[1],lte=(q.match(/updated_at=lte\.([^&]+)/)||[])[1],b=JSON.parse(o.body),row=db[id];
   let out=[];if(row&&(!lte||Date.parse(row.updated_at)<=Date.parse(lte))){db[id]={data:b.data,updated_at:b.updated_at};localStorage.setItem('mock_remote',JSON.stringify(db));out=[{updated_at:b.updated_at}];}
   return new Response(JSON.stringify(out),{status:200,headers:{'Content-Type':'application/json'}});}
  const m=u.match(/user_id=eq\.([^&]+)/);const id=decodeURIComponent(m[1]);const row=db[id];
  const out=row?[u.includes('select=updated_at')?{updated_at:row.updated_at}:row]:[];
  return new Response(JSON.stringify(out),{status:200,headers:{'Content-Type':'application/json'}});
 }
 if(u.includes('calendario_comentarios')){const cc=JSON.parse(localStorage.getItem('mock_cc')||'[]');const id=decodeURIComponent((u.match(/card_id=eq\\.([^&]+)/)||[])[1]||'');return new Response(JSON.stringify(cc.filter(c=>c.card_id===id)),{status:200,headers:{'Content-Type':'application/json'}});}
 if(u.includes('contenido_editorial')){
  let ce=JSON.parse(localStorage.getItem('mock_ce')||'[]');const m=(o&&o.method)||'GET';
  if(m==='GET'){const g=(u.match(/fecha=gte\\.([0-9-]+)/)||[])[1],l=(u.match(/fecha=lt\\.([0-9-]+)/)||[])[1];if(g)ce=ce.filter(c=>c.fecha>=g);if(l)ce=ce.filter(c=>c.fecha<l);return new Response(JSON.stringify(ce),{status:200,headers:{'Content-Type':'application/json'}});}
  const id=(u.match(/id=eq\.([^&]+)/)||[])[1];
  if(m==='PATCH'){const b=JSON.parse(o.body);ce=ce.map(c=>c.id===id?Object.assign({},c,b):c);}
  if(m==='DELETE')ce=ce.filter(c=>c.id!==id);
  if(m==='POST')ce.push(JSON.parse(o.body));
  localStorage.setItem('mock_ce',JSON.stringify(ce));return new Response('',{status:204});
 }
 if(u.includes('supabase.co')) return new Response('[]',{status:200,headers:{'Content-Type':'application/json'}});
 return of.apply(this,arguments);};})();</script>
'''
i=s.rindex('<script>')
io.open(sys.argv[2],'w',encoding='utf8').write(s[:i]+mock+s[i:])
