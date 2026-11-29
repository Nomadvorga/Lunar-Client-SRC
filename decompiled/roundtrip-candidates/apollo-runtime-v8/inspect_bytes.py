"""Inspection-only independent framing projection; never emits class bytes."""
import hashlib, json, struct
from audit import SCOPE, save, sha, now
from workflow import safe_read, binarysha, relative, ENTRY

def projection(data):
    p = 0
    def take(n):
        nonlocal p
        if n < 0 or p+n > len(data):
            raise ValueError('truncated class')
        b = data[p:p+n]
        p += n
        return b
    def u2():
        return int.from_bytes(take(2), 'big')
    def u4():
        return int.from_bytes(take(4), 'big')
    assert take(4) == b'\xca\xfe\xba\xbe'
    take(4)
    count = u2()
    cp = {}
    i = 1
    while i < count:
        tag = take(1)[0]
        if tag == 1:
            cp[i] = take(u2())
        elif tag in [5,6]:
            take(8)
            i += 1
        else:
            size = {3:4,4:4,7:2,8:2,9:4,10:4,11:4,12:4,15:3,16:2,17:4,18:4,19:2,20:2}.get(tag)
            if size is None:
                raise ValueError('unknown constant')
            take(size)
        i += 1
    cp_end = p
    patches = []
    tables = []
    methods = []
    def attrs(owner):
        nonlocal p
        removed = 0
        for _ in range(u2()):
            name = cp[u2()].decode('ascii')
            length_at = p
            length = u4()
            start = p
            if name == 'Code':
                max_stack, max_locals = u2(), u2()
                code = take(u4())
                exceptions = take(u2()*8)
                methods.append({'method':owner,'maxStack':max_stack,'maxLocals':max_locals,
                                'instructionsSha256':binarysha(code),
                                'exceptionTableSha256':binarysha(exceptions)})
                nested_removed = attrs(owner+'/Code')
                patches.append((length_at,length_at+4,struct.pack('>I',length-nested_removed)))
                removed += nested_removed
            elif name == 'StackMapTable' and owner.endswith('/Code'):
                payload = take(length)
                patches.append((length_at,p,b'\x00\x00\x00\x00'))
                tables.append({'owner':owner,'bytes':length,'sha256':binarysha(payload)})
                removed += length
            else:
                take(length)
            if p != start+length:
                raise ValueError('attribute endpoint mismatch')
        return removed
    take(6)
    take(u2()*2)
    for kind in ['field','method']:
        for _ in range(u2()):
            access = u2()
            name, descriptor = cp[u2()], cp[u2()]
            attrs(kind+':'+name.decode('utf-8')+descriptor.decode('utf-8'))
    attrs('class')
    if p != len(data):
        raise ValueError('class endpoint mismatch')
    masked = bytearray()
    cursor = 0
    for begin,end,replacement in sorted(patches):
        if begin < cursor:
            raise ValueError('overlapping projection patches')
        masked.extend(data[cursor:begin])
        masked.extend(replacement)
        cursor = end
    masked.extend(data[cursor:])
    return {'sha256':binarysha(data),'constantPoolPrefixSha256':binarysha(data[:cp_end]),
            'nonStackMapProjectionSha256':binarysha(masked),'methods':methods,'tables':tables}

if __name__ == '__main__':
    rawpath = SCOPE/'evidence/trials/hypothesis-1/emitted-classes.zip'
    finalpath = SCOPE/'evidence/adapted/whole-stage-output.zip'
    raw, final = safe_read(rawpath), safe_read(finalpath)
    assert set(raw) == set(final) == {ENTRY}
    a,b = projection(raw[ENTRY]),projection(final[ENTRY])
    assert a['constantPoolPrefixSha256'] == b['constantPoolPrefixSha256']
    assert a['nonStackMapProjectionSha256'] == b['nonStackMapProjectionSha256']
    assert a['methods'] == b['methods']
    # Negative inspection controls use transient byte arrays only, never class outputs.
    badmagic = bytearray(raw[ENTRY]); badmagic[0] ^= 1
    controls = []
    for label, data in [('truncated-class',raw[ENTRY][:-1]),('bad-magic',bytes(badmagic))]:
        try:
            projection(data)
        except (ValueError, AssertionError):
            controls.append({'control':label,'rejected':True})
        else:
            raise RuntimeError('negative inspection control accepted')
    save(SCOPE/'evidence/independent-candidate-preservation.json', {
        'observedAtUtc':now(),'helper':relative(__file__),'helperSha256':sha(__file__),
        'inspectionOnly':True,'targetClassLoading':False,'classBytesWritten':False,
        'rawArchive':{'path':relative(rawpath),'sha256':sha(rawpath)},
        'finalArchive':{'path':relative(finalpath),'sha256':sha(finalpath)},
        'raw':a,'final':b,'constantPoolBytesUnchanged':True,
        'instructionsMaximaExceptionTablesUnchanged':True,
        'allNonStackMapBytesUnchanged':True,'controls':controls})
    print(json.dumps({'preserved':True,'entry':ENTRY,'controls':controls}))
