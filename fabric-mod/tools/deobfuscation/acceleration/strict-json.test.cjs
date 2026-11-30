'use strict';
const test=require('node:test');
const assert=require('node:assert/strict');
const fs=require('node:fs');
const path=require('node:path');
const {TextDecoder}=require('node:util');
const {parse,DEFAULTS}=require('./strict-json.cjs');
const b=value=>Buffer.from(value);
test('retains native JSON values, escaped keys and one historical UTF-8 BOM',()=>{
  const input='{"a":[true,false,null,-1.25e+2],"\\u0062":"\\u0000","__proto__":{"safe":1}}';
  const result=parse(b('\ufeff'+input));
  assert.deepEqual(result,JSON.parse(input));
  assert.equal(Object.hasOwn(result,'__proto__'),true);
  assert.equal({}.safe,undefined);
});
for(const [label,input]of[
  ['duplicate root key','{"x":1,"x":2}'],
  ['escaped duplicate key','{"x":1,"\\u0078":2}'],
  ['nested duplicate key','[{"x":1,"x":2}]'],
  ['non-finite exponent','1e999'],
  ['unterminated string','"abc'],
  ['invalid Unicode escape','"\\u01XZ"'],
  ['invalid string escape','"\\z"'],
  ['raw control character','"a\nb"'],
  ['array trailing comma','[1,]'],
  ['object trailing comma','{"a":1,}'],
  ['leading numeric zero','01'],
  ['trailing content','true false'],
  ['non-JSON whitespace','\u00a0null'],
  ['empty input',''],
  ['incomplete literal','tru'],
])test('rejects '+label,()=>assert.throws(()=>parse(b(input))));
test('rejects malformed UTF-8 rather than replacing bytes',()=>{
  assert.throws(()=>parse(Buffer.from([0x22,0xc0,0xaf,0x22])),/UTF-8/);
});
test('enforces byte, string, depth and token bounds',()=>{
  assert.throws(()=>parse(b('null'),{maxBytes:3}),/byte bound/);
  assert.throws(()=>parse(b('"abc"'),{maxStringChars:2}),/string bound/);
  assert.throws(()=>parse(b('[[[0]]]'),{maxDepth:2}),/nesting bound/);
  assert.throws(()=>parse(b('[0,1,2]'),{maxTokens:3}),/token bound/);
  assert.throws(()=>parse(b('null'),{maxTokens:0}),/Invalid/);
});

// This is a deliberately boring snapshot of the pre-optimization scanner. It
// is kept here as a differential oracle so that future fast-path changes are
// checked against the behavior corpus instead of only against native JSON.
function currentBehaviorParse(bytes, options={}) {
  if(!Buffer.isBuffer(bytes)) throw Error('Strict JSON requires exact input bytes');
  const limits={...DEFAULTS,...options};
  for(const [name,value] of Object.entries(limits)) if(!Number.isSafeInteger(value)||value<1) throw Error('Invalid JSON bound: '+name);
  if(bytes.length>limits.maxBytes) throw Error('JSON byte bound exceeded');
  let text;
  try { text=new TextDecoder('utf-8',{fatal:true,ignoreBOM:true}).decode(bytes); }
  catch { throw Error('Malformed UTF-8 JSON'); }
  if(text.charCodeAt(0)===0xfeff) text=text.slice(1);
  let offset=0,tokens=0;
  const problem=message=>{throw Error(message+' at JSON character '+offset);};
  const whitespace=()=>{while(offset<text.length&&/[\x20\x09\x0a\x0d]/.test(text[offset]))offset++;};
  const token=()=>{if(++tokens>limits.maxTokens)problem('JSON token bound exceeded');};
  function string(key) {
    token();
    const start=offset++;
    while(offset<text.length) {
      if(offset-start-1>limits.maxStringChars)problem('JSON string bound exceeded');
      const code=text.charCodeAt(offset++);
      if(code===34) return key?JSON.parse(text.slice(start,offset)):undefined;
      if(code<32)problem('Unescaped JSON control character');
      if(code===92) {
        const escape=text[offset++];
        if(escape==='u') {
          if(!/^[0-9a-fA-F]{4}$/.test(text.slice(offset,offset+4)))problem('Invalid JSON Unicode escape');
          offset+=4;
        } else if(!['"','\\','/','b','f','n','r','t'].includes(escape))problem('Invalid JSON string escape');
      }
    }
    problem('Unterminated JSON string');
  }
  function value(depth) {
    if(depth>limits.maxDepth)problem('JSON nesting bound exceeded');
    whitespace(); token();
    const first=text[offset];
    if(first==='"') { string(false); return; }
    if(first==='{'||first==='[') {
      offset++;
      const object=first==='{',close=object?'}':']',keys=object?new Set():null;
      whitespace();
      if(text[offset]===close) {offset++;return;}
      while(true) {
        whitespace();
        if(object) {
          if(text[offset]!=='"')problem('Expected JSON object key');
          const key=string(true);
          if(keys.has(key))problem('Duplicate decoded JSON key '+JSON.stringify(key));
          keys.add(key); whitespace();
          if(text[offset++]!==':')problem('Expected JSON colon');
        }
        value(depth+1); whitespace();
        const separator=text[offset++];
        if(separator===close)return;
        if(separator!==',')problem('Expected JSON comma or closing bracket');
      }
    }
    for(const literal of ['true','false','null']) if(text.startsWith(literal,offset)) {offset+=literal.length;return;}
    const number=/-?(?:0|[1-9][0-9]*)(?:\.[0-9]+)?(?:[eE][+-]?[0-9]+)?/y;
    number.lastIndex=offset;
    const match=number.exec(text);
    if(!match)problem('Expected JSON value');
    if(!Number.isFinite(Number(match[0])))problem('Non-finite JSON number');
    offset=number.lastIndex;
  }
  value(0); whitespace();
  if(offset!==text.length)problem('Trailing JSON content');
  return JSON.parse(text);
}

function syntheticManifest(count) {
  const modules=[];
  for(let i=0;i<count;i++) modules.push({
    id:`module-${i}`,owner:`owner-${i%97}`,enabled:i%7!==0,priority:i%13,
    paths:[`src/pkg${i%31}/Class${i}.java`,`src/pkg${i%31}/Class${i}.class`],
    metadata:{kind:i%2?'class':'interface',tags:[`tag-${i%11}`,`phase-${i%5}`],checksum:`${(i*2654435761>>>0).toString(16).padStart(8,'0')}`}
  });
  return b(JSON.stringify({version:8,generatedAt:'2026-11-30T00:00:00.000Z',modules,policy:{strict:true,limits:{depth:128,tokens:8000000}}}));
}

function resultOf(fn, bytes, options) {
  try { return {ok:true,value:fn(bytes,options)}; }
  catch(error) { return {ok:false,error:error.message}; }
}

function measure(fn, bytes, iterations) {
  for(let i=0;i<2;i++) fn(bytes);
  const started=process.hrtime.bigint();
  for(let i=0;i<iterations;i++) fn(bytes);
  return Number(process.hrtime.bigint()-started)/1e6;
}

test('matches the current behavior corpus and reports bounded-manifest throughput',()=>{
  const fabricRoot=path.resolve(__dirname,'../../..');
  const corpus=[
    ['network-rules-v7-ordinary.json',fs.readFileSync(path.join(fabricRoot,'tools/deobfuscation/roundtrip-batches/network-rules-v7-ordinary.json'))],
    ['lifecycle-v4.json',fs.readFileSync(path.join(fabricRoot,'tools/deobfuscation/roundtrip-batches/lifecycle-v4.json'))],
    ['config-v4.json',fs.readFileSync(path.join(fabricRoot,'tools/deobfuscation/roundtrip-batches/config-v4.json'))],
    ['verified-source-bundle-v8.json',fs.readFileSync(path.join(fabricRoot,'docs/deobfuscation/roundtrip/evidence/2026-11-30-eighth-cycle/workstream-inventories/verified-source-bundle-v8.json'))],
    ['synthetic-manifest-5k.json',syntheticManifest(5000)],
    ['synthetic-manifest-25k.json',syntheticManifest(25000)],
    ['escaped-duplicate-key',b('{"x":1,"\\u0078":2}')],
    ['malformed-utf8',Buffer.from([0x22,0xc0,0xaf,0x22])],
    ['malformed-lone-continuation',Buffer.from([0x22,0x80,0x22])],
    ['malformed-truncated-sequence',Buffer.from([0x22,0xe2,0x82,0x22])],
    ['malformed-encoded-surrogate',Buffer.from([0x22,0xed,0xa0,0x80,0x22])],
    ['nonfinite-number',b('1e999')],
    ['token-bound',b('[0,1,2]'),{maxTokens:3}],
    ['duplicate-root-key',b('{"x":1,"x":2}')],
    ['nested-duplicate-key',b('[{"x":1,"x":2}]')],
    ['unterminated-string',b('"abc')],
    ['invalid-unicode-escape',b('"\\u01XZ"')],
    ['invalid-string-escape',b('"\\z"')],
    ['raw-control-character',b('"a\nb"')],
    ['array-trailing-comma',b('[1,]')],
    ['object-trailing-comma',b('{"a":1,}')],
    ['leading-zero',b('01')],
    ['trailing-content',b('true false')],
    ['non-json-whitespace',b('\u00a0null')],
    ['empty-input',b('')],
    ['incomplete-literal',b('tru')],
    ['bad-unicode-bytes',Buffer.from([0x22,0xc0,0xaf,0x22])],
    ['too-many-bytes',b('null'),{maxBytes:3}],
    ['too-long-string',b('"abc"'),{maxStringChars:2}],
    ['too-deep',b('[[[0]]]'),{maxDepth:2}],
    ['invalid-bound',b('null'),{maxTokens:0}],
    ['valid-bom',b('\ufeff{"ok":true}')],
    ['escaped-surrogate-pair',b('"\\ud83d\\ude00"')],
    ['unicode-normalized-duplicate',b('{"\\u00e9":1,"é":2}')],
    ['surrogate-pair-duplicate',b('{"\\ud83d\\ude00":1,"😀":2}')],
    ['nested-arrays',b('[[],[null,{"x":-0.0e-2}]]')],
    ['boolean-prefix',b('truex')]
  ];
  for(const [name,bytes,options] of corpus) {
    const expected=resultOf(currentBehaviorParse,bytes,options);
    const actual=resultOf(parse,bytes,options);
    assert.equal(actual.ok,expected.ok,name+' acceptance changed');
    if(actual.ok) assert.deepEqual(actual.value,expected.value,name+' value changed');
    else assert.equal(actual.error,expected.error,name+' rejection changed');
  }

  // Seeded grammar-noise cases exercise exact rejection offsets and unusual
  // escape/number boundaries without making test results nondeterministic.
  let random=0x51a7c0de;
  const alphabet='{}[],:"\\0123456789-+.eEtruefalsnul /\t\n\r';
  for(let sample=0;sample<512;sample++) {
    let source='';
    random=(Math.imul(random,1664525)+1013904223)>>>0;
    const length=random%96;
    for(let i=0;i<length;i++) {
      random=(Math.imul(random,1664525)+1013904223)>>>0;
      source+=alphabet[random%alphabet.length];
    }
    const bytes=b(source);
    const expected=resultOf(currentBehaviorParse,bytes);
    const actual=resultOf(parse,bytes);
    assert.equal(actual.ok,expected.ok,'noise sample '+sample+' acceptance changed');
    if(actual.ok) assert.deepEqual(actual.value,expected.value,'noise sample '+sample+' value changed');
    else assert.equal(actual.error,expected.error,'noise sample '+sample+' rejection changed');
  }

  const benchmarkCorpus=corpus.slice(0,6);
  const report=[];
  for(const [name,bytes] of benchmarkCorpus) {
    const iterations=bytes.length>1000000?3:100;
    const baselineMs=measure(currentBehaviorParse,bytes,iterations);
    const optimizedMs=measure(parse,bytes,iterations);
    report.push({name,bytes:bytes.length,iterations,baselineMs:Number(baselineMs.toFixed(3)),optimizedMs:Number(optimizedMs.toFixed(3)),baselineMsPerParse:Number((baselineMs/iterations).toFixed(3)),optimizedMsPerParse:Number((optimizedMs/iterations).toFixed(3)),speedup:Number((baselineMs/optimizedMs).toFixed(2)),optimizedMbPerSecond:Number((bytes.length*iterations/1048576/(optimizedMs/1000)).toFixed(2))});
  }
  console.log('strict-json benchmark '+JSON.stringify(report));
});
