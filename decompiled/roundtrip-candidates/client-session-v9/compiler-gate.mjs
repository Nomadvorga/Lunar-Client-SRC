import fs from 'node:fs';
import path from 'node:path';
import {scope,evidence,save,label,digest,sha} from './workflow.mjs';
import {zipRead} from './classfiles.mjs';
const sourceZip='C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/lib/src.zip';
const jar=zipRead(sourceZip),entry='jdk.compiler/com/sun/tools/javac/comp/TypeEnter.java',b=jar.get(entry)();
const dest=path.join(evidence,'compiler-source',entry);fs.mkdirSync(path.dirname(dest),{recursive:true});fs.writeFileSync(dest,b);
save(path.join(evidence,'compiler-typeenter-source.json'),{utc:new Date().toISOString(),container:sourceZip,containerSha256:sha(sourceZip),entry,sha256:digest(b),bytes:b.length,copy:label(dest)});
const text=b.toString('utf8').split(/\r?\n/);const hits=text.flatMap((line,i)=>/recordType|Records|Record|cant.extend.record|Explicit.*Record/.test(line)?[{line:i+1,text:line,context:text.slice(Math.max(0,i-4),i+5)}]:[]);console.log(JSON.stringify(hits,null,2));
