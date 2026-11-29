"""Correct only the rejected report destination; never replay target compilation."""
from work import *

def main():
    build=ROOT/'fabric-mod/build/network-rules-v7-trial-02'
    receipt=json.loads((EV/'commands/trial-02-prune.json').read_text())
    assert receipt['exit']==2 and 'destination must be below fabric-mod/build' in receipt['stderr']
    assert not (build/'pruned').exists() and not (EV/'trial-02-prune-audit.json').exists()
    spec=HERE/'specs/trial-02-prune-input.tsv';report=build/'prune-audit.json';out=build/'pruned'
    cmd=[JAVA,'-cp',';'.join(str(p) for p in DEPS),TOOLS/'PruneDeadFrameLocals.java','--input',build/'fields','--expect-input',spec,'--source',TOOLS/'PruneDeadFrameLocals.java','--encoding','compact','--output',out,'--report',report]
    row=run('trial-02-prune-corrected-report-path',cmd)
    if report.exists():(EV/'trial-02-prune-audit.json').write_bytes(report.read_bytes())
    if out.exists():archive(out,'trial-02-pruned')
    if row['exit']==0:compare('trial-02-pruned-strict',out)
    save(EV/'prune-wrapper-correction.json',{'rejected_receipt':rel(EV/'commands/trial-02-prune.json'),'corrected_receipt':rel(EV/'commands/trial-02-prune-corrected-report-path.json'),'changed_argument':'--report path moved to permitted unique build directory, copied back into owned evidence','original_rejection_retained':True,'no_target_compiler_rerun':True,'no_completed_transformation_replayed':True})

if __name__=='__main__':main()
