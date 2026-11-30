'use strict';
// Qualify the observed context drift; never rewrite native or earlier review receipts.
const fs=require('node:fs'),cp=require('node:child_process'),A=require('node:assert/strict'),crypto=require('node:crypto');
const prefix='C:/Users/PC/AppData/Local/Temp/opencode/input-v9-main-';
const sha=b=>crypto.createHash('sha256').update(b).digest('hex'),j=p=>JSON.parse(fs.readFileSync(p,'utf8'));
const names=['qualified-pair-projection','drift-current-projection','context-qualification'];
for(const n of names)A(!fs.existsSync(prefix+n+'.json'),'Completed qualification exists; do not replay');
const original=j(prefix+'pair-projection.json'),rows=original.pairs.filter(r=>/[\\/]\.gitignore$/i.test(r.path));A.equal(rows.length,1);
const row=rows[0],commit='ca5aa5d5e3ab3ca908e700b2ca489a3f1c090d6a';
const before=cp.execFileSync('git',['show',commit+'^:.gitignore']),after=cp.execFileSync('git',['show',commit+':.gitignore']);
A.equal(sha(before),row.beforeSha256);A.equal(row.beforeSha256,row.afterSha256);A.equal(sha(after),'4dbc0deabe1ce924f9936f9ee0cd576f13da9c1919910f12d2c43214cc7a661b');A(fs.readFileSync('.gitignore').equals(after));
const addition='!/decompiled/roundtrip-candidates/input-controls-v8/evidence/logs/\n';
A(after.equals(Buffer.from(before.toString('utf8').replace('!/decompiled/roundtrip-candidates/input-controls-v7/evidence/logs/\n','!/decompiled/roundtrip-candidates/input-controls-v7/evidence/logs/\n'+addition))));
const date=cp.execFileSync('git',['show','-s','--format=%cI',commit],{encoding:'utf8'}).trim();A(Date.parse(date)>Date.parse(row.nativeTerminal.observedAtUtc));
const pairs=original.pairs.filter(r=>r!==row);A.equal(pairs.length,1130);
const qualified={schema:'main-input-v9-context-qualified-current-pairs-v1',source_projection:prefix+'pair-projection.json',source_projection_sha256:sha(fs.readFileSync(prefix+'pair-projection.json')),pairs};
const current={schema:'main-input-v9-context-drift-current-pin-v1',files:[{path:row.path,sha256:sha(after),bytes:after.length,timing:'Current bytes after the known later context commit; not a historical unchanged pair'}]};
const report={schema:'main-input-v9-context-qualification-v1',status:'KNOWN_LATER_GITIGNORE_CONTEXT_DRIFT_PRESERVED',initial_generic_artifact_hash_check:{status:'VERIFIED',unique_hashes:77,inventories:2,replayed:false},initial_generic_protected_hash_check:{status:'FAILED',reason:'Protected file drift: .gitignore',success_claimed:false},native_row_preserved:row,known_change:{commit,committed_at:date,before_git_object:commit+'^:.gitignore',after_git_object:commit+':.gitignore',current_sha256:sha(after),current_bytes:after.length,exact_added_line:addition.trim(),native_terminal_before_known_commit:true},qualified_unchanged_current_pairs:1130,context_drift_rows:1,original_python_current_only_pins:3,initial_late_pins:3,qualified_current_pair_late_pins:2,compiler_sources_and_tools_in_this_delta:false,whole_context_unchanged:false,native_terminal_claim_unchanged_at_its_own_time_preserved:true,reviewer_replayed:false,successful_hash_check_replayed:false,native_evidence_edited:false,note:'The unchanged three source/compiler inputs, native target/tool argv, archived ordinary emissions and frozen strict report remain the semantic evidence. The later Git ignore exception changes preservation of historical v8 logs and is explicitly excluded from current unchanged pairs; it is never silently upgraded to protection.'};
function write(n,v){const b=JSON.stringify(v,null,2)+'\n';fs.writeFileSync(prefix+n+'.json',b,{flag:'wx'});A.equal(fs.readFileSync(prefix+n+'.json','utf8'),b);}
report.development_history=['The new context qualifier first assumed CRLF for Git blob content and stopped before outputs; targeted raw-byte counts showed LF in both pinned versions. The exact addition is reconstructed with the actual LF bytes. No native evidence or successful check was replayed.'];
write(names[0],qualified);write(names[1],current);write(names[2],report);
console.log(JSON.stringify({status:report.status,qualified_current_pairs:1130,context_drift_rows:1,current_context_commit:commit,full_context_unchanged:false}));
