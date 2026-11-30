'use strict';
// Independent physical classfile reader; no class loading or semantic oracle.
const assert=require('node:assert/strict'),crypto=require('node:crypto');
const hash=b=>crypto.createHash('sha256').update(b).digest('hex');
function physical(b){
 assert(b.length<=32*1024*1024);let p=0;
 const take=n=>{assert(Number.isSafeInteger(n)&&n>=0&&p+n<=b.length,'Physical class bounds');const x=b.subarray(p,p+n);p+=n;return x;};
 const u1=()=>take(1)[0],u2=()=>take(2).readUInt16BE(),u4=()=>take(4).readUInt32BE();
 function mutf(v){let s='';for(let q=0;q<v.length;){const a=v[q++];if(a<128)s+=String.fromCharCode(a);else if((a&224)===192){assert(q<v.length&&(v[q]&192)===128);s+=String.fromCharCode(((a&31)<<6)|(v[q++]&63));}else{assert((a&240)===224&&q+1<v.length&&(v[q]&192)===128&&(v[q+1]&192)===128);s+=String.fromCharCode(((a&15)<<12)|((v[q++]&63)<<6)|(v[q++]&63));}}return s;}
 assert.equal(u4(),0xcafebabe);const minor=u2(),major=u2(),count=u2(),cp=Array(count);
 for(let i=1;i<count;i++){const tag=u1();switch(tag){case 1:cp[i]={tag,value:mutf(take(u2()))};break;case 3:case 4:take(4);cp[i]={tag};break;case 5:case 6:take(8);cp[i]={tag};i++;break;case 7:case 8:case 16:case 19:case 20:cp[i]={tag,index:u2()};break;case 9:case 10:case 11:case 12:case 17:case 18:cp[i]={tag,a:u2(),b:u2()};break;case 15:cp[i]={tag,kind:u1(),index:u2()};break;default:throw Error('Physical CP tag '+tag);}}
 const utf=i=>{assert.equal(cp[i]?.tag,1);return cp[i].value;},cls=i=>{if(!i)return null;assert.equal(cp[i]?.tag,7);return utf(cp[i].index);};
 function attrs(){const rows=[];for(let n=u2();n--;){const name=utf(u2()),length=u4(),offset=p,data=take(length);const row={name,length,offset,payloadSha256:hash(data)};
  if(name==='Code'){let q=0;const get=n=>{assert(q+n<=data.length);const v=data.subarray(q,q+n);q+=n;return v;},v2=()=>get(2).readUInt16BE(),v4=()=>get(4).readUInt32BE();get(4);get(v4());get(v2()*8);const children=[];for(let k=v2();k--;){const name=utf(v2()),length=v4(),childOffset=offset+q,payload=get(length);children.push({name,length,offset:childOffset,payloadSha256:hash(payload)});}assert.equal(q,data.length);row.children=children;
  }else if(name==='Signature'){assert.equal(length,2);row.signature=utf(data.readUInt16BE());}
  rows.push(row);
 }return rows;}
 const access=u2(),name=cls(u2()),parent=cls(u2()),interfaces=[];for(let n=u2();n--;)interfaces.push(cls(u2()));
 const members=()=>{const r=[];for(let n=u2();n--;){r.push({access:u2(),name:utf(u2()),descriptor:utf(u2()),attributes:attrs()});}return r;};
 const fields=members(),methods=members(),attributes=attrs();assert.equal(p,b.length);
 return {minor,major,access,name,parent,interfaces,fields,methods,attributes,parsedBytes:p,sha256:hash(b),bytes:b.length};
}
module.exports={physical};
