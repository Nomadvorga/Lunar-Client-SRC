const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const root = path.resolve(__dirname, '../../..');
const own = __dirname;
const sha = b => crypto.createHash('sha256').update(b).digest('hex');
const pinsFile = path.join(own, 'input-pins.jsonl');
const abs = p => path.resolve(root, p);
function pin(p, role = 'input', timing = 'before-first-substantive-read') {
  const f = abs(p), t = new Date().toISOString();
  if (!fs.existsSync(f)) {
    const x = {path:p,resolved:f,role,timing:'unavailable',observed_at:t};
    fs.appendFileSync(pinsFile, JSON.stringify(x)+'\n'); return x;
  }
  const b = fs.readFileSync(f);
  const x = {path:p,resolved:fs.realpathSync.native(f),role,timing,observed_at:t,bytes:b.length,sha256:sha(b)};
  fs.appendFileSync(pinsFile, JSON.stringify(x)+'\n'); return x;
}
function read(p, role) { pin(p,role); return fs.readFileSync(abs(p)); }
function json(p,role) { return JSON.parse(read(p,role)); }
function write(p,b) { const f=abs(p); if (!f.startsWith(own+path.sep) && f!==path.join(root,'fabric-mod/docs/deobfuscation/roundtrip/EVENTS-ORDER-V9.md') && !f.startsWith(path.join(root,'fabric-mod/build/deobfuscation/events-order-v9-') )) throw Error('Outside owned write scope: '+f); fs.mkdirSync(path.dirname(f),{recursive:true});fs.writeFileSync(f,b); }
function save(p,o){write(p,JSON.stringify(o,null,2)+'\n');}
module.exports={fs,path,root,own,sha,abs,pin,read,json,write,save};
