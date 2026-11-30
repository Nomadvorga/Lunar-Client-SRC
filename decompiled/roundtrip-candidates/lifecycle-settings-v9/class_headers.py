"""Inert class header dependency reader; not an equivalence oracle or writer."""
import re
import struct

class Reader:
    def __init__(self, data):
        self.data = data
        self.pos = 0
    def u1(self):
        value = self.data[self.pos]
        self.pos += 1
        return value
    def u2(self):
        value = struct.unpack_from(">H", self.data, self.pos)[0]
        self.pos += 2
        return value
    def u4(self):
        value = struct.unpack_from(">I", self.data, self.pos)[0]
        self.pos += 4
        return value
    def take(self, count):
        out = self.data[self.pos:self.pos + count]
        if len(out) != count:
            raise ValueError("truncated class")
        self.pos += count
        return out

def header(data):
    r = Reader(data)
    if r.u4() != 0xCAFEBABE:
        raise ValueError("bad class magic")
    minor, major = r.u2(), r.u2()
    cp = [None] * r.u2()
    idx = 1
    while idx < len(cp):
        tag = r.u1()
        if tag == 1:
            cp[idx] = (tag, r.take(r.u2()).decode("utf-8", "replace"))
        elif tag in (3, 4):
            cp[idx] = (tag, r.take(4))
        elif tag in (5, 6):
            cp[idx] = (tag, r.take(8))
            idx += 1
        elif tag in (7, 8, 16, 19, 20):
            cp[idx] = (tag, r.u2())
        elif tag in (9, 10, 11, 12, 17, 18):
            cp[idx] = (tag, r.u2(), r.u2())
        elif tag == 15:
            cp[idx] = (tag, r.u1(), r.u2())
        else:
            raise ValueError("unknown constant tag " + str(tag))
        idx += 1
    def utf(i):
        if cp[i][0] != 1:
            raise ValueError("expected UTF8")
        return cp[i][1]
    def cls(i):
        return utf(cp[i][1]) if i else None
    def types(s):
        return {x for x in re.findall(r"L([^;<:]+)", s) if "/" in x}
    access, own, parent = r.u2(), cls(r.u2()), cls(r.u2())
    refs = set([parent]) if parent else set()
    interfaces = [cls(r.u2()) for _ in range(r.u2())]
    refs.update(interfaces)
    all_attrs = []
    nesting = []
    def annotation(q):
        refs.update(types(utf(q.u2())))
        for _ in range(q.u2()):
            q.u2()
            element(q)
    def element(q):
        tag = chr(q.u1())
        if tag in "BCDFIJSZs":
            q.u2()
        elif tag == "e":
            refs.update(types(utf(q.u2())))
            q.u2()
        elif tag == "c":
            refs.update(types(utf(q.u2())))
        elif tag == "@":
            annotation(q)
        elif tag == "[":
            for _ in range(q.u2()):
                element(q)
        else:
            raise ValueError("annotation tag " + tag)
    def attrs(reader):
        result = []
        for _ in range(reader.u2()):
            name = utf(reader.u2())
            payload = reader.take(reader.u4())
            result.append(name)
            all_attrs.append(name)
            q = Reader(payload)
            if name == "Signature":
                refs.update(types(utf(q.u2())))
            elif name == "Exceptions":
                refs.update(cls(q.u2()) for _ in range(q.u2()))
            elif name in ("RuntimeVisibleAnnotations", "RuntimeInvisibleAnnotations"):
                for _ in range(q.u2()):
                    annotation(q)
            elif name in ("RuntimeVisibleParameterAnnotations", "RuntimeInvisibleParameterAnnotations"):
                for _ in range(q.u1()):
                    for _ in range(q.u2()):
                        annotation(q)
            elif name == "AnnotationDefault":
                element(q)
            elif name == "InnerClasses":
                for _ in range(q.u2()):
                    inner, outer, inner_name, flags = q.u2(), q.u2(), q.u2(), q.u2()
                    nesting.append(dict(inner=cls(inner) if inner else None, outer=cls(outer) if outer else None))
                    if inner:
                        refs.add(cls(inner))
                    if outer:
                        refs.add(cls(outer))
            elif name == "EnclosingMethod":
                refs.add(cls(q.u2()))
            elif name == "NestHost":
                refs.add(cls(q.u2()))
            elif name in ("NestMembers", "PermittedSubclasses"):
                refs.update(cls(q.u2()) for _ in range(q.u2()))
        return result
    members = []
    for kind in ("field", "method"):
        for _ in range(r.u2()):
            flags, name, desc = r.u2(), utf(r.u2()), utf(r.u2())
            refs.update(types(desc))
            member_attrs = attrs(r)
            members.append(dict(kind=kind, access=flags, name=name, descriptor=desc, attributes=member_attrs))
    attrs(r)
    if r.pos != len(data):
        raise ValueError("trailing class bytes")
    direct = set()
    for item in cp:
        if item and item[0] == 7:
            value = utf(item[1])
            direct.update(types(value) if value.startswith("[") else [value])
        elif item and item[0] in (12, 16):
            direct.update(types(utf(item[2] if item[0] == 12 else item[1])))
    refs.discard(own)
    direct.discard(own)
    return dict(owner=own, major=major, minor=minor, access=access, parent=parent,
                interfaces=interfaces, abi_refs=sorted(refs), direct_refs=sorted(direct),
                attributes=all_attrs, members=members, nesting=nesting)
