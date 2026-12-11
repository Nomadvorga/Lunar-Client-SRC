// The frozen Locker creates every model. This plan uses native pointer/key input and reads its DOM.
const fs = require('node:fs');

function buildPlan() {
  const steps = [];
  const add = (id, type, rest = {}) => steps.push({ id, type, ...rest });
  const wait = (id, js) => add(id, 'wait', { js, timeoutMs: 30000, critical: true });
  const shot = (id, source) => add(id, 'capture', { settleMs: 5000, ...(source ? {
    cosmeticSource: source,
    js: `(()=>{const e=document.querySelector('img[alt="GameTexture-${source}"]');if(!e)return {passed:false};const r=e.getBoundingClientRect();return {passed:e.complete&&r.width>0&&r.height>0,source:${JSON.stringify(source)},viewport:{width:innerWidth,height:innerHeight},image:{x:r.x,y:r.y,width:r.width,height:r.height,naturalWidth:e.naturalWidth,naturalHeight:e.naturalHeight,transform:getComputedStyle(e).transform}};})()`
  } : {}) });
  const textPoint = text => `__lockerPixels.point(__lockerPixels.nodes().filter(e=>e.innerText?.trim()===${JSON.stringify(text)}).sort((a,b)=>a.querySelectorAll('*').length-b.querySelectorAll('*').length)[0])`;
  wait('home-ready', "!!window.lunar && document.body.innerText.includes('Singleplayer')");
  add('install-read-only-locker-probes', 'eval', { critical: true, js: `(() => {
    const nodes=()=>Array.from(document.querySelectorAll('body *')).filter(e=>{const r=e.getBoundingClientRect();return r.width>0&&r.height>0;});
    const point=e=>{if(!e)throw Error('Missing original Locker control');const r=e.getBoundingClientRect();return{x:r.x+r.width/2,y:r.y+r.height/2};};
    const card=name=>{let e=Array.from(document.querySelectorAll('span')).find(e=>e.innerText===name);for(;e&&e!==document.body;e=e.parentElement){const r=e.getBoundingClientRect();if(r.width>=150&&r.width<=300&&r.height>=150&&r.height<=300)return point(e);}throw Error('Missing original card: '+name);};
    const equipped=async id=>{const p=JSON.parse(await lunar.requestPayload('outfits',''));return (p.outfits.find(o=>o.id===p.defaultOutfitId)?.cosmetics||[]).some(c=>c.id===id);};
    window.__lockerPixels={nodes,point,card,equipped};return true;
  })()` });
  add('home-locker-native-pointer', 'click', { js: `__lockerPixels.point(document.querySelector('[data-nav-button-id="gui.components.btnLocker"]'))`, critical: true });
  wait('original-locker-mounted', "document.body.innerText.includes('Cosmetics')&&document.querySelectorAll('input').length>0");
  shot('locker-original-categories');
  for (const [id, name] of [[5594, 'Flame Hands (Purple)'], [5596, 'Small Particles (Purple)'], [5650, 'Earmuffs (Purple)'], [7249, 'Purple Shoes'], [9433, 'Lunar Purple']]) {
    const prefix = 'cosmetic-' + id;
    add(prefix + '-search-native-input', 'text', { js: `__lockerPixels.point(Array.from(document.querySelectorAll('input')).find(e=>e.offsetWidth>0&&e.type!=='checkbox'))`, value: name, critical: true });
    wait(prefix + '-search-result', `document.body.innerText.includes(${JSON.stringify(name)})`);
    add(prefix + '-select-original-card', 'click', { js: `__lockerPixels.card(${JSON.stringify(name)})`, critical: true });
    wait(prefix + '-equip-control', "__lockerPixels.nodes().some(e=>e.innerText?.trim()==='Equip')");
    add(prefix + '-equip-native-pointer', 'click', { js: textPoint('Equip'), critical: true });
    wait(prefix + '-equipped-provider', `__lockerPixels.equipped(${id})`);
    shot(prefix + '-original-locker-equipped', 'COSMETIC_MANNEQUIN_' + id);
    add(prefix + '-actual-card-pixels', 'cosmeticPixels', { source: 'COSMETIC_MANNEQUIN_' + id, settleMs: 5000 });
    add(prefix + '-actual-player-pixels', 'cosmeticPixels', { source: 'TEST_PLAYER_DUMMY', settleMs: 5000 });
    add(prefix + '-unequip-native-pointer', 'click', { js: textPoint('Unequip'), critical: true });
    wait(prefix + '-unequipped-provider', `__lockerPixels.equipped(${id}).then(v=>!v)`);
  }
  add('return-original-home', 'host', { action: 'home' });
  wait('original-home-restored', "document.body.innerText.includes('Singleplayer')");
  shot('home-after-locker');
  return { schemaVersion: 1, minimumScreenshots: 7, scope: 'Original Locker + actual native model pixels; native pointer/keyboard input; five requested purple items', steps };
}

module.exports = { buildPlan };
if (require.main === module) fs.writeFileSync(process.argv[2], JSON.stringify(buildPlan(), null, 2) + '\n');
