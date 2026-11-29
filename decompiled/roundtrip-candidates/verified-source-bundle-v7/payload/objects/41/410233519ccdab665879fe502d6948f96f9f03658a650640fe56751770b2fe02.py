"""New metadata-only addendum: registered ordinary arguments and carry closures.

Does not refresh the successful freeze/audit or execute any historical helper.
All writes are new owned files; original seals and the main frozen payload stay
unchanged. Source bytes are deduplicated against the main payload and addendum.
"""
import collections
import gzip
import json
import pathlib
import sys
import zipfile
import bundle as b

def main():
    b.need(not (b.OWN/'binding-completion.json').exists(),'BINDINGS_ALREADY_COMPLETED')
    b.check_protected()
    plan=b.read_owned('selection.json')
    original_hashes=b.read_owned('original-class-hashes.json')['entries']
    protected={f['path']:f['sha256'] for f in b.read_owned('protected-before.json')['files']}
    reg=b.Registry()
    inventories=[]
    for name,h in [('apollo-api-v5','2d304bebcd43f10a251609836f6d59a529f559327c246efcef61f0d770ee0940'),
                   ('apollo-options-v5','e2da5b1bf56a782b26111dbc6057bb58bbef73f71f1dc5e8a201a18cc579a5f8')]:
        inv=b.PREFIX+name+'/inventory.json'
        inventories.append(reg.inventory(inv,h))
    # The original/oracle and every already consumed proof are rechecked before
    # addendum processing. New sealed inputs are captured before copying/reading.
    for p,h in protected.items():
        reg.add(p,h)
    before=sorted(reg.files.values(),key=lambda f:f['path'])
    before_record={'schema':'verified-source-bundle-v6-addendum-before','files':before}
    if (b.OWN/'supplemental-protected-before.json').exists():
        b.need(b.read_owned('supplemental-protected-before.json')==before_record,'ADDENDUM_BEFORE_CAPTURE_DRIFT')
    else:
        b.write('supplemental-protected-before.json',before_record)
    baseline=b.read_owned_payload_json(plan,b.ADI+'baseline-ledger-carry.json')
    adapted=b.read_owned_payload_json(plan,b.ADI+'adapted-class-index.json')
    byhash={f['sha256']:dict(f,payload_path=b.SELF+'payload/'+f['destination']) for f in plan['files']}
    main_hashes=set(byhash)
    add=[]
    aliases=[]
    external=[]
    for inv in inventories:
        for row in inv.get('files',inv.get('artifacts',[])):
            p=b.norm(row['path']);h=row['sha256'];q=b.ROOT/p
            if q.suffix.lower() in ('.class','.zip','.jar','.exe','.dll'):
                external.append(reg.files[p]);continue
            aliases.append({'path':p,'sha256':h})
            if h in byhash:
                continue
            raw=reg.add(p,h)
            b.need(not raw.startswith((b'\xca\xfe\xba\xbe',b'PK\x03\x04',b'MZ')),'ADDENDUM_DISGUISED_BINARY',p)
            role='source' if p.endswith('.java') and '/sources/' in p else 'saved-proof'
            dest=('sources/' if role=='source' else 'evidence/')+h+'/'+q.name
            info={'sha256':h,'input_path':p,'destination':dest,'payload_path':b.SELF+'payload-addendum/'+dest,
                  'bytes':len(raw),'role':role}
            if role=='source':
                info['declared_owners']=b.java_owners(raw)
            byhash[h]=info;add.append(info)
    # Resolve every class to its actual saved strict endpoint and original owner.
    bindings=[]
    for c in plan['classes']:
        e=c['entry'];kind=c['provenance_kind']
        if kind.startswith('frozen-v5-'):
            report=reg.json(c['verificationReport']['path'],c['verificationReport']['sha256'])
            rr=next(r for r in report['results'] if r['entry']==e)
            candidate_sha=c['verifiedClass']['sha256']
            compiler=c['compileEvidence']
            chain=c['transforms']
        elif kind=='authentic-coordinator':
            rr=c['strict_result'];candidate_sha=rr['recompiled_sha256'];compiler=c['coordinator_report'];chain=[]
        elif kind=='manual-ordinary-command':
            rr=c['strict_result'];candidate_sha=rr['recompiled_sha256'];compiler={'command':c['manual_scope']['command'],'result':c['manual_scope']['result'],'compiler':c['manual_scope']['compiler']};chain=[]
        else:
            sc=next(s for s in adapted['scopes'] if s['id']==c['endpoint']['scope'])
            stage=next(s for s in sc['stages'] if s['name']==c['endpoint']['stage'])
            rr=next(r for r in stage['selected_results'] if r['entry']==e)
            candidate_sha=c['endpoint']['candidate_sha256'];compiler=sc['compilation']
            chain={'scope':sc['id'],'carry':sc['carry'],'stages':sc['stages']}
        b.need(rr['status']=='MATCH' and rr['original_sha256']==original_hashes[e]
               and rr['recompiled_sha256']==candidate_sha,'CLASS_ENDPOINT_BINDING',e)
        source_hash=c['source']['sha256']
        b.need(source_hash in byhash and byhash[source_hash]['role']=='source','UNDURABLE_SELECTED_SOURCE',e)
        bindings.append({'entry':e,'pipeline':c['pipeline'],'provenance_kind':kind,
            'original_archive_sha256':b.CORE[b.JAR],'original_class_sha256':original_hashes[e],
            'original_binary_owner':e[:-6],'source':c['source'],'payload_source':byhash[source_hash]['payload_path'],
            'candidate_sha256':candidate_sha,'authentic_compiler_evidence':compiler,'strict_result':rr,
            'full_transformation_record':chain,'new_class_measurement':False})
    # Authentic carry records expose manual command/result forms rather than a
    # pretend coordinator schema. Preserve complete archive inventories and exits.
    carry_scopes=[];carry_witnesses=collections.defaultdict(list)
    for sc in baseline['scopes']:
        co=sc['compilation'];res=reg.json(co['result']['path'],co['result']['sha256'])
        v=res
        for part in co['exit_pointer'].strip('/').split('/'):
            v=v[int(part)] if isinstance(v,list) else v[part]
        b.need(v==co['exit_code']==sc['compilation_exit'],'CARRY_EXIT_BINDING',sc['id'])
        raw=co['emitted_inventory'];actual=b.archive_classes(reg,raw['archive'])
        b.need({e:c['sha256'] for e,c in actual.items()}=={r['entry']:r['sha256'] for r in raw['classes']},'CARRY_FULL_EMISSION',sc['id'])
        strict=reg.json(sc['report']['path'],sc['report']['sha256'])
        for so in sc['source_owners']:
            h=so['source']['sha256'];owner=so['declared_owner']
            expected={e for e in original_hashes if e==owner+'.class' or e.startswith(owner+'$')}
            emitted={e for e in actual if e==owner+'.class' or e.startswith(owner+'$')}
            rs=[r for r in strict['results'] if r['entry']==owner+'.class' or r['entry'].startswith(owner+'$')]
            carry_witnesses[h].append({'scope':sc['id'],'compilation':co,'saved_compilation_exit':v,
                'source_owner':so,'full_scope_selected_matches':sc['selected_scope_matches'],
                'source_owned_emitted':sorted(emitted),'expected_original_siblings':sorted(expected),
                'source_owned_results':rs,'complete_source_proof':v==0 and bool(expected) and expected==emitted=={r['entry'] for r in rs} and all(r['status']=='MATCH' for r in rs)})
        carry_scopes.append({'scope':sc['id'],'authentic_compilation':co,'full_emitted_classes':actual,
                            'full_selected_results':strict['results'],'source_owners':sc['source_owners'],
                            'full_scope_selected_matches':sc['selected_scope_matches']})
    units=b.read_owned('source-unit-closures.json')['units']
    for u in units:
        u['additional_authentic_carry_witnesses']=carry_witnesses[u['source_sha256']]
        u['complete_source_proof']=u['complete_source_proof'] or any(w['complete_source_proof'] for w in u['additional_authentic_carry_witnesses'])
    # Exact ordinary registered compiler argument snapshots must be available.
    arguments=[]
    for name in ('apollo-api-v5','apollo-options-v5'):
        p=b.PREFIX+name+'/evidence/trials/registered/compiler.args'
        raw=reg.add(p)
        h=b.sha(raw)
        b.need(h in byhash,'MISSING_DURABLE_REGISTERED_ARGUMENTS')
        arguments.append({'batch':name,'path':p,'sha256':h,'payload_path':byhash[h]['payload_path'],
                          'bytes':len(raw),'historical_command_not_executed':True})
    # Compare every lossless full-report representation with selected result rows.
    losses=b.read_owned_payload_json(plan,b.ADI+'report-bindings.json')
    full_checks=[]
    for st in losses['stages']:
        sj=reg.json(st['selected_report']['path'],st['selected_report']['sha256'])
        for rep in st['representations']:
            loc=rep['representation'];raw=reg.add(loc['path'],loc['sha256'])
            if loc.get('member'):
                with zipfile.ZipFile(b.ROOT/loc['path']) as z:
                    raw=z.read(loc['member'])
            elif loc.get('gzip') or (loc['path'].endswith('.gz') and raw.startswith(b'\x1f\x8b')):
                raw=gzip.decompress(raw)
            b.need(b.sha(raw)==rep['exact_uncompressed_sha256'],'LOSSLESS_REPORT_BYTES',loc['path'])
            full=b.loads(raw)
            b.need(full['results']==sj['results'],'FULL_SELECTED_RESULT_LOSS',st['scope'])
            full_checks.append({'scope':st['scope'],'stage':st['stage'],'representation':loc,'every_selected_result_equal':True})
    # Inventory all actual preserved direct strict reports, including failures.
    strict_reports=[];failure_rows=[]
    for f in byhash.values():
        suffix=pathlib.PurePosixPath(f['payload_path']).suffix.lower()
        if suffix not in ('.json','.gz'):
            continue
        if f['sha256'] in main_hashes:
            raw=(b.ROOT/f['payload_path']).read_bytes()
        else:
            raw=(b.ROOT/f['input_path']).read_bytes()
        try:
            j=b.loads(gzip.decompress(raw) if suffix=='.gz' else raw)
        except (ValueError,OSError,UnicodeDecodeError):
            continue
        if not isinstance(j,dict) or j.get('policy')!='resolved-class-structure-v1' or not isinstance(j.get('results'),list):
            continue
        if not all(isinstance(r,dict) and 'status' in r and 'entry' in r for r in j['results']):
            continue
        strict_reports.append({'payload_path':f['payload_path'],'sha256':f['sha256'],'selected':len(j['results']),
                               'statuses':dict(collections.Counter(r['status'] for r in j['results']))})
        for rr in j['results']:
            if rr['status']!='MATCH':
                failure_rows.append({'payload_path':f['payload_path'],'report_sha256':f['sha256'],'result':rr})
    # All reads belong to one of the two before captures; no silent new inputs.
    b.need({f['path']:f['sha256'] for f in before}=={p:f['sha256'] for p,f in reg.files.items()},'ADDENDUM_LATE_UNPROTECTED_INPUT')
    reg.after()
    for f in add:
        raw=(b.ROOT/f['input_path']).read_bytes()
        b.need(b.sha(raw)==f['sha256'],'ADDENDUM_SOURCE_DRIFT')
        q=b.ROOT/f['payload_path'];q.parent.mkdir(parents=True,exist_ok=True)
        with q.open('xb') as out:
            out.write(raw)
    b.write('payload-addendum/inventory.json',{'schema':'verified-source-bundle-v6-addendum-inventory',
        'files':[{'path':f['payload_path'],'sha256':f['sha256'],'bytes':f['bytes'],'role':f['role']} for f in add],
        'excludes':[b.SELF+'payload-addendum/inventory.json']})
    b.write('payload-addendum-map.json',{'schema':'verified-source-bundle-v6-addendum-map','files':add,'all_aliases':aliases,'new_external_archive_refs':external})
    b.write('class-proof-bindings.json',{'schema':'verified-source-bundle-v6-complete-class-bindings','classes':bindings,'new_MATCH_counts':0})
    b.write('authentic-carry-scopes.json',{'schema':'verified-source-bundle-v6-authentic-carry-scopes','scopes':carry_scopes,'coordinator_reports_fabricated':False})
    b.write('complete-source-unit-closures.json',{'schema':'verified-source-bundle-v6-complete-source-closures',
        'selected_source_byte_versions':len(units),'lexical_source_units':len({tuple(u['declared_owners']) for u in units}),
        'complete_source_byte_versions':sum(u['complete_source_proof'] for u in units),'units':units})
    b.write('all-preserved-failures.json',{'schema':'verified-source-bundle-v6-all-preserved-direct-strict-failures',
        'report_count':len(strict_reports),'reports':strict_reports,'failure_observation_count':len(failure_rows),'failure_observations':failure_rows,
        'duplicates_note':'Distinct payload representations may preserve the same historical observation; these are never counts of distinct failed classes.'})
    b.write('registered-arguments.json',{'schema':'verified-source-bundle-v6-registered-arguments','arguments':arguments})
    b.write('full-report-binding-checks.json',{'schema':'verified-source-bundle-v6-lossless-full-report-checks','checks':full_checks})
    old_inv=b.read_owned('payload/inventory.json')['files']
    new_sources=[f for f in add if f['role']=='source']
    b.write('binding-completion.json',{'schema':'verified-source-bundle-v6-binding-completion','status':'PASS',
        'main_frozen_payload_unchanged':True,'main_data_files':len(old_inv),'addendum_data_files':len(add),
        'total_data_files':len(old_inv)+len(add),'total_payload_files_including_two_inventories':len(old_inv)+len(add)+2,
        'total_data_bytes':sum(f['bytes'] for f in old_inv)+sum(f['bytes'] for f in add),
        'selected_source_byte_versions':len(units),'selected_lexical_source_units':len({tuple(u['declared_owners']) for u in units}),
        'all_source_snapshots':len(plan['sources'])+len(new_sources),'new_supplementary_source_snapshots':len(new_sources),
        'complete_selected_source_byte_versions':sum(u['complete_source_proof'] for u in units),
        'class_proof_bindings':len(bindings),'authentic_carried_full_scopes':len(carry_scopes),
        'full_report_comparisons':len(full_checks),'distinct_preserved_strict_report_representations':len(strict_reports),
        'preserved_nonmatch_observations':len(failure_rows),'ordinary_argument_snapshots':len(arguments),
        'protected_files':len(before),'new_MATCH_counts':0,'compiler_or_transform_or_oracle_invocations':0})
    print(json.dumps(b.read_owned('binding-completion.json')))

if __name__=='__main__':
    try:
        main()
    except Exception as exc:
        if not (b.OWN/'inventory.json').exists():
            import traceback
            n=len(list((b.OWN/'evidence').glob('operation-*.json')))+1
            b.write('evidence/operation-binding-completion-failure-'+str(n).zfill(3)+'.json',
                    {'exit':1,'diagnostic':str(exc),'traceback':traceback.format_exc(),'compiler_or_oracle_invocations':0})
        raise
