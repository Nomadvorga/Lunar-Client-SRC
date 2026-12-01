// Checks saved original-javap evidence and writes the machine-readable report.
// No target loading, target execution, input generation, or external access.
import fs from 'node:fs';
import path from 'node:path';
import crypto from 'node:crypto';
import {fileURLToPath} from 'node:url';
const out=path.dirname(fileURLToPath(import.meta.url));
const root=path.resolve(out,'../../..');
const manifest=JSON.parse(fs.readFileSync(path.join(out,'evidence/manifest.json'),'utf8'));
const owners=manifest.owners;
const desc=(...labels)=>'('+labels.map(x=>'L'+owners[x]+';').join('')+')V';
const methods=new Map();
for(const [label,owner] of Object.entries(owners)) {
  const file=path.join(out,'evidence',label+'.javap.txt');
  const lines=fs.readFileSync(file,'utf8').split(/\r?\n/);
  let current;
  for(let i=0;i<lines.length;i++) {
    const line=lines[i];
    if(line.startsWith('    descriptor: (')) {
      const header=lines[i-1].trim();
      const signature=line.trim().slice('descriptor: '.length);
      let name;
      if(header==='static {};')name='<clinit>';
      else {
        name=header.slice(0,header.indexOf('(')).split(/\s+/).at(-1);
        if(name===owner.replaceAll('/','.'))name='<init>';
      }
      current={owner,name,descriptor:signature,evidence_file:path.relative(root,file).replaceAll('\\','/'),evidence_start_line:i, instructions:[]};
      methods.set([label,name,signature].join('|'),current);
    } else if(current) {
      const match=line.match(/^\s+(\d+):\s+([a-z][a-z0-9_]*)\s*(.*)$/);
      if(match)current.instructions.push({pc:Number(match[1]),opcode:match[2],operands:match[3],evidence_line:i+1});
    }
  }
}
let checks=0;
function location(label,name,descriptor,anchors,sourceLines) {
  const m=methods.get([label,name,descriptor].join('|'));
  if(!m)throw new Error('Method missing '+[label,name,descriptor]);
  const selected=[];
  for(const [pc,expected] of anchors) {
    const ins=m.instructions.find(x=>x.pc===pc);
    if(!ins || !(ins.opcode+' '+ins.operands).includes(expected))throw new Error('Instruction mismatch '+label+' '+name+' pc '+pc+' expected '+expected+' got '+JSON.stringify(ins));
    checks++;selected.push(ins);
  }
  const sourceInput=manifest.inputs.find(x=>x.owner===m.owner);
  return {owner:m.owner,method:name,descriptor,bytecode_anchors:selected,evidence_file:m.evidence_file,evidence_start_line:m.evidence_start_line,source_path:sourceInput?.source_path,source_lines:sourceLines};
}
const key='com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
const keyRet='()L'+key+';';
const dispatchDescriptor='(L'+key+';L'+owners['keybind-base']+';Z)V';
const toggleDescriptor='(L'+owners['input-action']+';L'+key+';)Z';
const hotkeyCallbackDescriptor=desc('hotkey-option');
const baseReturn='L'+owners['keybind-base']+';';
const provider='com/moonsworth/lunar/client/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const providerArg='(L'+provider+';)';
const tickDescriptor='(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V';
const dispatch=location('keybind-dispatcher','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',dispatchDescriptor,[[1,'RHOIOCIROICIOCIROOOOIHRROOHRCO'],[23,'isEnabled:()Z'],[33,'HHCRHRHIIHOICOIIHOOHRHRICCRCHI'],[39,'IHORCCRIHROICOIRHOCICHIOOIHIIR'],[61,'isKeyDown:()Z'],[68,'IOHRRHRIRCOIOORHIRHIICICIOROIR'],[75,'ifeq'],[82,'IOHORHROICOIIHOCIHCRCCIOHHIHRH'],[87,'HHHICCOCCOHIICCHRIHIOOOHHHROHH'],[133,'java/lang/Runnable.run:()V'],[143,'isDown:()Z'],[162,'HHHICCOCCOHIICCHRIHIOOOHHHROHH']],[52,88]);
const toggle=location('toggle-sneak','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',toggleDescriptor,[[0,'HIRRCRCOOCOCCIIHOOIOCCIICIRROO'],[15,'HRHHOCROHHIOHRRHIHRICRIOORICRO'],[23,'IHORCCRIHROICOIRHOCICHIOOIHIIR'],[31,'RCHROCOCICRIROCRIHRRHHIRIICCRR'],[36,'ORHRCHRHCHROCHOIRICRRCOORRHHCI'],[41,'HCRHHCIIOCHRRORHHORCRRRRCORHHC'],[71,'.DOWN:'],[102,'RCHROCOCICRIROCRIHRRHHIRIICCRR'],[130,'ORHRCHRHCHROCHOIRICRRCOORRHHCI'],[138,'iconst_0'],[211,'long 200l'],[215,'ifgt'],[231,'sneak:Z'],[245,'HOHIICRCHIHRCCROCHRHCHIRHRIOOH'],[264,'bridge$setKeyBindState:(Z)V'],[322,'long 400l'],[326,'ifgt'],[342,'RRCRHIOHOORHIHOIICIIHOIORRCHCR'],[356,'HHCOOHICRICORCICCIRHHIRHRRRROR'],[375,'bridge$setKeyBindState:(Z)V']],[150,191]);
const callback=location('auto-text-hotkey','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',hotkeyCallbackDescriptor,[[9,'bridge$isUsingItem'],[18,'bridge$isBlocking'],[34,'long 100l'],[38,'ifge'],[89,'containsKey'],[114,'long 1000l'],[118,'ifge'],[139,'Object2IntMap.put'],[159,'if_icmple'],[162,'return'],[168,'Object2IntMap.remove'],[182,'Object2LongMap.put'],[211,'Stream.anyMatch'],[227,'String.startsWith'],[235,'bridge$sendCommand:(Ljava/lang/String;)V'],[244,'OCCOOHCOCHHIHRCRIIRHHIOIIOHICH'],[257,'bridge$sendChatMessage:(Ljava/lang/String;)V']],[180,211]);
const findings=[
  {
    id:'F1',status:'NEW_STATIC_ARGUMENT_FLOW',confidence:'high',
    summary:'AUTO_TEXT_HOTKEY binds a screen-gated DOWN callback through the shared keybind dispatcher; RCOHCI...(true) is the screen gate, not a repeat setting.',
    new_relative_to:['fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:52'],
    facts:[
      'Factory passes this module, numeric ID, ID+hotkey, /Command, and KEY_NONE into the hotkey option, then captures this module and that exact option in bootstrap 10 Runnable.',
      'Shared dispatcher passes (event key, each registered binding, action==DOWN); mouse uses KEY_MOUSE+(button+1).',
      'Dispatcher checks key equality, owning module enabled, screen gate, optional secondary gate, physical key down and required modifiers before invoking Runnable.run().',
      'The true fluent argument writes HOHRRIHROCOROCHCIRIIRCCOICIRIR, whose getter HHCRHRHIIHOICOIIHOOHRHRICCRCHI causes a non-null current-screen class to reject dispatch.'
    ],
    locations:[
      location('auto-text-hotkey','RHOOIOOIORIIOOICHOOIICOHORIIHI','(I)L'+owners['hotkey-option']+';',[[19,'<init>'],[27,'iconst_1'],[28,'RCOHCIHCCCHCRORRCRIIIRHRRHORIR'],[33,'InvokeDynamic #10:run:'],[38,'COCICIOHOOIIHHHIRCHORHIIHOHRIR']],[177,212]),
      location('keybind-base','RCOHCIHCCCHCRORRCRIIIRHRRHORIR','(Z)'+baseReturn,[[2,'HOHRRIHROCOROCHCIRIIRCCOICIRIR']],[64,67]),
      location('keybind-dispatcher','HRIIORRRCCIIHRRIOHOHHIHROCIOHI',desc('key-event'),[[30,'RHOIOCIROICIOCIROOOOIHRROOHRCO'],[35,'CCCHIHHCOHOROHIHOCROOCCOCROOIO'],[38,'.DOWN:'],[49,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:']],[46,49]),
      location('keybind-dispatcher','ICOIIRIRRICCHHCCHRIHCHIROCOOHO',desc('mouse-event'),[[1,'HHCRHOORHRRCIHIHORIROOIOCCRCRI'],[47,'valueOf:'],[60,'.DOWN:'],[71,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:']],[36,43]),
      dispatch,
      location('client-util','IHORCCRIHROICOIRHOCICHIOOIHIIR','()Ljava/lang/Class;',[[3,'bridge$getCurrentScreen']],[116,134]),
    ],
    bootstrap_evidence:'evidence/auto-text-hotkey.bootstraps.txt:50-54',
    limits:['OS/window callback, event construction and runtime activation are not resolved.']
  },
  {
    id:'F2',status:'NEW_STATIC_GATE_FLOW',confidence:'high',
    summary:'Dispatcher has no down-edge/repeat suppression; auto-text burst accounting is per option and occurs before server-block policy.',
    new_relative_to:['fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:52'],
    facts:[
      'Every qualifying DOWN reaches Runnable.run(); the DOWN path does not read binding.isDown() or the raw key event boolean getter RCOHIROHORIIHHOHHRIHRCIOROOIOC().',
      'Player absent, using item, blocking, or less than 100 ms since observed blocking causes an early return.',
      'For an existing timestamp less than 1000 ms old, counter is incremented and returns only when >2; otherwise counter is removed.',
      'Timestamp is updated after the burst check but before prefix and block-chat checks. Starting from empty maps this permits three limiter-passing attempts in a rapid sequence; actual sends can be fewer.',
      'Exactly 100 ms passes the blocking-age guard; exactly 1000 ms resets the rapid-attempt counter.'
    ],
    locations:[dispatch,callback,
      location('key-event','RCOHIROHORIIHHOHHRIHRCIOROOIOC','()Z',[[1,'RROOHRRIHCICIORHRHCIRRRIIROICI']],[116,119]),
      location('auto-text-hotkey','lambda$new$0',tickDescriptor,[[9,'bridge$isBlocking:()Z'],[21,'COCRORRCIRHOICHOHHOIOHHROHIIRH']],[57,63]),
      location('auto-text-hotkey','<init>','()V',[[64,'InvokeDynamic #0:accept:'],[69,'handle:']],[56,64]),
    ],
    limits:['No proof of how many DOWN events an actual keyboard adapter emits; the event constructor has no direct invocation in the complete existing reference index.','The 1000 ms interval is relative to the last attempt passing the burst check, not a fixed wall-clock window and not necessarily the last successful send.']
  },
  {
    id:'F3',status:'NEW_STATIC_ARGUMENT_FLOW',confidence:'high',
    summary:'Blocked-input matching is lowercased prefix matching; the unchanged slash-prefixed string goes to sendCommand, while block-chat applies only to the other branch.',
    new_relative_to:['fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:52'],
    facts:[
      'BLOCK_TEXT_INPUTS controls whether BLOCKED_TEXT_INPUTS is exposed; absent provider falls back to an empty list.',
      'Matcher calls String.toLowerCase() on candidate and configured prefix, then String.startsWith(); no trim, regular expression, or command-token boundary is present in this matcher.',
      'A blocked prefix returns before either send call. Otherwise strings starting with / go unchanged to bridge$sendCommand(String), with the slash retained by this caller.',
      'Only the non-slash branch reads BLOCK_CHAT_MESSAGE_TEXT_INPUTS before bridge$sendChatMessage(String).',
      'notifyOnBlockedInput gates the hotkeyBlockedByServerPopup notification request; rendering/display or server availability is not established.'
    ],
    locations:[callback,
      location('auto-text-hotkey','OCCOOHCOCHHIHRCRIIRHHIOIIOHICH','()Z',[[4,'InvokeDynamic #6:test:'],[9,'Optional.filter:'],[12,'Optional.isPresent:']],[163,165]),
      location('auto-text-hotkey','CROOHRCORICIRCHOCRRCCCOCHCROHC','()Ljava/util/List;',[[4,'InvokeDynamic #7:test:'],[12,'InvokeDynamic #8:apply:'],[20,'Collections.emptyList:'],[23,'Optional.orElse:']],[167,169]),
      location('auto-text-hotkey','CRRRHIIOROHIIOHRHHHRHOHIHCROHC',providerArg+'Z',[[4,'BLOCK_CHAT_MESSAGE_TEXT_INPUTS'],[7,'Options.get:']],[164,164]),
      location('auto-text-hotkey','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',providerArg+'Z',[[4,'BLOCK_TEXT_INPUTS'],[7,'Options.get:']],[168,168]),
      location('auto-text-hotkey','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',providerArg+'Ljava/util/List;',[[4,'BLOCKED_TEXT_INPUTS'],[7,'Options.get:']],[168,168]),
      location('auto-text-hotkey','COOCOOOHIOOOOCHRIRIRORHOHIOCHR','(Ljava/lang/String;Ljava/lang/String;)Z',[[1,'String.toLowerCase'],[5,'String.toLowerCase'],[8,'String.startsWith']],[198,200]),
      location('auto-text-hotkey','OHOIHIRCIRCHIOIHCIIHCRCRCICHCC','()V',[[4,'CRROCOHOCHOCHHCOCRCRHCOROOIIIR'],[19,'hotkeyBlockedByServerPopup'],[28,'COIHICCCHICIOOOOICOOIIRRHIRRIR']],[171,174]),
    ],
    bootstrap_evidence:'evidence/auto-text-hotkey.bootstraps.txt:32-46,55-59',
    limits:['Options are provider values, not observed server state.','No chat, command, notification, or network operation was executed.']
  },
  {
    id:'F4',status:'NEW_STATIC_DISPATCH_AND_GATE_FLOW',confidence:'high',
    summary:'TOGGLE_SNEAK handles both sneak and sprint with (action,effectiveKey); DOWN records clocks, and non-DOWN changes state on inclusive 200/400 ms gates.',
    new_relative_to:['fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:45-65'],
    facts:[
      'Keyboard wrapper calls helper with event action first, event key second; mouse wrapper uses event action and KEY_MOUSE+(button+1), ignoring button==-1.',
      'Helper rejects a null world-helper result or a true replay-module HRHHOCROHHIOHRRHIHRICRIOORICRO()Z predicate, then handles a non-null screen-helper result before DOWN/UP logic.',
      'DOWN records sneak/sprint press timestamps for enabled matching options and sets sprint-held marker; it returns false, so wrappers do not cancel that path.',
      'Each matching DOWN overwrites its timestamp; elapsed time is measured from the most recent matching DOWN delivered to this handler, not a separately preserved initial edge.',
      'Non-DOWN clears the matching sprint-held marker. When not flying, sneak toggles if elapsed<=200; sprint toggles if elapsed<=400. Sneak is checked first.',
      'Successful toggle returns true and the wrapper cancels the original event. Effective keys come from override settings when enabled, otherwise from the Minecraft game binding.',
      'Changing an override changes the trigger key, while bridge$setKeyBindState still targets the game sneak or sprint binding.',
      'getId() is TOGGLE_SNEAK; Toggle Sprint and ToggleSprint appear as metadata aliases, not a separately proven TOGGLE_SPRINT owner.'
    ],
    locations:[
      location('toggle-sneak','CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',desc('key-event'),[[2,'CCCHIHHCOHOROHIHOCROOCCOCROOIO'],[6,'RHOIOCIROICIOCIROOOOIHRROOHRCO'],[9,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:'],[16,'cancel:()V']],[144,147]),
      location('toggle-sneak','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',desc('mouse-event'),[[5,'if_icmpeq'],[19,'valueOf:'],[25,'CCCHIHHCOHOROHIHOCROOCCOCROOIO'],[29,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:'],[36,'cancel:()V']],[135,141]),
      toggle,
      location('toggle-sneak','CCCRIOHHOCCORRHCCOOOIHCCIRCHHI',keyRet,[[17,'RHOIOCIROICIOCIROOOOIHRROOHRCO'],[25,'bridge$keyBindSprint'],[30,'bridge$getKey']],[194,199]),
      location('toggle-sneak','HRCCICOCIRIHIRHIHOHHIHOOOCOCRH',keyRet,[[17,'RHOIOCIROICIOCIROOOOIHRROOHRCO'],[25,'bridge$keyBindSneak'],[30,'bridge$getKey']],[201,206]),
    ],
    bootstrap_evidence:'evidence/toggle-sneak.bootstraps.txt:2-26',
    limits:['The two enum constants are UP and DOWN; the helper technically branches on !=DOWN rather than explicitly comparing UP.','No raw keyboard/mouse producer, delivery ordering, flying adapter, or running client was tested.']
  },
  {
    id:'F5',status:'NEW_STATIC_RESET_AND_WRITE_ARGUMENTS',confidence:'high',
    summary:'An input while a screen is open resets press bookkeeping but preserves logical toggle flags; actual binding writes and version-deferred writes have exact boolean operands.',
    new_relative_to:['fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:45-65'],
    facts:[
      'After world/replay gates, open-screen input sets both press timestamps to 0 and sprint-held marker false; it does not clear stored sneak or sprint toggles.',
      'Screen branch returns storedSneak && containerAllowed && eventKey==effectiveSneakKey. containerAllowed is toggleSneakContainer && !serverClassifier(HYPIXEL).',
      'Screen-event callback writes stored sprint when toggleSprint is true, and stored sneak when toggleSneak is true and differs from current key state.',
      'It separately passes false to game sneak binding when event-carried screen is nonnull, not the Lunar wrapper type, sneak binding is down, and containerAllowed is false.',
      'For version enum member HIIOHORROIOIHRIIHRHIOORHICRCCO, successful toggle clears a per-binding applied flag; constructor registers a CCIHRC... event callback only for that same version.',
      'That deferred callback passes stored sprint/sneak to bridge$setKeyBindState and sets the respective applied flags true.',
      'Public OCHOROORRCCHCOIHRRIHIRRROROROO() only assigns stored sprint from toggleSprint option; no direct caller was found in the existing reference index, so default toggleSprint=true is not evidence the stored sprint latch starts true.'
    ],
    locations:[toggle,
      location('toggle-sneak','HRROIRCOCCOROIIOIRHICICHIHHHII','()Z',[[13,'.HYPIXEL:'],[16,'CRRRHIIOROHIIOHRHHHRHOHIHCROHC:']],[131,133]),
      location('toggle-sneak','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',desc('screen-event'),[[26,'bridge$setKeyBindState:(Z)V'],[64,'bridge$setKeyBindState:(Z)V'],[119,'iconst_0'],[120,'bridge$setKeyBindState:(Z)V']],[111,120]),
      location('toggle-sneak','OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V',[[20,'bridge$setKeyBindState:(Z)V'],[27,'HHCOOHICRICORCICCIRHHIRHRRRROR'],[50,'bridge$setKeyBindState:(Z)V'],[57,'HOHIICRCHIHRCCROCHRHCHIRHRIOOH']],[68,76]),
      location('toggle-sneak','<init>','()V',[[203,'handle:'],[215,'handle:'],[239,'handle:'],[245,'HIIOHORROIOIHRIIHRHIOORHICRCCO'],[260,'handle:']],[46,55]),
      location('toggle-sneak','OCHOROORRCCHCOIHRRIHIRRROROROO','()V',[[11,'RRCRHIOHOORHIHOIICIIHOIORRCHCR']],[208,210]),
    ],
    limits:['No disconnect/disable/global reset or release guarantee is proved; inherited lifecycle and external adapters remain separate questions.','Version enum is preserved symbolically; this report does not guess its Minecraft version name or event cadence.']
  },
  {
    id:'F6',status:'NEW_STATIC_RESET_ARGUMENTS',confidence:'high',
    summary:'Hotkey option reset passes KEY_NONE,false,false,false; replacement/removal detaches old bindings from two registries.',
    new_relative_to:['fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:52','fabric-mod/docs/deobfuscation/NATIVE-SETTINGS-CONTROLS.md:45'],
    facts:[
      'Option.reset() invokes inherited value reset then the nested binding setter with (KEY_NONE,false,false,false).',
      'This reset method does not unregister the option binding; unregistration is a separate operation.',
      'Replacing the list calls binding.remove() and shared dispatcher remove(binding) for each old binding, then installs the new list.',
      'Reindexing likewise removes old bindings from both registries and creates replacement options with consecutive indices, migrates JSON keys, and assigns the new list.'
    ],
    locations:[
      location('hotkey-option','reset','()V',[[1,'.reset:()V'],[8,'.KEY_NONE:'],[11,'iconst_0'],[12,'iconst_0'],[13,'iconst_0'],[14,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:']],[52,56]),
      location('auto-text-hotkey','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC','(Ljava/util/ArrayList;)V',[[33,'remove:()V'],[40,'CRRRHIIOROHIIOHRHHHRHOHIHCROHC:']],[114,125]),
      location('auto-text-hotkey','HOHHHHICIRICIHRHRCCRCHIHHRICCC','()V',[[41,'remove:()V'],[48,'CRRRHIIOROHIIOHRHHHRHOHIHCROHC:']],[243,262]),
      location('keybind-dispatcher','CRRRHIIOROHIIOHRHHHRHOHIHCROHC',desc('keybind-base'),[[4,'java/util/List.remove:']],[32,34]),
      location('keybind-setting','remove','()V',[[0,'COCORRRIRRHHOHCRCOCRCHHCRHHRIH'],[4,'java/util/Set.remove:']],[204,206]),
    ],
    limits:['No complete disable/reload listener-teardown proof and no runtime persistence migration test.','UI add maximum and malformed or >50 loaded IDs are not certified as fully reviewed in this report.']
  },
];
const anchorChecks=checks;
// Match each retained invokedynamic site to its exact implementation handle.
const lambdaLinkage=[];
function binding(label,caller,callerDescriptor,pc,index,implementation,implementationDescriptor) {
  const method=methods.get([label,caller,callerDescriptor].join('|'));
  const site=method?.instructions.find(x=>x.pc===pc);
  if(!site || !site.operands.includes('InvokeDynamic #'+index+':'))throw new Error('Lambda site mismatch '+label+' '+pc);
  const file=path.join(out,'evidence',label+'.bootstraps.txt');
  const lines=fs.readFileSync(file,'utf8').split(/\r?\n/);
  const start=lines.findIndex(x=>x.startsWith('  '+index+':'));
  if(start<0)throw new Error('Missing bootstrap '+label+' '+index);
  let end=start+1;
  while(end<lines.length && !/^  \d+:/.test(lines[end]) && !/^InnerClasses:/.test(lines[end]))end++;
  const expected=owners[label]+'.'+implementation+':'+implementationDescriptor;
  const implementationLine=lines.slice(start,end).findIndex(x=>x.includes('REF_invoke') && x.includes(expected));
  if(implementationLine<0)throw new Error('Implementation handle mismatch '+expected);
  lambdaLinkage.push({owner:owners[label],caller,caller_descriptor:callerDescriptor,pc,bootstrap_index:index,implementation_owner:owners[label],implementation,implementation_descriptor:implementationDescriptor,site_evidence_line:site.evidence_line,bootstrap_file:path.relative(out,file).replaceAll('\\','/'),bootstrap_evidence_line:start+implementationLine+1});
}
binding('keybind-dispatcher','<init>','()V',8,0,'HRIIORRRCCIIHRRIOHOHHIHROCIOHI',desc('key-event'));
binding('keybind-dispatcher','<init>','()V',20,1,'ICOIIRIRRICCHHCCHRIHCHIROCOOHO',desc('mouse-event'));
binding('auto-text-hotkey','RHOOIOOIORIIOOICHOOIICOHORIIHI','(I)L'+owners['hotkey-option']+';',33,10,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',hotkeyCallbackDescriptor);
binding('auto-text-hotkey','<init>','()V',64,0,'lambda$new$0',tickDescriptor);
binding('auto-text-hotkey','OCCOOHCOCHHIHRCRIIRHHIOIIOHICH','()Z',4,6,'CRRRHIIOROHIIOHRHHHRHOHIHCROHC',providerArg+'Z');
binding('auto-text-hotkey','CROOHRCORICIRCHOCRRCCCOCHCROHC','()Ljava/util/List;',4,7,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',providerArg+'Z');
binding('auto-text-hotkey','CROOHRCORICIRCHOCRRCCCOCHCROHC','()Ljava/util/List;',12,8,'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',providerArg+'Ljava/util/List;');
binding('auto-text-hotkey','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',hotkeyCallbackDescriptor,206,11,'COOCOOOHIOOOOCHRIRIRORHOHIOCHR','(Ljava/lang/String;Ljava/lang/String;)Z');
binding('toggle-sneak','<init>','()V',198,0,'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC',desc('key-event'));
binding('toggle-sneak','<init>','()V',210,1,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',desc('screen-event'));
binding('toggle-sneak','<init>','()V',234,3,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO',desc('mouse-event'));
binding('toggle-sneak','<init>','()V',255,4,'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO','(Lcom/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO/CCIHRCIHIIRIRCCRORROORHRRRICCC;)V');
checks+=lambdaLinkage.length;
// Stronger negative checks are explicitly limited to the inspected methods/index.
const d=methods.get(['keybind-dispatcher','CIOOHHCHIIHOOIIRRIIHHRCOICOIOC',dispatchDescriptor].join('|'));
if(d.instructions.filter(x=>x.pc<142).some(x=>x.operands.includes('.isDown:')))throw new Error('Unexpected edge gate');
if([...methods.entries()].filter(([k])=>k.startsWith('keybind-dispatcher|')).some(([,m])=>m.instructions.some(x=>x.operands.includes('RCOHIROHORIIHHOHHRIHRCIOROOIOC'))))throw new Error('Unexpected raw event flag use');
checks+=2;
function csv(text) {
  const lines=text.trimEnd().split(/\r?\n/); const parse=line=>{
    const result=[];let v='',q=false;
    for(let i=0;i<line.length;i++) {const c=line[i];if(c==='"'){if(q&&line[i+1]==='"'){v+='"';i++;}else q=!q;}else if(c===','&&!q){result.push(v);v='';}else v+=c;}
    result.push(v);return result;
  };
  const fields=parse(lines.shift());
  return lines.map(line=>Object.fromEntries(parse(line).map((v,i)=>[fields[i],v])));
}
const refs=csv(fs.readFileSync(path.join(out,'evidence/inbound-selected.csv'),'utf8'));
const bs=csv(fs.readFileSync(path.join(out,'evidence/bootstrap-selected.csv'),'utf8'));
const eventOwners=new Set([owners['key-event'],owners['mouse-event']]);
const directConstructors=refs.filter(r=>eventOwners.has(r.target_owner)&&r.target_name==='<init>');
const constructorHandles=bs.filter(r=>eventOwners.has(r.target_owner)&&(r.target_name==='<init>'||r.handle_kind==='newInvokeSpecial'));
const summaryPath=path.join(root,'fabric-mod/docs/generated/deobfuscation-bytecode-summary.json');
const summary=JSON.parse(fs.readFileSync(summaryPath,'utf8'));
const indexChecks={jar_matches_summary:manifest.jar.sha256===summary.input.sha256,references_match_summary:manifest.reference_index.sha256===summary.artifacts['references.csv'].sha256,bootstrap_matches_summary:manifest.bootstrap_index.sha256===summary.artifacts['bootstrap-linkage.csv'].sha256};
if(Object.values(indexChecks).some(v=>!v))throw new Error('Input index mismatch '+JSON.stringify(indexChecks));
checks+=3;
const hashFile=file=>crypto.createHash('sha256').update(fs.readFileSync(path.join(root,file))).digest('hex');
const currentInputHashes=[manifest.jar,manifest.reference_index,manifest.bootstrap_index].map(x=>({path:x.path,matches:hashFile(x.path)===x.sha256}));
const sourceHashes=manifest.inputs.filter(x=>x.source_path).map(x=>({path:x.source_path,matches:hashFile(x.source_path)===x.source_sha256}));
if([...currentInputHashes,...sourceHashes].some(x=>!x.matches))throw new Error('An inspected input changed');
checks+=currentInputHashes.length+sourceHashes.length;
const negative={direct_event_constructor_calls_in_complete_index:directConstructors.length,event_constructor_handles_in_complete_bootstrap_index:constructorHandles.length,direct_sprint_initialization_method_calls:refs.filter(r=>r.target_owner===owners['toggle-sneak']&&r.target_name==='OCHOROORRCCHCOIHRRIHIRRROROROO').length};
if(Object.values(negative).some(v=>v!==0))throw new Error('Unexpected negative-boundary finding '+JSON.stringify(negative));
checks+=3;
const allLocations=new Map();
for(const f of findings)for(const l of f.locations)allLocations.set(l.owner+'|'+l.method+'|'+l.descriptor,l);
const inspection={status:'PASS',kind:'static evidence consistency only',instruction_anchor_checks:anchorChecks,lambda_implementation_checks:lambdaLinkage.length,current_input_hash_checks:currentInputHashes.length+sourceHashes.length,additional_checks:8,total_checks:checks,unique_method_locations:allLocations.size,index_checks:indexChecks,current_input_hashes:currentInputHashes,readable_source_hashes:sourceHashes,negative_index_boundaries:negative};
fs.writeFileSync(path.join(out,'evidence/verification.json'),JSON.stringify(inspection,null,2)+'\n');
fs.writeFileSync(path.join(out,'evidence/method-locations.json'),JSON.stringify([...allLocations.values()],null,2)+'\n');
const result={
  task:30,topic:'30-auto-input-flow',date:'2026-12-01',status:'STATIC_FLOW_RESOLVED_WITH_EXPLICIT_LIMITS',new_proof_obtained:true,
  scope:['AUTO_TEXT_HOTKEY input dispatch/gates/reset','TOGGLE_SNEAK and its sprint branch input dispatch/gates/reset'],
  excluded:['camera task29','AUTO_TEXT_ACTIONS full behavior','runtime injection','services/network','shared code and admission edits'],
  original_jar:manifest.jar,compiler:{used:false,emitted_target_identities:0,reason:'Flow-only task; original classfiles inspected with javap 21.0.11.'},
  tools:manifest.tools,measurements:{original_classes_disassembled:Object.keys(owners).length,reference_rows_retained:manifest.reference_rows,bootstrap_rows_retained:manifest.bootstrap_selected_rows,findings:findings.length,...inspection},
  findings,
  lambda_linkage:lambdaLinkage,
  evidence_manifest:'evidence/manifest.json',verification:'evidence/verification.json',method_locations:'evidence/method-locations.json',
  commands_run:[
    {command:'python decompiled/agent45-wave2/30-auto-input-flow/collect_evidence.py',exit_code:1,outcome:'Python unavailable; no target execution or evidence generated; temporary own Python script replaced by Node implementation'},
    {command:'node decompiled/agent45-wave2/30-auto-input-flow/collect-evidence.mjs',exit_code:0,outcome:'12 bounded javap disassemblies, selected reference rows, source/class/input hashes'},
    {command:'node decompiled/agent45-wave2/30-auto-input-flow/extend-evidence.mjs',exit_code:0,outcome:'4 additional bounded disassemblies, 3 bootstrap excerpts, selected bootstrap rows'},
    {command:'node decompiled/agent45-wave2/30-auto-input-flow/finalize.mjs',exit_code:1,outcome:'First validation run stopped before report outputs: deferred sprint flag field write is pc 27, not pc 26; sneak counterpart is pc 57, not pc 56. Corrected from saved original javap, then reran.'},
    {command:'node decompiled/agent45-wave2/30-auto-input-flow/finalize.mjs',exit_code:0,outcome:'Saved static evidence checks, full method descriptors/offsets, result.json'}
  ],
  read_only_inspections:'Dedicated read/grep/glob plus PowerShell Import-Csv filters and git status --short --untracked-files=all -- decompiled/agent45-wave2/30-auto-input-flow; no repository mutation outside this task directory.',
  limitations:[
    'Static operands and lambda linkage are not evidence of actual class initialization, event delivery, runtime activation, or input behavior.',
    'No original target was executed, no input was injected, no network or services were contacted, and no nested agents were spawned.',
    'No direct key/mouse event construction site or constructor MethodHandle occurs in the complete supplied indexes. Their native/window adapter and repeat-event mapping therefore remain unproven.',
    'No proof of disconnect/disable release guarantees, inherited lifecycle completeness, or listener ordering across module enable transitions.',
    'No recovery candidate, whole-client readiness, original source identity, or module behavioralReviewCompleted admission is claimed.'
  ],
  next_action:'Locate the repository-supplied version/native input adapter that constructs key/mouse events; statically resolve its (key,action,boolean) operands and lifecycle calls before making any runtime claim.',
};
function walk(dir){return fs.readdirSync(dir,{withFileTypes:true}).flatMap(e=>e.isDirectory()?walk(path.join(dir,e.name)):[path.relative(root,path.join(dir,e.name)).replaceAll('\\','/')]);}
result.changed_files=[...new Set([...walk(out),'decompiled/agent45-wave2/30-auto-input-flow/REPORT.md','decompiled/agent45-wave2/30-auto-input-flow/result.json'])].sort();
result.exact_tool_commands=manifest.commands;
fs.writeFileSync(path.join(out,'result.json'),JSON.stringify(result,null,2)+'\n');
console.log(JSON.stringify({status:result.status,findings:findings.length,verification:{status:inspection.status,instruction_anchor_checks:inspection.instruction_anchor_checks,lambda_implementation_checks:inspection.lambda_implementation_checks,current_input_hash_checks:inspection.current_input_hash_checks,additional_checks:inspection.additional_checks,total_checks:inspection.total_checks,unique_method_locations:inspection.unique_method_locations},changed_files:result.changed_files.length},null,2));
