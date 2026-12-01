'use strict';
const fs=require('fs'),path=require('path'),crypto=require('crypto');
const R=path.resolve(__dirname,'../../..'),O=__dirname,sha=b=>crypto.createHash('sha256').update(b).digest('hex'),rel=p=>path.relative(R,p).replaceAll('\\','/');
const must=(x,m)=>{if(!x)throw Error(m);},consumed=[];
function bytes(p){const b=fs.readFileSync(path.resolve(R,p));consumed.push({path:p,bytes:b.length,sha256:sha(b)});return b;}
const json=p=>JSON.parse(bytes(p).toString('utf8').replace(/^\uFEFF/,''));
function zipNames(b){let e=-1;for(let i=b.length-22;i>=Math.max(0,b.length-65557);i--)if(b.readUInt32LE(i)===0x06054b50&&i+22+b.readUInt16LE(i+20)===b.length){e=i;break;}must(e>=0,'ZIP EOCD');const count=b.readUInt16LE(e+10),size=b.readUInt32LE(e+12),offset=b.readUInt32LE(e+16);must(!b.readUInt16LE(e+4)&&!b.readUInt16LE(e+6)&&b.readUInt16LE(e+8)===count&&count!==65535&&size!==0xffffffff&&offset+size<=e,'Unsupported ZIP');let p=offset;const out=[];for(let n=0;n<count;n++){must(p+46<=offset+size&&b.readUInt32LE(p)===0x02014b50,'Bad central directory');const nl=b.readUInt16LE(p+28),el=b.readUInt16LE(p+30),cl=b.readUInt16LE(p+32);must(p+46+nl+el+cl<=offset+size,'Truncated ZIP names');const name=b.subarray(p+46,p+46+nl).toString('utf8');must(!name.includes('\ufffd'),'Invalid ZIP name encoding');out.push(name);p+=46+nl+el+cl;}must(p===offset+size,'ZIP directory size differs');return out;}
const root=bytes('decompiled/roundtrip-candidates/cycle-v10-coordination/README.md');
const reservationsPath='decompiled/roundtrip-candidates/cycle-v9-coordination/reserved-inputs.json',reservations=json(reservationsPath);
const v9=json('decompiled/roundtrip-candidates/coordinator-admissions-v9/admissions-008.json');
const v10Records=[];for(let i=1;i<=8;i++)v10Records.push(json(`decompiled/roundtrip-candidates/coordinator-admissions-v10/admissions-${String(i).padStart(3,'0')}.json`));
const base=json('decompiled/roundtrip-candidates/cycle-index-v8/class-index.json');
const v10Proposal=json('decompiled/roundtrip-candidates/apollo-api-v10/accepted-classes.json');
const v10Gate=json('decompiled/roundtrip-candidates/apollo-api-v10/evidence/closure-gate.json');
const v9Gate=json('decompiled/roundtrip-candidates/apollo-api-v9/evidence/novelty-gate.json');
const v8Api=json('decompiled/roundtrip-candidates/apollo-api-v8/evidence/source-dispositions.json');
const v8Common=json('decompiled/roundtrip-candidates/apollo-common-v8/evidence/screening.json');
const v10Inv=json('decompiled/roundtrip-candidates/apollo-api-v10/inventory.json');
function seal(inv,p){const rows=inv.files??inv.artifacts;must(Array.isArray(rows),'Saved inventory schema');const x=rows.find(a=>a.path===p);must(x,'Missing sealed member '+p);const b=bytes(p);must(x.sha256===sha(b)&&(x.bytes??x.size)===b.length,'Sealed member differs '+p);return{path:p,sha256:sha(b),bytes:b.length,status:'PASS'};}
const sealChecks=[];
for(const [invPath,members] of [
 ['decompiled/roundtrip-candidates/apollo-api-v10/inventory.json',['decompiled/roundtrip-candidates/apollo-api-v10/RESULT.md','decompiled/roundtrip-candidates/apollo-api-v10/result.json','decompiled/roundtrip-candidates/apollo-api-v10/accepted-classes.json','decompiled/roundtrip-candidates/apollo-api-v10/evidence/h1-adapted-full-strict.json']],
 ['decompiled/roundtrip-candidates/apollo-api-v9/inventory.json',['decompiled/roundtrip-candidates/apollo-api-v9/RESULT.md','decompiled/roundtrip-candidates/apollo-api-v9/result.json','decompiled/roundtrip-candidates/apollo-api-v9/evidence/novelty-gate.json']],
 ['decompiled/roundtrip-candidates/apollo-api-v8/inventory.json',['decompiled/roundtrip-candidates/apollo-api-v8/evidence/source-dispositions.json']],
 ['decompiled/roundtrip-candidates/apollo-common-v8/inventory.json',['decompiled/roundtrip-candidates/apollo-common-v8/evidence/screening.json']]
]){const inv=json(invPath);for(const p of members)sealChecks.push(seal(inv,p));}
const confirmed=new Map();const reservedEntries=new Set(reservations.reserved_entries),reservedOwners=new Set(reservations.reserved_owners);
const owner=n=>n.replace(/\.class$/,'').split('$')[0];
function add(entry,kind,source){must(entry.endsWith('.class'),'Class identity');const prior=confirmed.get(entry);must(!prior||prior.source===source,'Conflicting duplicate admission '+entry);confirmed.set(entry,{entry,kind,source});reservedEntries.add(entry);reservedOwners.add(owner(entry));}
for(const x of base.classes)add(x.entry,x.pipeline,'cycle-index-v8');
must(confirmed.size===502,'cycle-index-v8 baseline count differs');
for(const c of v9.contributions){const d=json(c.path);for(const x of d.classes)add(x.entry,x.pipeline??x.classification,c.path);}
must(confirmed.size===598&&v9.current.union===598,'v9 admission union differs');
let previous={ordinary:598,adapted:0,union:598};
for(const r of v10Records){const c=r.contribution;if(!c)continue;const p=r.previous;must(p.union===previous.union,'v10 append chain union break');const d=json(c.path);const rows=d.entries??d.accepted??d.classes??[];let added=0;
  for(const x of rows){const entry=typeof x==='string'?x:x.entry;if(!entry)continue;const kind=typeof x==='string'?'adapted':(x.pipeline??x.classification??x.category??'adapted');if(confirmed.has(entry))continue;add(entry,kind,c.path);added++;}
  if(c.new_union!==undefined)must(added===c.new_union,'v10 contribution identities differ '+c.scope);
  previous=r.current;
}
const v10Current=v10Records[v10Records.length-1].current;must(v10Current.union===622,'v10 current admission differs');
for(const x of v10Proposal.entries)add(x.entry,x.classification,'apollo-api-v10-pending-proposal');
must(v10Proposal.entries.length===9,'v10 API proposal closure differs');
const oldOwners=new Map();
for(const x of v9Gate.sourceUnits??v9Gate.source_units??[])oldOwners.set(x.owner??x.source.replace(/\.java$/,''),{source:x.source??x.sourceUnit,reason:x.finalDisposition??x.savedDisposition??x.disposition??x.reason,stage:'apollo-api-v9'});
for(const x of v8Api)oldOwners.set(x.source.replace(/\.java$/,''),{source:x.source,reason:x.finalDisposition,stage:'apollo-api-v8'});
for(const x of v8Common.units.filter(u=>u.unit.startsWith('com/lunarclient/apollo/option/')))oldOwners.set(x.unit.replace(/\.java$/,''),{source:x.unit,reason:x.decision,stage:'apollo-common-v8'});
for(const x of v10Gate.source_units??[])oldOwners.set(x.source.replace(/\.java$/,''),{source:x.source,reason:x.disposition,stage:'apollo-api-v10'});
for(const e of v10Proposal.entries)oldOwners.set(e.owner,{source:e.source_unit,reason:'PENDING_V10_API_PROPOSAL',stage:'apollo-api-v10'});
// Boundary is declaration/API packages; protobuf payload/common/runtime/config and event/HUD peer scopes are omitted.
const inDomain=n=>n.endsWith('.class') && (
 /^com\/lunarclient\/apollo\/(api|async|client|command|module|option|player|recipients|roundtrip|stats|world)\//.test(n) ||
 /^com\/lunarclient\/apollo\/[^/]+\.class$/.test(n)
) && !/\/(v1|common|util|internal|relocate|mods|impl|config|configurable|event|evnt)\//.test(n) && !/^com\/lunarclient\/apollo\/(ApolloConfig|ApolloManager)\.class$/.test(n);
const original=bytes('lunar-original.jar');must(sha(original)==='6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441','Original jar differs');
const names=zipNames(original),scoped=names.filter(inDomain).sort();must(new Set(scoped).size===scoped.length,'Duplicate API names');
const mr=names.filter(n=>/^META-INF\/versions\/\d+\//.test(n)&&inDomain(n.replace(/^META-INF\/versions\/\d+\//,'')));must(!mr.length,'Multi-release API entries require explicit choice');
const byOwner=new Map();for(const e of scoped){const o=owner(e);if(!byOwner.has(o))byOwner.set(o,[]);byOwner.get(o).push(e);}
const rows=[];for(const [o,closure] of byOwner){const prior=oldOwners.get(o),res=reservedOwners.has(o)||closure.some(e=>reservedEntries.has(e));rows.push({owner:o,closure:closure.sort(),closure_count:closure.length,reserved:res,accepted_or_reserved_classes:closure.filter(e=>reservedEntries.has(e)),prior_v8_v10_source_owner:prior??null,disposition:res?'EXCLUDED_V9_V10_ACCEPTED_OR_RESERVED':prior?'CARRY_PRIOR_OWNER_NO_RETRY':'NEW_UNRESERVED_OWNER_REQUIRES_SOURCE_AND_ORIGINAL_PREFLIGHT'});}
const novel=rows.filter(x=>x.disposition==='NEW_UNRESERVED_OWNER_REQUIRES_SOURCE_AND_ORIGINAL_PREFLIGHT');
for(const x of novel){const p=path.join(R,'decompiled/render-complete/raw',x.owner+'.java');x.raw_source_exists=fs.existsSync(p);if(x.raw_source_exists){const b=fs.readFileSync(p);x.raw_source_path=rel(p);x.raw_source_sha256=sha(b);x.raw_source_bytes=b.length;}else{x.raw_source_path=null;x.raw_source_sha256=null;}}
const result={schema:'apollo-api-extensions-v11-reservation-and-owner-gate-v1',started_utc:new Date().toISOString(),status:novel.length?'NEW_UNRESERVED_PUBLIC_API_OWNERS_FOUND':'NO_UNRESERVED_NEW_API_OWNER',baseline:{cycle_v8_entries:502,v9_current:v9.current,v10_current:v10Current,pending_v10_api_proposal:{classes:v10Proposal.entries.length,units:v10Proposal.complete_source_units}},current_reservation_entries:reservations.reserved_entries.length,current_reservation_owners:reservations.reserved_owners.length,conservative_reserved_entries:reservedEntries.size,conservative_reserved_owners:reservedOwners.size,domain_original_entries:scoped.length,domain_original_owners:rows.length,prior_owner_units:oldOwners.size,novel_owner_count:novel.length,novel_owners:novel,disposition_counts:rows.reduce((a,x)=>(a[x.disposition]=(a[x.disposition]??0)+1,a),{}),owner_rows:rows,proposed_api_additions_are_excluded:true,prohibited_peer_domains:['Apollo common','Apollo runtime/dispatch','protobuf and configurable generated internals','event payloads','HUD modules and editor','config persistence'],seal_checks:sealChecks,inputs:consumed,method:'Read sealed coordination/reservation/admission and prior API/common seals; parse immutable original ZIP central-directory names only; compare whole owner closures against accepted/reserved identities. No class metadata parser, target/compiler/oracle/adapter invocation, source substitution, target execution or peer-tree scan.',target_compilers:0,strict_verifier_invocations:0,adaptations:0,emitted_classes:0,accepted_classes:0};
fs.mkdirSync(path.join(O,'evidence'),{recursive:true});fs.writeFileSync(path.join(O,'evidence/reservation-owner-gate.json'),JSON.stringify(result,null,2)+'\n',{flag:'wx'});
console.log(JSON.stringify({status:result.status,v9:v9.current,v10:v10Current,v10_api_proposal:9,domain_owners:rows.length,domain_entries:scoped.length,novel_owner_count:novel.length,novel_owners:novel.map(x=>({owner:x.owner,closure:x.closure,source_exists:x.raw_source_exists})),target_compilers:0},null,2));
