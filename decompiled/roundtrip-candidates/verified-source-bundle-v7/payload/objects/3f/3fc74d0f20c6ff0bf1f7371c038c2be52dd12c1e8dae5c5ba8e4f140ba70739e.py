"""Deduplicate contributing source byte versions from saved closure metadata only."""
import collections
import json
import traceback

import scan

ROOT,OWN,PREFIX=scan.ROOT,scan.OWN,scan.PREFIX
need,loads,sha=scan.need,scan.loads,scan.sha

def main():
    need(not (OWN/'inventory.json').exists(),'TERMINAL_SEAL_ALREADY_PRESENT')
    need(not (OWN/'cumulative-source-version-index.json').exists(),'SOURCE_UNION_ALREADY_COMPLETE')
    bp=PREFIX+'verified-source-bundle-v6/complete-source-unit-closures.json'
    pins={p['path']:p for p in loads((OWN/'inputs-before.json').read_bytes())['files']}
    raw=(ROOT/bp).read_bytes();need(sha(raw)==pins[bp]['sha256'],'FROZEN_SOURCE_CLOSURE_DRIFT')
    base=loads(raw)
    np=PREFIX+'cycle-index-v6/selected-source-closure-audit.json';nr=(ROOT/np).read_bytes();new=loads(nr)
    original=loads((OWN/'original-class-index.json').read_bytes())['entries']
    index=loads((OWN/'class-index.json').read_bytes())['classes'];by={r['entry']:r for r in index}
    observations=[]
    for cycle,path,digest,units in [('fifth-cycle-frozen',bp,sha(raw),base['units']),('sixth-cycle-saved',np,sha(nr),new['units'])]:
        for i,u in enumerate(units):
            owners=sorted(u['declared_owners'] if cycle=='fifth-cycle-frozen' else [u['source_owner']])
            entries=sorted(u['selected_identities'] if cycle=='fifth-cycle-frozen' else u['selected_entries'])
            complete=u['complete_source_proof'] if cycle=='fifth-cycle-frozen' else u['complete_source_match']
            expected=sorted(e for e in original if any(e==o+'.class' or e.startswith(o+'$') for o in owners))
            if cycle=='fifth-cycle-frozen':need(expected==u['expected_original_owner_and_siblings'],'CARRIED_EXPECTED_SOURCE_CLOSURE_DRIFT',owners)
            need(entries and set(entries)<=set(expected),'SELECTED_SOURCE_IDENTITIES_OUTSIDE_ORIGINAL_CLOSURE',owners)
            for e in entries:need(e in by and by[e]['cycle']==cycle,'SOURCE_SELECTION_CLASS_OR_CYCLE_MISSING',e)
            observations.append({'cycle':cycle,'declared_owners':owners,'source_sha256':u['source_sha256'],
                                 'selected_identities':entries,'expected_original_owner_and_siblings':expected,
                                 'complete_source_proof':complete,
                                 'complete_ordinary_source_proof':u['complete_ordinary_source_match'] if cycle=='sixth-cycle-saved' else None,
                                 'closure_witness':{'path':path,'sha256':digest,'pointer':'/units/'+str(i)},
                                 'baseline_record_preserved_without_new_measurement':cycle=='fifth-cycle-frozen'})
    groups=collections.defaultdict(list)
    for o in observations:groups[(tuple(o['declared_owners']),o['source_sha256'])].append(o)
    units=[]
    for (owners,digest),obs in sorted(groups.items()):
        units.append({'declared_owners':list(owners),'source_sha256':digest,
                      'selected_identities':sorted({e for o in obs for e in o['selected_identities']}),
                      'expected_original_owner_and_siblings':obs[0]['expected_original_owner_and_siblings'],
                      'complete_source_proof':any(o['complete_source_proof'] for o in obs),
                      'observations':obs})
    selected={e for u in units for e in u['selected_identities']}
    need(selected==set(by),'CUMULATIVE_SOURCE_SELECTION_COVERAGE')
    summary={'selected_source_byte_versions':len(units),'lexical_source_units':len({tuple(u['declared_owners']) for u in units}),
             'complete_source_byte_versions':sum(u['complete_source_proof'] for u in units),
             'partial_source_byte_versions':sum(not u['complete_source_proof'] for u in units),
             'frozen_baseline_selected_source_versions':len(base['units']),
             'frozen_baseline_complete_source_versions':sum(u['complete_source_proof'] for u in base['units']),
             'new_selected_source_versions':len(new['units']),
             'new_complete_source_versions':sum(u['complete_source_match'] for u in new['units']),
             'cross_cycle_identical_version_overlaps':sum(len({o['cycle'] for o in obs})>1 for obs in groups.values()),
             'selected_class_identities_covered':len(selected),'new_source_compilations':0,'new_class_measurements':0}
    scan.write('cumulative-source-version-index.json',{'schema':'cycle-index-v6-cumulative-source-versions','summary':summary,'units':units,
               'deduplication_key':['sorted declared source owners','exact source SHA256'],
               'qualifications':['Class identities and complete source closures are separate counts.',
                                 'The two partial baseline source versions remain partial; the index does not repair them.',
                                 'Baseline full witnesses remain in the sealed baseline document at the exact recorded pointer; no historical source was compiled or reconstructed.']})
    print(json.dumps({'status':'PASS',**summary}))

if __name__=='__main__':
    try:main()
    except Exception as exc:
        if not (OWN/'inventory.json').exists():scan.write('source-union-failure-'+str(len(list(OWN.glob('source-union-failure-*.json')))+1).zfill(3)+'.json',{'status':'FAILED','error':str(exc),'traceback':traceback.format_exc(),'new_class_measurements':0})
        raise
