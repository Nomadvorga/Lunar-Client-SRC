// Generates a reviewable scene plan. These probes inspect the original DOM; they never replace it.
const fs = require('node:fs');

function buildPlan() {
  const steps = [];
  const add = (id, type, rest = {}) => steps.push({ id, type, ...rest });
  const wait = (id, js, rest) => add(id, 'wait', { js, ...rest });
  const evalJs = (id, js, rest) => add(id, 'eval', { js, ...rest });
  const shot = (id, js = '__webQa.summary()', rest) => add(id, 'capture', { js, settleMs: 500, ...rest });
  const host = (id, action, rest) => add(id, 'host', { action, ...rest });
  wait('original-home-ready', "!!window.lunar && document.body.innerText.includes('Singleplayer')", { timeoutMs: 90000, critical: true });
  host('restored-world-settings-after-startup', 'worldStartupSettings', { critical: true });
  evalJs('install-read-only-dom-probes', `(() => {
    const visible = e => { const r=e.getBoundingClientRect(),s=getComputedStyle(e); return r.width>0&&r.height>0&&s.display!=='none'&&s.visibility!=='hidden'; };
    const nodes = () => [...document.querySelectorAll('*')].filter(visible);
    const payload = async name => JSON.parse(await lunar.requestPayload(name,''));
    const walk = list => (list||[]).flatMap(o=>[o,...walk(o.children)]);
    const pageTitles = () => nodes().filter(e=>!e.children.length&&getComputedStyle(e).fontSize==='24px').map(e=>e.textContent.trim());
    const summary = () => ({passed:true,viewport:{width:innerWidth,height:innerHeight},bodyScrollWidth:document.body.scrollWidth,
      text:document.body.innerText.slice(0,16000),pageTitles:pageTitles(),fonts:document.fonts?document.fonts.status:'unavailable',
       domRoots:[...document.body.children].map(e=>({tag:e.tagName,id:e.id,children:e.children.length})),
       inputControls:[...document.querySelectorAll('input')].filter(visible).map(e=>({type:e.type,value:e.value,
         placeholder:e.placeholder,ariaLabel:e.getAttribute('aria-label'),ariaInvalid:e.getAttribute('aria-invalid'),
         valid:e.checkValidity(),background:getComputedStyle(e).backgroundColor,parentText:e.parentElement.innerText})),
      brokenVisibleImages:[...document.images].filter(visible).filter(i=>i.complete&&i.naturalWidth===0).map(i=>i.getAttribute('src')),
      curtainPanels:nodes().filter(e=>getComputedStyle(e).backgroundImage.includes('curtains.png')).map(e=>{const r=e.getBoundingClientRect();return{x:r.x,y:r.y,width:r.width,height:r.height,transform:getComputedStyle(e).transform}})});
    const elementPoint = (e,text) => { if(!e)throw Error('No visible original DOM target: '+text);
       e.scrollIntoView({block:'center',inline:'nearest'});
       const r=e.getBoundingClientRect();if(r.right<0||r.bottom<0||r.x>=innerWidth||r.y>=innerHeight)throw Error('DOM target is outside viewport');
       return{x:Math.max(1,Math.min(innerWidth-1,r.x+r.width/2)),y:Math.max(1,Math.min(innerHeight-1,r.y+r.height/2)),text,tag:e.tagName}; };
    const point = text => elementPoint(nodes().reverse().find(e=>e.textContent.trim()===text),text);
    const groupPoint = name => {
      const leaves=nodes().filter(e=>!e.children.length),isView=e=>/^View [0-9]+ settings$/.test(e.textContent.trim());
      const named=e=>e&&[e,...e.querySelectorAll('*')].some(n=>!n.children.length&&n.textContent.trim()===name);
      for(const leaf of leaves.filter(isView))for(let p=leaf.parentElement;p&&p!==document.body;p=p.parentElement){
        if([...p.querySelectorAll('*')].filter(e=>!e.children.length&&isView(e)).length>1)break;
        if(named(p)||named(p.previousElementSibling))return elementPoint(leaf,name+' settings');
      }
      throw Error('No original View button for group: '+name);
    };
    const page = name => ({...summary(),passed:pageTitles().includes(name),expectedPage:name});
    const numberInput = label => [...document.querySelectorAll('input')].find(e=>e.getAttribute('aria-label')===label);
    const numberState = label => {
      const input=numberInput(label);if(!input)return {label,mounted:false,valid:false};
      const errorClasses=[...input.parentElement.classList].filter(c=>/-error-true$/.test(c));
      return {label,mounted:true,value:input.value,ariaInvalid:input.getAttribute('aria-invalid'),errorClasses,
        valid:input.getAttribute('aria-invalid')==='false'&&errorClasses.length===0};
    };
    const editNumber = (label,value,commit=true) => {
      const input=numberInput(label);if(!input)throw Error('No labeled original input: '+label);
      input.focus();Object.getOwnPropertyDescriptor(HTMLInputElement.prototype,'value').set.call(input,String(value));
      input.dispatchEvent(new Event('input',{bubbles:true}));if(commit)input.blur();
      return {input:'programmatic native value setter + original input/focusout handlers',label,value,commit};
    };
    const numberPage = async name => {
      const result=page(name),settings=await payload('settings'),feature=__webQa.fps.featureId||'FPS';
      const group=walk(settings.features[feature]).find(o=>o.name===name&&o.type==='category');
      const expected=(group?.children||[]).filter(o=>o.nativeKind==='NUMBER'&&!o.isHidden).map(o=>o.name);
      result.expectedNumberLabels=expected;result.missingNumberLabels=expected.filter(label=>!document.body.innerText.includes(label));
      result.numberControls=expected.map(numberState);
      result.passed=result.passed&&expected.length>0&&result.missingNumberLabels.length===0&&result.numberControls.every(c=>c.valid);return result;
    };
    window.__webQa={visible,nodes,payload,walk,summary,point,groupPoint,pageTitles,page,numberPage,numberInput,numberState,editNumber}; return {installed:true,input:'programmatic synthetic; original DOM unmodified'};
  })()`, { critical: true });
  evalJs('choose-current-local-themes', `(async()=>{
    const p=await __webQa.payload('homeTheme'),themes=p.themes||[];
    const first=themes.find(t=>t.id==='bedrock')||themes.find(t=>t.id==='classic')||themes.find(t=>t.id!==p.themeId);
    const second=themes.find(t=>t.id==='spring'&&t.id!==first?.id)||themes.find(t=>t.id==='japan'&&t.id!==first?.id)
      ||themes.find(t=>t.id==='classic'&&t.id!==first?.id)||themes.find(t=>t.id!==first?.id&&t.id!==p.themeId)||themes.find(t=>t.id!==first?.id);
    if(!first||!second||first.id===second.id)throw Error('Two distinct locally available themes are required');
    __webQa.themeOne=first;__webQa.themeTwo=second;
    return {initial:{themeId:p.themeId,selection:p.selection,automatic:p.automatic},available:themes.map(t=>({id:t.id,name:t.name})),first,second};
  })()`, { critical: true });
  shot('01-home-wide');
  evalJs('open-original-theme-selector', "lunar.setActiveOverlay('themeSelector').then(()=>true)");
  wait('theme-selector-mounted', "document.body.innerText.includes('Select Theme')&&document.body.innerText.includes(__webQa.themeOne.name)");
  shot('02-theme-selector-wide');
  add('select-theme-one-original-card', 'click', { js: "__webQa.point(__webQa.themeOne.name)" });
  shot('03-curtain-theme-one', "(()=>{const s=__webQa.summary();s.selectedTheme=__webQa.themeOne;s.passed=s.curtainPanels.some(r=>r.x<innerWidth&&r.x+r.width>0);return s})()", { settleMs: 550 });
  wait('theme-one-selected-after-curtain', "__webQa.payload('homeTheme').then(p=>p.themeId===__webQa.themeOne.id&&__webQa.summary().curtainPanels.length===0)", { timeoutMs: 15000 });
  evalJs('close-selector-theme-one', 'lunar.hideOverlay().then(()=>true)');
  shot('04-home-theme-one', "__webQa.payload('homeTheme').then(theme=>({...__webQa.summary(),theme}))");
  evalJs('open-selector-second-theme', "lunar.setActiveOverlay('themeSelector').then(()=>true)");
  wait('second-selector-mounted', "document.body.innerText.includes('Select Theme')&&document.body.innerText.includes(__webQa.themeTwo.name)");
  add('select-theme-two-original-card', 'click', { js: "__webQa.point(__webQa.themeTwo.name)" });
  shot('05-curtain-theme-two', "(()=>{const s=__webQa.summary();s.selectedTheme=__webQa.themeTwo;s.passed=s.curtainPanels.some(r=>r.x<innerWidth&&r.x+r.width>0);return s})()", { settleMs: 550 });
  wait('theme-two-selected-after-curtain', "__webQa.payload('homeTheme').then(p=>p.themeId===__webQa.themeTwo.id&&__webQa.summary().curtainPanels.length===0)");
  evalJs('close-selector-theme-two', 'lunar.hideOverlay().then(()=>true)');
  shot('06-home-theme-two', "__webQa.payload('homeTheme').then(theme=>({...__webQa.summary(),theme}))");
  // Exercise a real host screen without creating a world or claiming gameplay.
  evalJs('original-options-callback', "(()=>{lunar.onClick('gui.components.btnOptions');return true})()");
  add('vanilla-options-screen', 'screen', { contains: 'OptionsScreen' });
  add('07-minecraft-options', 'capture', { settleMs: 600 });
  host('return-from-options', 'home');
  wait('home-returned-from-options', "document.body.innerText.includes('Singleplayer')");
   host('open-original-mods-route', 'webModsAdapter');
  wait('original-mods-ready', "/FPS/i.test(document.body.innerText)&&/Inventory/i.test(document.body.innerText)");
  shot('08-original-mods');
  add('settings-registry-hierarchy', 'assert', { js: `(async()=>{
    const [mods,settings]=await Promise.all([__webQa.payload('mods'),__webQa.payload('settings')]);
    const features=settings.features||{},owners=Object.keys(features),details=__webQa.walk(mods.details||[]);
    const trees=owners.map(id=>({id,nodes:__webQa.walk(features[id])}));
    const duplicates=trees.filter(t=>new Set(t.nodes.map(o=>o.id)).size!==t.nodes.length).map(t=>t.id);
    const exportedNodes=trees.reduce((n,t)=>n+t.nodes.filter(o=>o.type!=='category').length,0),options=settings.optionCount;
    __webQa.registry={owners:owners.length,options,exportedNodes,duplicates,detailCount:details.length};
    __webQa.details=details;
    __webQa.fps=details.find(o=>o.id==='fps'||o.featureId==='FPS'||/^FPS/.test(o.name));
    return {passed:owners.length>=99&&options>=3867&&exportedNodes>=options&&duplicates.length===0&&!!__webQa.fps,
      owners:owners.length,options,exportedNodes,duplicates,detailCount:details.length,featureIds:owners,fps:__webQa.fps};
  })()` });
   host('open-fps-original-page', 'webModuleAdapter', { module: 'fps' });
  wait('fps-page-mounted', "__webQa.pageTitles().includes(__webQa.fps.name)&&/settings|General|GENERAL/i.test(document.body.innerText)");
  shot('09-fps-original-settings', '__webQa.page(__webQa.fps.name)');
  add('open-fps-hud-original-control', 'click', { js: "__webQa.groupPoint('Hud')" });
  wait('fps-hud-controls-mounted', "__webQa.pageTitles().includes('Hud')&&/shadow/i.test(document.body.innerText)");
  shot('09b-fps-hud-controls', "__webQa.numberPage('Hud')");
  evalJs('scroll-fps-hud-original-panel', "(()=>{const input=__webQa.numberInput('Position Grid Factor');if(!input)throw Error('Missing lower FPS field');input.scrollIntoView({block:'end'});return {scrolledTo:input.getAttribute('aria-label')}})()");
  shot('09c-fps-hud-controls-lower', "__webQa.numberPage('Hud')");
  evalJs('number-invalid-draft-in-original-input', `(async()=>{
    const s=await __webQa.payload('settings'),feature=__webQa.fps.featureId||'FPS';
    const group=__webQa.walk(s.features[feature]).find(o=>o.name==='Hud'&&o.type==='category');
    const o=(group?.children||[]).find(o=>o.nativeKind==='NUMBER'&&!o.isHidden&&o.enabled!==false&&String(o.value).trim()!==''&&Number.isFinite(Number(o.value)));
    if(!o)throw Error('No editable FPS number');
    const before=Number(o.value),step=o.step>0?o.step:1,up=before+step,down=before-step;
    const changed=o.hasRange===false||!Number.isFinite(o.max)||up<=o.max?up:down;
    if(changed===before||(o.hasRange!==false&&Number.isFinite(o.min)&&changed<o.min))throw Error('No alternate number in range');
    __webQa.numberEdit={feature,id:o.id,name:o.name,before:o.value,changed};
    return {...__webQa.numberEdit,...__webQa.editNumber(o.name,'not-a-number',false)};
  })()`);
  wait('number-invalid-draft-feedback', `(async()=>{
    const edit=__webQa.numberEdit,state=__webQa.numberState(edit.name),s=await __webQa.payload('settings');
    return state.ariaInvalid==='true'&&state.errorClasses.length>0&&__webQa.walk(s.features[edit.feature]).find(o=>o.id===edit.id).value===edit.before;
  })()`);
  evalJs('number-valid-edit-in-original-input', '__webQa.editNumber(__webQa.numberEdit.name,__webQa.numberEdit.changed)');
  wait('number-valid-edit-saved', `(async()=>{
    const edit=__webQa.numberEdit,s=await __webQa.payload('settings');
    return __webQa.numberState(edit.name).valid&&Number(__webQa.walk(s.features[edit.feature]).find(o=>o.id===edit.id).value)===edit.changed;
  })()`);
  add('fps-number-actual-disk-reload', 'reloadPortable', { module: 'fps' });
   host('reopen-fps-after-number-disk-reload', 'webModuleAdapter', { module: 'fps' });
  wait('fps-owner-after-number-reload', '__webQa.pageTitles().includes(__webQa.fps.name)');
  add('reopen-fps-hud-after-number-reload', 'click', { js: "__webQa.groupPoint('Hud')" });
  wait('number-survives-disk-and-remount', `(async()=>{
    const edit=__webQa.numberEdit,s=await __webQa.payload('settings'),state=__webQa.numberState(edit.name);
    return __webQa.pageTitles().includes('Hud')&&state.valid&&Number(state.value)===edit.changed&&Number(__webQa.walk(s.features[edit.feature]).find(o=>o.id===edit.id).value)===edit.changed;
  })()`);
  evalJs('restore-number-through-original-input', '__webQa.editNumber(__webQa.numberEdit.name,__webQa.numberEdit.before)');
  wait('number-restored-and-valid', "__webQa.payload('settings').then(s=>__webQa.numberState(__webQa.numberEdit.name).valid&&__webQa.walk(s.features[__webQa.numberEdit.feature]).find(o=>o.id===__webQa.numberEdit.id).value===__webQa.numberEdit.before)");
  add('back-from-fps-hud-controls', 'key', { key: 256 });
  wait('fps-owner-returned-from-hud', '__webQa.pageTitles().includes(__webQa.fps.name)');
  evalJs('representative-toggle-through-original-bridge', `(async()=>{
    const s=await __webQa.payload('settings'),f=__webQa.fps.featureId||'FPS';
    const o=__webQa.walk(s.features[f]).find(o=>o.id==='textShadow')||__webQa.walk(s.features[f]).find(o=>o.type==='toggle'&&typeof o.value==='boolean'&&o.id!=='enabled');
    if(!o)throw Error('No original boolean widget in FPS tree');
    __webQa.edited={feature:f,id:o.id,before:o.value,changed:!o.value,default:o.default};
    const response=await lunar.invoke('settings','update','FEATURE',o.id,String(!o.value),f);
    if(response&&response.ok===false)throw Error(JSON.stringify(response));return __webQa.edited;
  })()`);
  wait('toggle-value-propagated', "__webQa.payload('settings').then(s=>__webQa.walk(s.features[__webQa.edited.feature]).find(o=>o.id===__webQa.edited.id).value===__webQa.edited.changed)");
  add('fps-actual-disk-reload', 'reloadPortable', { module: 'fps' });
   host('reopen-fps-after-codec-reload', 'webModuleAdapter', { module: 'fps' });
  wait('fps-toggle-survives-reload', "__webQa.payload('settings').then(s=>__webQa.walk(s.features[__webQa.edited.feature]).find(o=>o.id===__webQa.edited.id).value===__webQa.edited.changed)");
  evalJs('reset-through-original-settings-action', "lunar.invoke('settings','reset','FEATURE',__webQa.edited.id,__webQa.edited.feature).then(()=>true)");
  wait('reset-owner-default-propagated', "__webQa.payload('settings').then(s=>{const o=__webQa.walk(s.features[__webQa.edited.feature]).find(o=>o.id===__webQa.edited.id);return JSON.stringify(o.value)===JSON.stringify(o.default)})");
  shot('10-fps-reset-and-reload', '__webQa.page(__webQa.fps.name)');
  add('back-from-fps-original-page', 'key', { key: 256 });
  wait('escape-returned-to-module-list', "__webQa.pageTitles().includes('Mods Settings')");
   host('inventory-original-route', 'webModuleAdapter', { module: 'inventory-mod' });
  wait('inventory-settings-mounted', "__webQa.pageTitles().includes(__webQa.details.find(d=>d.id==='inventory-mod').name)&&/Slot|slot|settings/i.test(document.body.innerText)");
  shot('11-inventory-original-settings', "__webQa.page(__webQa.details.find(d=>d.id==='inventory-mod').name)");
  add('open-inventory-slot-binding-group', 'click', { js: "__webQa.groupPoint('Slot Binding')" });
  wait('inventory-slot-binding-controls-mounted', "__webQa.pageTitles().includes('Slot Binding')");
  shot('11b-inventory-slot-binding-controls', "__webQa.page('Slot Binding')");
  add('back-from-inventory-slot-binding-group', 'key', { key: 256 });
  wait('inventory-owner-returned-from-group', "__webQa.pageTitles().includes(__webQa.details.find(d=>d.id==='inventory-mod').name)");
   host('inventory-child-slot-binding', 'webModuleAdapter', { module: 'slot-binding' });
  wait('slot-binding-settings-mounted', "__webQa.pageTitles().includes(__webQa.details.find(d=>d.id==='slot-binding').name)");
  shot('12-slot-binding-original-settings', "__webQa.page(__webQa.details.find(d=>d.id==='slot-binding').name)");
  add('open-slot-binding-general-group', 'click', { js: "__webQa.groupPoint('General')" });
  wait('slot-binding-general-controls-mounted', "__webQa.pageTitles().includes('General')");
  shot('12b-slot-binding-general-controls', "__webQa.page('General')");
  add('back-from-slot-binding-general-group', 'key', { key: 256 });
  wait('slot-binding-owner-returned-from-group', "__webQa.pageTitles().includes(__webQa.details.find(d=>d.id==='slot-binding').name)");
  host('return-home-for-language', 'home');
  host('original-language-route', 'language');
  wait('original-language-mounted', "/Language|Languages/.test(document.body.innerText)&&/Selected/.test(document.body.innerText)");
  shot('13-language-original');
  evalJs('select-installed-russian-language', "lunar.invoke('language','selectLanguage','ru_ru').then(()=>true)");
  wait('installed-russian-language-live', "__webQa.payload('language').then(p=>p.active==='ru_ru')", { timeoutMs: 45000, settleMs: 2000 });
  shot('14-language-russian');
  evalJs('restore-english-for-responsive-scenes', "lunar.invoke('language','selectLanguage','en_us').then(()=>true)");
  wait('english-language-live', "__webQa.payload('language').then(p=>p.active==='en_us')", { timeoutMs: 45000, settleMs: 1500 });
  host('home-before-resize', 'home');
  add('set-gui-scale-three', 'guiScale', { value: 3 });
  add('resize-768-window', 'resize', { width: 768, height: 768 });
  wait('original-viewport-768', 'innerWidth===768', { settleMs: 700 });
  shot('15-home-768');
   host('mods-at-768', 'webModsAdapter');
  wait('mods-768-mounted', "/Inventory/i.test(document.body.innerText)");
  shot('16-mods-768');
  host('home-before-375', 'home');
  add('resize-375-window', 'resize', { width: 375, height: 700 });
  wait('original-viewport-375', 'innerWidth===375', { settleMs: 700 });
  shot('17-home-375');
   host('mods-at-375', 'webModsAdapter');
  wait('mods-375-mounted', "/Inventory/i.test(document.body.innerText)");
  shot('18-mods-375');
  add('return-original-wide-window', 'resize', { width: 1440, height: 900 });
  add('restore-gui-scale-two', 'guiScale', { value: 2 });
  host('final-home-route', 'home');
  wait('final-home-ready', "innerWidth===1440&&document.body.innerText.includes('Singleplayer')", { settleMs: 700 });
   shot('19-home-returned');
   evalJs('open-default-translucent-mods', "(()=>{lunar.onClick('gui.components.btnMenu');return true})()");
   add('default-mods-is-native', 'screen', { contains: 'LunarModsScreen' });
   add('20-default-lunar-mods-cards', 'capture', { settleMs: 700 });
   host('open-default-fps-settings', 'module', { module: 'fps' });
   add('default-fps-is-native', 'screen', { contains: 'LunarModsScreen' });
   add('21-default-fps-settings', 'capture', { settleMs: 500 });
   add('back-from-default-fps', 'key', { key: 256 });
   add('default-mods-after-fps', 'screen', { contains: 'LunarModsScreen' });
   host('open-default-inventory-settings', 'module', { module: 'inventory-mod' });
   add('default-inventory-is-native', 'screen', { contains: 'LunarModsScreen' });
   add('22-default-inventory-settings', 'capture', { settleMs: 500 });
   add('back-from-default-inventory', 'key', { key: 256 });
   add('close-default-mods-to-web-home', 'key', { key: 256 });
   add('default-mods-parent-preserved', 'screen', { contains: 'LunarMenuScreen' });
   wait('web-home-after-native-mods', "document.body.innerText.includes('Singleplayer')");
   return { schemaVersion: 1, minimumScreenshots: 26, coverage: 'Original home/theme selector/curtain, two local themes, actual options screen; explicit web adapter contracts for settings registry, numbers/drafts/disk reload/toggle/reset, FPS/Inventory/Slot Binding; language, GUI scale/window resize; default translucent native MODS cards, FPS/Inventory settings and Escape back to original home', steps };
}

module.exports = { buildPlan };
if (require.main === module) {
  if (!process.argv[2]) throw Error('Usage: node Build-Plan.cjs <output-plan.json>');
  fs.writeFileSync(process.argv[2], JSON.stringify(buildPlan(), null, 2) + '\n');
  console.log(`Prepared ${buildPlan().steps.length} explicit programmatic evidence scenes.`);
}
