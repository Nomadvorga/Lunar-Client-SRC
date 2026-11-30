"""Static declaration parser; Code is opaque, target classes are never loaded."""
import re
import struct

def declarations(data):
    p=0
    def take(n):
        nonlocal p
        if n<0 or p+n>len(data): raise ValueError('truncated class')
        b=data[p:p+n];p+=n;return b
    def u1(): return take(1)[0]
    def u2(): return struct.unpack('>H',take(2))[0]
    def u4(): return struct.unpack('>I',take(4))[0]
    if take(4)!=b'\xca\xfe\xba\xbe':raise ValueError('bad magic')
    minor,major=u2(),u2()
    count=u2();pool=[None]*count;i=1
    while i<count:
        tag=u1()
        if tag==1:pool[i]=take(u2()).decode('utf-8')
        elif tag in (3,4):take(4)
        elif tag in (5,6):take(8);i+=1
        elif tag in (7,8,16,19,20):pool[i]=(tag,u2())
        elif tag in (9,10,11,12,17,18):take(4)
        elif tag==15:take(3)
        else:raise ValueError('unknown constant pool tag '+str(tag))
        i+=1
    def utf(i):
        if not 0<i<count or not isinstance(pool[i],str):raise ValueError('not UTF8')
        return pool[i]
    def clazz(i):
        if not 0<i<count or not isinstance(pool[i],tuple) or pool[i][0]!=7:raise ValueError('not class')
        return utf(pool[i][1])
    access=u2();owner=clazz(u2());superindex=u2();refs=set()
    if superindex:refs.add(clazz(superindex))
    interfaces=[clazz(u2()) for _ in range(u2())];refs.update(interfaces)
    def types(s):refs.update(re.findall(r'L([^;<:]+)',s))
    def attrs():
        names=[]
        for _ in range(u2()):
            name=utf(u2());size=u4();end=p+size
            names.append(name)
            if name=='Signature':types(utf(u2()))
            elif name=='Exceptions':
                for _ in range(u2()):refs.add(clazz(u2()))
            if p>end:raise ValueError('attribute overread')
            take(end-p)
        return names
    fields=[];methods=[]
    for dest in [fields,methods]:
        for _ in range(u2()):
            flags=u2();name=utf(u2());descriptor=utf(u2());types(descriptor)
            dest.append(dict(name=name,descriptor=descriptor,access=flags,attributes=attrs()))
    attributes=attrs()
    if p!=len(data):raise ValueError('trailing bytes')
    return dict(owner=owner,refs=sorted(refs),methods=methods,fields=fields,access=access,
        major=major,minor=minor,interfaces=interfaces,attributes=attributes)
