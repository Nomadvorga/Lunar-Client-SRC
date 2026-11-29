'use strict';
const test=require('node:test');
const assert=require('node:assert/strict');
const {parse}=require('./strict-json.cjs');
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
