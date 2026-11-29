"""Transparent native receipt/stage locations, not invented measurement data."""
# (workstream, label, compiler receipt, result receipt or None, emitted ZIP,
#  exact ZIP class prefix, optional native source-input receipt)
COMPILES = [
 ('apollo-contracts-v6','experiment-1','evidence/trials/experiment-1/compiler.command.json',None,'evidence/trials/experiment-1/emitted-classes.zip','','evidence/trials/experiment-1/source-snapshots.json'),
 ('apollo-contracts-v6','experiment-2','evidence/trials/experiment-2/compiler.command.json',None,'evidence/trials/experiment-2/emitted-classes.zip','','evidence/trials/experiment-2/source-snapshots.json'),
 ('apollo-common-v6','raw-configurate','evidence/trials/raw-configurate/report.json',None,'evidence/trials/raw-configurate/all-emitted-classes.zip','','evidence/trials/raw-configurate/source-inputs.json'),
 ('apollo-protobuf-v6','raw-enums','evidence/trials/raw-enums/report.json',None,'evidence/trials/raw-enums/emitted-classes.zip','','evidence/trials/raw-enums/source-inputs.json'),
 ('apollo-protobuf-v6','field-initializers','evidence/trials/field-initializers/report.json',None,'evidence/trials/field-initializers/emitted-classes.zip','','evidence/trials/field-initializers/source-inputs.json'),
 ('apollo-protobuf-v6','raw-messages','evidence/trials/raw-messages/report.json',None,None,None,'evidence/trials/raw-messages/source-inputs.json'),
 *[('hud-editor-v6',f'trial-{n}','evidence/commands/trial-'+n+'-compile.command.json','evidence/commands/trial-'+n+'-compile.result.json','evidence/class-archives/trial-'+n+'-raw.zip','',None) for n in ('01','02','03','04-final')],
 *[('events-payload-v6',n,'evidence/'+n+'-compile-command.json','evidence/'+n+'-compile-result.json','evidence/'+n+'-classes.zip','','evidence/'+n+'-inputs.json') for n in ('01-raw-payloads','02-source-representation','03-new-scope')],
 ('lifecycle-settings-v6','trial-01','evidence/commands/trial-01-four-unit-compile.json',None,'class-and-full-report-proof.zip','trial-01/raw/',None),
 ('render-composite-v6','trial-01','evidence/trial-01-compile-command.json','evidence/trial-01-compile-result.json','evidence/all-new-build-and-used-tool-outputs.zip','fabric-mod/build/render-composite-v6-trial-01/classes/',None),
 *[('input-controls-v6','trial-'+n,'evidence/commands/trial-'+n+'-compile.json',None,'evidence/all-build-outputs.zip','trial-'+n+'-classes/',None) for n in ('01','02')],
 *[('fps-neighbors-v6','trial-'+n,'evidence/commands/'+cmd+'.command.json','evidence/commands/'+cmd+'.exit.json','evidence/complete-build-proof.zip',pre,None) for n,cmd,pre in [('01','04-target-compile-01','<empty>'),('02','06-target-compile-02','trial-02-raw/')]],
 ('fps-neighbors-v6','final-registered','evidence/final-registered-report.json',None,'evidence/complete-build-proof.zip','final-registered/classes/',None),
 *[('network-rules-v6','trial-'+n,'evidence/commands/trial-'+n+'-javac.json',None,'evidence/trial-'+n+'-raw-classes.zip','','evidence/trial-'+n+'-inputs.json') for n in ('01','02','03')],
 *[('resource-render-v6',n,'evidence/'+cmd+'-command.json','evidence/'+cmd+'-result.json','evidence/all-build-outputs.zip',pre,None) for n,cmd,pre in [('trial01','trial01-compile','trial01/classes/'),('trial02','trial02-compile','trial02/classes/'),('final-subset','final-subset-compile','final-ordinary-subset/classes/')]],
 *[('client-values-v6',n,'evidence/trials/'+n+'/compile.invocation.json',None,'evidence/trials/'+n+'/emitted-classes.zip','',None) for n in ('01-raw-jdk17','02-source-structure','03-final-complete')],
]

# Chain transitions are independently recomputed from exact archived byte maps.
# (scope, id, [(stage label, archive path relative to scope, member prefix)],
#  native evidence documents relative to scope)
CHAINS = [
 ('apollo-contracts-v6','module-and-thread',[
  ('selected-raw-two','evidence/adapted/raw-two-complete-closures.zip',''),
  ('pruned-two','evidence/adapted/whole-stage-output.zip',''),
  ('refined-thread-plus-unchanged-module','evidence/null-refinement-2/final-two-complete-closures.zip','')],
  ['evidence/adapted/stage-input-bindings.json','evidence/adapted/pruning.json','evidence/null-refinement-2/null-refinement.json','accepted-adapted-entries.json','evidence/tool-carry.json']),
 *[('hud-editor-v6','trial-'+n,[(stage,'evidence/class-archives/trial-'+n+'-'+stage+'.zip','') for stage in stages],
    ['namespace.json','namespace-02.json','evidence/accepted-new-identities.json','evidence/experiment-ledger.json'])
   for n,stages in [('01',['raw','inverse']),('03',['raw','inverse','named','pruned']),('04-final',['raw','inverse','named','pruned'])]],
 ('events-payload-v6','03-new-scope',[(stage,'evidence/'+name+'-classes.zip','') for stage,name in [('raw','03-new-scope'),('types','03-types'),('frames','03-frames')]],
  ['namespace-config.json','evidence/03-inverse-types/summary.json','evidence/03-frames-report.json','evidence/bytecode-justification.json']),
 ('lifecycle-settings-v6','trial-01',[(stage,'class-and-full-report-proof.zip',prefix) for stage,prefix in [('raw','trial-01/raw/'),('restored','trial-01/restoration/classes/'),('named','trial-01/named/'),('pruned','trial-01/pruned/')]],
  ['namespace.json','trial-01-synthetic-names.tsv','evidence/trial-01-synthetic-name-audit.json','evidence/trial-01-frame-pruning.json','evidence/source-unit-stage-bindings.json']),
 ('render-composite-v6','trial-01',[(stage,'evidence/all-new-build-and-used-tool-outputs.zip','fabric-mod/build/render-composite-v6-trial-01/'+prefix) for stage,prefix in [('raw','classes/'),('restored','restored/classes/'),('named','named-classes/')]],
  ['evidence/stage-chain.json','trial-01-synthetic-method-names.tsv','evidence/trial-01-method-restoration-audit.json']),
 ('input-controls-v6','trial-02',[(stage,'evidence/all-build-outputs.zip',prefix) for stage,prefix in [('raw','trial-02-classes/'),('pruned','trial-02-pruned-classes/')]],
  ['evidence/trial-02-frame-pruning.json','evidence/frame-preservation-proof.json']),
 *[('network-rules-v6','trial-'+n,[(stage,'evidence/trial-'+n+'-'+stage+'-classes.zip','') for stage in ['raw','named','fields','pruned']],
    ['evidence/trial-'+n+'-adapter-binding.json','evidence/trial-'+n+'-method-name-audit.json','evidence/trial-'+n+'-captured-field-audit.json','evidence/trial-'+n+'-prune-audit.json']) for n in ('02','03')],
 ('resource-render-v6','trial02',[(stage,'evidence/all-build-outputs.zip',prefix) for stage,prefix in [('raw','trial02/classes/'),('pruned','trial02/pruned-classes/')]],
  ['evidence/texture-prune-report.json','evidence/tool-runtime-bindings.json']),
 ('client-values-v6','03-final-complete',[(stage,'evidence/trials/03-final-complete/'+name+'-classes.zip','') for stage,name in [('raw','emitted'),('adapted','adapted')]],
  ['evidence/chain.json','evidence/trials/03-final-complete/pruner-report.json']),
]

FINAL_REPORTS = {
 'apollo-contracts-v6': (None,'evidence/null-refinement-2/strict-final.compact.json'),
 'hud-editor-v6': (None,None), # Each accepted row explicitly identifies its saved measurement.
 'events-payload-v6': (None,'evidence/03-frames-strict.json'),
 'lifecycle-settings-v6': (None,'evidence/trial-01-pruned-strict.json'),
 'input-controls-v6': (None,'evidence/trial-02-pruned-strict-selected.json'),
 'fps-neighbors-v6': ('evidence/final-registered-strict.json',None),
 'network-rules-v6': ('evidence/trial-03-raw-strict-selected.json','evidence/trial-03-pruned-strict-selected.json'),
 'resource-render-v6': ('evidence/final-subset-strict-full.json','evidence/texture-pruned-strict-full.json'),
 'client-values-v6': ('evidence/trials/03-final-complete/class-equivalence.json','evidence/trials/03-final-complete/adapted-equivalence.json'),
}
