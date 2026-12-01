'use strict';
const t = require('./task07-lib.cjs');
const {fs,abs,own,write,evidence,read} = t;
const source = own + '/build/ordinary-jdk21-release8/com/lunarclient/apollo/cooldown/v1/ResetCooldownsMessageOrBuilder.class';
const target = own + '/build/control-tampered/com/lunarclient/apollo/cooldown/v1/ResetCooldownsMessageOrBuilder.class';
const b = Buffer.from(fs.readFileSync(abs(source)));
if (b.length < 16) throw Error('Unexpected class length');
b[b.length - 1] ^= 1;
write(target, b);
write(own + '/evidence/negative-control.json', {
  schema:'task07-negative-control-v1',
  source:evidence(source), tampered:evidence(target),
  mutation:'flip least significant bit of final classfile byte',
  expected:'unchanged verifier must reject the tampered class as MISMATCH',
  target_classes_loaded_or_executed:false
});
console.log(JSON.stringify({source:evidence(source),tampered:evidence(target)}));
