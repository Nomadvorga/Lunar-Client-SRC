'use strict';

// Validate loss-sensitive JSON before native parsing: duplicate decoded keys,
// malformed UTF-8, non-finite numbers and resource-bound violations fail closed.
const {TextDecoder}=require('node:util');
const DEFAULTS=Object.freeze({maxBytes:128*1024*1024,maxDepth:128,maxTokens:8000000,maxStringChars:16*1024*1024});
const UTF8_DECODER=new TextDecoder('utf-8',{fatal:true,ignoreBOM:true});
const NUMBER=/-?(?:0|[1-9][0-9]*)(?:\.[0-9]+)?(?:[eE][+-]?[0-9]+)?/y;
const isHexDigit=code=>(code>=48&&code<=57)||(code>=65&&code<=70)||(code>=97&&code<=102);
function parse(bytes, options={}) {
  if (!Buffer.isBuffer(bytes)) throw Error('Strict JSON requires exact input bytes');
  const limits={...DEFAULTS,...options};
  for (const [name,value] of Object.entries(limits)) if (!Number.isSafeInteger(value)||value<1) throw Error('Invalid JSON bound: '+name);
  if (bytes.length>limits.maxBytes) throw Error('JSON byte bound exceeded');
  let text;
  try { text=UTF8_DECODER.decode(bytes); }
  catch { throw Error('Malformed UTF-8 JSON'); }
  if (text.charCodeAt(0)===0xfeff) text=text.slice(1);
  let offset=0,tokens=0;
  const problem=message=>{throw Error(message+' at JSON character '+offset);};
  const whitespace=()=>{while(offset<text.length){const code=text.charCodeAt(offset);if(code!==32&&code!==9&&code!==10&&code!==13)break;offset++;}};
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
          if(offset+4>text.length||!isHexDigit(text.charCodeAt(offset))||!isHexDigit(text.charCodeAt(offset+1))||!isHexDigit(text.charCodeAt(offset+2))||!isHexDigit(text.charCodeAt(offset+3)))problem('Invalid JSON Unicode escape');
          offset+=4;
        } else if(escape!=='"'&&escape!=='\\'&&escape!=='/'&&escape!=='b'&&escape!=='f'&&escape!=='n'&&escape!=='r'&&escape!=='t')problem('Invalid JSON string escape');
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
    const literal=first==='t'?'true':first==='f'?'false':first==='n'?'null':null;
    if(literal&&text.startsWith(literal,offset)) {offset+=literal.length;return;}
    NUMBER.lastIndex=offset;
    const match=NUMBER.exec(text);
    if(!match)problem('Expected JSON value');
    if(!Number.isFinite(Number(match[0])))problem('Non-finite JSON number');
    offset=NUMBER.lastIndex;
  }
  value(0); whitespace();
  if(offset!==text.length)problem('Trailing JSON content');
  return JSON.parse(text);
}
module.exports={parse,DEFAULTS};
