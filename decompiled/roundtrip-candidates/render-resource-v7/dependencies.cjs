const c=require('./common.cjs');const{fs,path,OWN,BUILD,EVIDENCE,JDK,abs,rel,hash,sha,json,write,pin,run,zipRead,zipWrite,classInfo}=c;
if(fs.existsSync(path.join(EVIDENCE,'dependency-inputs.json')))throw Error('Already prepared');
const prior='decompiled/roundtrip-candidates/resource-render-v6/evidence/dependency-view-audit.json';const audit=json(prior);
const donorPaths=[...new Set(audit.entries.map(e=>e.donor))];pin(donorPaths);
const late=['fabric-mod/tools/deobfuscation/PruneDeadFrameLocals.java','decompiled/roundtrip-candidates/dependency-inputs-v5/read-input-pins.json'];pin(late,'late orientation inspection pin');
const view=zipRead(audit.view),original=zipRead('lunar-original.jar');
if(hash(audit.view)!==audit.view_sha256||view.size!==2951||view.size!==audit.entries.length)throw Error('Saved view integrity');
const donors=new Map(donorPaths.map(p=>[p,zipRead(p)]));const entries=[];
function validate(name,bytes,donor,map){
 if(!name.endsWith('.class')||classInfo(bytes).owner+'.class'!==name)throw Error('Entry owner mismatch '+name);
 if(original.has(name))throw Error('Original/dependency owner collision '+name);
 if([...map.keys()].some(k=>/^META-INF\/versions\/\d+\//.test(k)&&k.replace(/^META-INF\/versions\/\d+\//,'')===name))throw Error('MR ambiguity '+name);
 if(!map.has(name)||sha(bytes)!==sha(map.get(name)))throw Error('Changed donor bytes '+name);
 if(entries.some(e=>e.entry===name))throw Error('Conflicting admitted owner '+name);
 entries.push({entry:name,donor,sha256:sha(bytes),bytes:bytes.length,binary_owner_checked:true,multi_release_alternatives:0});
}
for(const r of audit.entries){const b=view.get(r.entry);if(!b||sha(b)!==r.sha256)throw Error('View audit mismatch '+r.entry);validate(r.entry,b,r.donor,donors.get(r.donor));}
for(const r of audit.excluded)if(view.has(r.entry))throw Error('Excluded ambiguous owner present '+r.entry);
const genesis=path.join(process.env.USERPROFILE,'Downloads/LunarStandaloneData/runtime/genesis-0.1.0-SNAPSHOT-all.jar');pin([genesis]);
const g=zipRead(genesis);if(hash(genesis)!=='bb49964cb7458e618545b8981a1ee6b2deb81cf44ce8d79e0ce1eb96aeda12c0')throw Error('Actual catalog supplier changed');
const extra=['com/moonsworth/lunar/ichor/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class','com/moonsworth/lunar/ichor/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'];
for(const n of extra){if(!g.has(n))throw Error('Missing genuine input '+n);validate(n,g.get(n),rel(genesis),g);view.set(n,g.get(n));}
const dest=path.join(OWN,'evidence/dependencies/exact-compile-inputs.zip');const receipt=zipWrite(dest,[...view]);
const controls={admitted_saved_view03_only:true,rejected_view01_or_02_opened:false,all_six_ambiguous_owners_absent:audit.excluded.every(r=>!view.has(r.entry)),unchanged_original_donor_bytes:entries.length,duplicate_names_rejected_by_zip_reader:true,entry_identity_checked:entries.length,jar_donors_not_appended:true};
write(path.join(EVIDENCE,'dependency-inputs.json'),{schema:'render-resource-v7-exact-entry-inputs',view:rel(dest),sha256:receipt.sha256,entries,entry_count:entries.length,excluded_ambiguous_owners:audit.excluded,donors:[...donorPaths,genesis].map(p=>({path:rel(p),sha256:hash(p)})),controls,source_of_extra:'Existing genuine local Genesis archive from v5 catalog; exact two Ichor owners needed by new buffer/provider sources. No ambiguous LWJGL owner supplied or arbitrarily resolved.',checked_complete_readback:receipt.complete_readback});
run('inspect-genuine-loader',`${JDK}/bin/javap.exe`,['-classpath',abs(dest),'-p','-s','com.moonsworth.lunar.ichor.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'],[genesis,dest]);
console.log(JSON.stringify({entries:entries.length,view:rel(dest),sha256:receipt.sha256,controls},null,2));
