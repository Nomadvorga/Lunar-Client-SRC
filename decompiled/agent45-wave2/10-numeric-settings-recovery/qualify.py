"""Read-only candidate preservation audit and exact singleton strict qualification."""
from run import *
import struct
from class_headers import header

def frame_skeleton(data):
    pos=0; spans=[]
    def take(n):
        nonlocal pos
        assert 0<=n<=len(data)-pos, 'truncated class'
        b=data[pos:pos+n]; pos+=n; return b
    def u2(): return int.from_bytes(take(2),'big')
    def u4(): return int.from_bytes(take(4),'big')
    assert u4()==0xcafebabe
    take(4); cp_count=u2(); cp={};i=1
    while i<cp_count:
        tag=take(1)[0]
        if tag==1: cp[i]=take(u2()).decode('utf8','replace')
        elif tag in [3,4,9,10,11,12,17,18]: take(4)
        elif tag in [5,6]: take(8);i+=1
        elif tag in [7,8,16,19,20]:take(2)
        elif tag==15:take(3)
        else:raise AssertionError('bad constant')
        i+=1
    cp_end=pos
    def attrs(code=False):
        count=u2(); output=[('count',count)]
        for _ in range(count):
            name_idx=u2(); size=u4(); start=pos; name=cp[name_idx]
            if code and name=='StackMapTable':
                spans.append((start,size)); take(size); value=('frame_payload_omitted',)
            elif not code and name=='Code':
                prefix=take(4); bytecode=take(u4()); exceptions=take(8*u2()); nested=attrs(True)
                value=(prefix,bytecode,exceptions,nested)
            else:value=take(size)
            assert pos==start+size,('attribute length',name)
            output.append((name_idx,name,value))
        return tuple(output)
    prefix=take(6); interfaces=take(2*u2()); members=[]
    for kind in range(2):
        count=u2(); group=[]
        for _ in range(count):group.append((take(6),attrs()))
        members.append((count,tuple(group)))
    tail=attrs();assert pos==len(data),'trailing bytes'
    return (data[:cp_end],prefix,interfaces,tuple(members),tail),spans

def qualify():
    report=load(OWN/'repaired03-frames-strict.json')
    assert report['selected']==2 and report['matched']==1 and report['unresolved']==1 and report['mismatched']==0
    numeric=next(r for r in report['results'] if r['entry']==OWNERS[0]+'.class'); assert numeric['status']=='MATCH'
    boolean=next(r for r in report['results'] if r['entry']==OWNERS[1]+'.class'); assert boolean['status']=='UNRESOLVED'
    framechecks=[];controls=[]
    for n in OWNERS:
        before=(BUILD/'repaired03-identity-restored'/(n+'.class')).read_bytes();after=(BUILD/'repaired03-frames'/(n+'.class')).read_bytes()
        b,spans=frame_skeleton(before);a,afterspans=frame_skeleton(after)
        assert b==a and len(spans)==len(afterspans)
        framechecks.append(dict(entry=n+'.class',input_sha256=sha(before),output_sha256=sha(after),
            frame_attributes=len(spans),constant_pool_byte_identical=b[0]==a[0],all_nonframe_bytes_equal=True))
        bad=bytearray(after);bad[7]^=1
        assert frame_skeleton(bytes(bad))[0]!=a
        controls.append(dict(entry=n+'.class',control='nonframe major-version byte mutation rejected',passed=True))
        try:frame_skeleton(after[:-1]);raise RuntimeError('truncation accepted')
        except AssertionError:controls.append(dict(entry=n+'.class',control='truncated input rejected',passed=True))
        if afterspans:
            off,size=afterspans[0]; assert size>0
            payload=bytearray(after);payload[off]^=1
            assert frame_skeleton(bytes(payload))[0]==a
            controls.append(dict(entry=n+'.class',control='in-memory frame-only payload mutation ignored by skeleton (not an equivalence check)',passed=True))
    save(OWN/'independent-frame-preservation.json',dict(policy='exact raw constant pool and all bytes except StackMapTable payloads plus derived enclosing Code/attribute lengths',
        original_input_consulted=False,class_output_emitted=False,classes=framechecks,controls=controls))
    folder=BUILD/'numeric-qualified'; folder.mkdir(exist_ok=False)
    entry=OWNERS[0]+'.class';src=BUILD/'repaired03-frames'/entry;dst=folder/entry;dst.parent.mkdir(parents=True);dst.write_bytes(src.read_bytes())
    assert sha(dst.read_bytes())==numeric['recompiled_sha256']
    save(OWN/'numeric-subset-preregistration.json',dict(at=now(),reason='One complete original numeric owner closure has MATCH in retained full 2-class mixed report; independently verify exact same bytes as singleton. Boolean unresolved result stays explicit and ineligible.',
        compiler_replayed=False,source_changes=False,byte_transform=False,selected=[entry],input_sha256=sha(dst.read_bytes())))
    p=OWN/'numeric-qualified-strict.json'
    code=native('numeric-qualified-strict',[JDK/'bin/java.exe','-Xmx768m','-cp',BUILD/'tools','RecoveredClassVerifier','--original',ROOT/'lunar-original.jar','--recompiled',folder,'--output',p])
    d=json.loads(p.read_text()); assert code==0 and d['selected_scope_matches'] and d['selected']==d['matched']==1
    assert not d['mismatched'] and not d['unresolved'] and not d['original_missing'] and not d['errors']
    folder_archive('numeric-qualified',folder)
    print('Numeric singleton strict PASS; Boolean remains UNRESOLVED; independent frame preservation PASS',flush=True)

if __name__=='__main__':qualify()
