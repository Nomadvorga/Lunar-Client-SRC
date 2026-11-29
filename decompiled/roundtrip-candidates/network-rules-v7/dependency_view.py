"""Exact unmodified Predicate entry only. Reject duplicate, MR and owner ambiguity."""
from work import *

DONOR=ROOT/'decompiled/roundtrip-candidates/hud-editor-v3/dependencies/guava-33.3.1-jre.jar'
ENTRY='com/google/common/base/Predicate.class'
DEST=HERE/'dependencies/predicate-exact.zip'

def require(ok,message):
    if not ok:raise ValueError(message)
def guard(names,selected):
    require(len(names)==len(set(names)),'duplicate archive entry')
    require(len(selected)==len(set(selected)),'duplicate selected owner')
    for entry in selected:
        require(names.count(entry)==1,'missing exact root entry')
        require(not any(n.startswith('META-INF/versions/') and n.endswith('/'+entry) for n in names),'ambiguous multi-release owner')
        require(entry==ENTRY,'unexpected selected owner')
def main():
    assert not DEST.exists();pin([DONOR])
    m=parser()
    with zipfile.ZipFile(DONOR) as z:
        names=z.namelist();guard(names,[ENTRY]);b=z.read(ENTRY)
        cf=m.ClassFile(b);require(cf.owner+'.class'==ENTRY,'class path/internal-owner mismatch')
        originals={n for n in zipfile.ZipFile(ORIGINAL).namelist() if n.endswith('.class')};require(ENTRY not in originals,'cross-classpath owner collision')
    controls=[]
    for label,ns,selection in [('duplicate-entry',names+[ENTRY],[ENTRY]),('duplicate-selection',names,[ENTRY,ENTRY]),('missing-root',[n for n in names if n!=ENTRY],[ENTRY]),('ambiguous-MR',names+['META-INF/versions/17/'+ENTRY],[ENTRY]),('unexpected-owner',names,['com/google/common/base/Preconditions.class'])]:
        try:guard(ns,selection)
        except ValueError as exc:controls.append({'control':label,'rejected':True,'reason':str(exc)})
        else:raise AssertionError('guard failed '+label)
    DEST.parent.mkdir();
    with zipfile.ZipFile(DEST,'x',zipfile.ZIP_DEFLATED) as out:out.writestr(ENTRY,b)
    with zipfile.ZipFile(DEST) as check:assert check.namelist()==[ENTRY] and check.read(ENTRY)==b
    save(EV/'predicate-exact-view.json',{'donor':{'path':rel(DONOR),'sha256':sha(DONOR)},'view':{'path':rel(DEST),'sha256':sha(DEST)},'selected':[{'entry':ENTRY,'declared_owner':cf.owner,'sha256':digest(b),'retained_byte_identical':True,'major':cf.major,'interfaces':cf.interfaces,'methods':cf.methods,'class_attributes':[{'name':n,'sha256':digest(x)} for n,x in cf.attributes]}],'duplicates':0,'ambiguous_multi_release':0,'cross_archive_owner_collisions':0,'full_donor_on_classpath':False,'rejection_controls':controls,'reflection_or_target_execution':False})
    print(json.dumps({'view':rel(DEST),'sha256':sha(DEST),'guards':len(controls)}))

if __name__=='__main__':main()
