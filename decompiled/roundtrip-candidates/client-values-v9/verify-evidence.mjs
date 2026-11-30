import fs from 'node:fs';
import path from 'node:path';
import {root,own,build,pin,json,walk,sha,now} from './evidence-lib.mjs';
import {unzip,metadata} from './archive.mjs';
const load=p=>JSON.parse(fs.readFileSync(p,'utf8').replace(/^\uFEFF/,''));
const sel=load(own+'/compile-selection.json'),sub=load(own+'/hypothesis-subset01.json'),comp=load(own+'/evidence/subset01/compile-result.json'),raw=load(own+'/evidence/subset01/strict-raw.json'),final=load(own+'/evidence/subset01/strict-final.json'),stages=load(own+'/evidence/subset01/ordered-stages.json'),frame=load(own+'/evidence/subset01/frame-report.json');
const checks=[];const need=(name,ok,details=null)=>{checks.push({name,passed:!!ok,details});if(!ok)throw Error(name);};
need('subset compiled with numeric zero exit and complete source closures',comp.compileReceipt.exitCode===0&&comp.closure.missing.length===0&&comp.closure.unexpected.length===0&&comp.closure.actual.length===6);
need('raw report retains all six results including the frame failure',raw.selected===6&&raw.matched===5&&raw.mismatched===1&&raw.unresolved===0&&raw.results.length===6);
need('strict final is a full scope success',final.selected===6&&final.matched===6&&final.mismatched===0&&final.unresolved===0&&final.original_missing===0&&final.errors.length===0&&final.selected_scope_matches===true);
need('strict policy unchanged',raw.comparison_policy==='resolved-class-structure-v1'||raw.policy==='resolved-class-structure-v1',Object.keys(raw));
const brid=load(own+'/evidence/subset01/compiler-input-bridge.json');
for(const s of brid.sources){need('identity source/compiler input bridge '+s.owner,[s.rawSource,s.candidateSource,s.actualCompilerInput].every(p=>sha(fs.readFileSync(p))===s.actualCompilerInputSha256));}
const reservations=load(root+'/decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json');
need('no conservative reservation overlap',sub.selectedOwners.every(o=>!reservations.reserved_owners.includes(o)));
need('no initially removed original source fallback',sub.closure.allOriginalSelectedImplementationsRemainExcluded===true&&sub.clientDependencyEdges.every(e=>e.selected));
const deps=load(own+'/evidence/compile-dependencies.json'),de=unzip(fs.readFileSync(deps.archive.path));need('no client implementation enters javac lookup',de.every(e=>!e.name.startsWith('com/moonsworth/lunar/'))&&de.length===12);
for(const name of ['namespace','synthetic-names','captured-fields']){const a=load(own+'/evidence/subset01/'+name+'-native-noop-audit.json');need(name+' native per-class NOOP audits',a.selected===6&&a.classes.length===6&&a.allCandidateBytesIdentical&&a.classes.every(c=>c.inputSha256===c.outputSha256&&c.byteIdentical));}
need('native frame audit covers all emitted classes',frame.classes.length===6&&frame.original_code_or_frames_consulted===false&&frame.target_class_loading_or_execution===false&&frame.compute_frames_or_maxs===false);
need('frame pruning has no unproved native acceptance',frame.classes.every(c=>c.only_stackmap_attribute_bytes_and_lengths_changed===true&&c.idempotent===true));
const rawInv=load(own+'/evidence/subset01/raw-classes.json').completeEmittedClasses,finalInv=load(own+'/evidence/subset01/frames-classes.json').completeEmittedClasses;
for(const c of frame.classes){const before=rawInv.find(r=>r.entry===c.entry),after=finalInv.find(r=>r.entry===c.entry);need('frame stage hash bridge '+c.entry,before?.sha256===c.input_sha256&&after?.sha256===c.output_sha256);}
const changed=frame.classes.filter(c=>c.input_sha256!==c.output_sha256).map(c=>c.entry);need('only the random adapter requires adaptation',changed.length===1&&changed[0].endsWith('/ORRHOCCIOCCOHRHRRCRHRCROROCIOI.class'),changed);
const archived=[];
for(const p of walk(own).filter(p=>p.endsWith('.jar.inventory.json'))){const a=load(p),b=fs.readFileSync(a.path),entries=unzip(b);need('complete archive container '+path.basename(a.path),sha(b)===a.sha256&&b.length===a.bytes&&entries.length===a.entryCount);for(const row of a.entries){const hit=entries.filter(e=>e.name===row.entry);need('archive member '+row.entry,hit.length===1&&sha(hit[0].bytes())===row.sha256&&hit[0].length===row.bytes);}archived.push({path:a.path,sha256:a.sha256,bytes:a.bytes,entries:a.entryCount});}
json(own+'/evidence/verification.json',{schema:'client-values-v9-evidence-verification-v1',verifiedAt:now(),checks,checkCount:checks.length,failedChecks:checks.filter(c=>!c.passed).length,archives:archived,ordinaryEntries:raw.results.filter(r=>r.status==='MATCH').map(r=>r.entry),adaptedEntries:changed,toolPolicyExtension:false});
console.log(JSON.stringify({checks:checks.length,archives:archived.length,ordinary:5,adapted:1,finalMatches:6},null,2));
