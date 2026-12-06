// Prueba de humo (datos INVENTADOS, nunca reales). Recorre Inicio con datos vacíos o desordenados y avisa de errores de consola o desbordes.
// Uso: crea la copia simulada (python agente/mk_test.py index.html /tmp/p/new.html), sírvela en localhost:8123 (python3 -m http.server 8123 -d /tmp/p),
// instala react@18.2.0, react-dom@18.2.0 y xlsx@0.18.5 en $LIBS (el CDN puede estar bloqueado) y ejecuta: node agente/prueba_humo.js [full|empty] [ancho]
// «ERR_TUNNEL_CONNECTION_FAILED» es la red bloqueada del entorno (fuentes/Supabase), no un fallo de la app.
const {chromium}=require('playwright');
const fs=require('fs');
const L=(process.env.LIBS||'/tmp/p/libs')+'/node_modules/';
const map={'react.production.min.js':L+'react/umd/react.production.min.js','react-dom.production.min.js':L+'react-dom/umd/react-dom.production.min.js','xlsx.full.min.js':L+'xlsx/dist/xlsx.full.min.js'};
const mode=process.argv[2]||'full', w=+process.argv[3]||1280;
const today=new Date();const d=n=>{const x=new Date(today);x.setDate(x.getDate()+n);return x.toISOString().slice(0,10)};
const projects=[],tasks=[];
if(mode==='full'){
 const cats=['Musical','Profesional','Personal'];
 for(let i=0;i<9;i++)projects.push({id:'p'+i,name:i==0?'Cuenta con un nombre larguísimo que debería bajar de línea sin recortarse nunca':'Cuenta '+i,color:'#4ac',icon:'🎵',category:cats[i%3],status:'active'});
 for(let i=0;i<14;i++)tasks.push({id:'t'+i,projectId:'p'+(i%9),name:i==1?'Proyecto con nombre extremadamente largo para probar el salto de línea en tarjetas':'Proyecto '+i,status:i%4==0?'inprog':'pending',deadline:i%3?d(i-5):'',steps:[{id:'s'+i,name:'Fase '+i,done:false,dueDate:i%2?d(i-3):'',subtasks:[{id:'u'+i,name:'Tarea '+i,done:false},{id:'v'+i,name:'Otra '+i,done:false,dueDate:d(-2)}]}]});
}
(async()=>{
 const b=await chromium.launch();const ctx=await b.newContext({viewport:{width:w,height:900}});
 await ctx.route('**/cdnjs.cloudflare.com/**',r=>{const f=Object.keys(map).find(k=>r.request().url().endsWith(k));f?r.fulfill({path:map[f],contentType:'application/javascript'}):r.fulfill({status:200,body:'',contentType:'application/javascript'})});
 await ctx.route('**/fonts.*/**',r=>r.fulfill({status:200,body:''}));
 const pg=await ctx.newPage();const errs=[];
 pg.on('pageerror',e=>errs.push('PAGEERR '+e.message));pg.on('console',m=>{if(m.type()==='error')errs.push('CONSOLE '+m.text())});
 await pg.route('http://localhost:8123/nope',r=>r.fulfill({status:200,contentType:'text/html',body:'<html></html>'}));
 await pg.goto('http://localhost:8123/nope');
 await pg.evaluate(([p,t])=>{localStorage.removeItem('mock_remote');localStorage.setItem('chr4_proj',JSON.stringify(p));localStorage.setItem('chr4_tasks',JSON.stringify(t));},[projects,tasks]);
 await pg.goto('http://localhost:8123/new.html');await pg.waitForTimeout(2500);
 await pg.screenshot({path:`${process.env.OUT||'/tmp/p'}/${mode}_${w}.png`});
 const ov=await pg.evaluate(()=>({sw:document.documentElement.scrollWidth,cw:document.documentElement.clientWidth,txt:document.body.innerText.length}));
 console.log(mode,w,JSON.stringify(ov));console.log(errs.slice(0,8).join('\n')||'sin errores');
 await b.close();
})();
