import io,sys
s=io.open(sys.argv[1],encoding='utf8').read()
mock='''<script>(function(){const of=window.fetch;window.__log=[];
window.fetch=async function(u,o){u=String(u);
 if(u.includes('/rest/v1/chronos')){
  const db=JSON.parse(localStorage.getItem('mock_remote')||'{}');
  if(o&&o.method==='POST'){const b=JSON.parse(o.body);db[b.user_id]={data:b.data,updated_at:b.updated_at};localStorage.setItem('mock_remote',JSON.stringify(db));window.__log.push(new Date().toISOString().slice(11,19)+' POST '+b.user_id.slice(-9));return new Response('',{status:201});}
  const m=u.match(/user_id=eq\.([^&]+)/);const id=decodeURIComponent(m[1]);const row=db[id];
  const out=row?[u.includes('select=updated_at')?{updated_at:row.updated_at}:row]:[];
  return new Response(JSON.stringify(out),{status:200,headers:{'Content-Type':'application/json'}});
 }
 if(u.includes('supabase.co')) return new Response('[]',{status:200,headers:{'Content-Type':'application/json'}});
 return of.apply(this,arguments);};})();</script>
'''
i=s.rindex('<script>')
io.open(sys.argv[2],'w',encoding='utf8').write(s[:i]+mock+s[i:])
