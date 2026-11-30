'use strict';
const test=require('node:test'), assert=require('node:assert/strict');
const {inspect,reorder,indexProposals}=require('./order-source.cjs');
const {digest}=require('./plan.cjs');
const source=(extra='',gap='\n\n')=>Buffer.from('/* outer retained */\npackage example;\npublic class Parent {\n  private int outer;\n'+extra+'  public static class Left extends Parent {\n    private String text = "} class not-a-declaration";\n  }'+gap+'  public static class Right extends Parent {\n    int value;\n  }\n}\n');
test('moves exact declarations while preserving prefix suffix and slot gaps',()=>{
 const before=source(), result=reorder(before,['Right','Left'],{owner:'example/Parent',sha256:digest(before)}), after=inspect(result.bytes);
 assert.deepEqual(after.lexical,['Right','Left']); assert.equal(result.audit.members.length,2); assert.equal(result.audit.external_bytes_preserved,true); assert.equal(result.audit.accepted,false); assert.deepEqual(before,source());
 assert.deepEqual(result.audit.members.map(m=>m.sha256).sort(),inspect(before).members.map(m=>m.sha256).sort());
});
test('supports CRLF and dollar signs without regex interpolation',()=>{
 const bytes=Buffer.from(source().toString().replaceAll('Parent','Parent$X').replaceAll('Left','Left$Y').replaceAll('\n','\r\n'));
 assert.deepEqual(inspect(reorder(bytes,['Right','Left$Y']).bytes).lexical,['Right','Left$Y']);
});
for(const [name,edit] of [
 ['attached annotation',s=>s.replace('  public static class Left','  @Deprecated\n  public static class Left')],
 ['attached comment',s=>s.replace('  public static class Left','  /* belongs to Left */\n  public static class Left')],
 ['interleaved field',s=>s.replace('  public static class Right','  int interleaved;\n  public static class Right')],
 ['trailing method',s=>s.replace('\n}\n','\n  void trailing() {}\n}\n')],
 ['unicode preprocessing',s=>s.replace('int outer','int \\u006futer')],
 ['non-ASCII bytes',s=>s.replace('int outer','int föo')],
 ['allocation initializer',s=>s.replace('int value;','Object value = new Object();')],
 ['text block',s=>s.replace('int value;','String value = """\nvalue\n""";')],
 ['deeper class',s=>s.replace('int value;','class Deeper {}')],
 ['interface',s=>s.replace('int value;','interface Inner {}')],
 ['unbalanced body',s=>s.slice(0,-3)],
 ['another outer',s=>s+'class Extra {}\n'],
 ['non-plain header',s=>s.replace('public static class Left','public static final class Left')],
]) test('rejects '+name,()=>assert.throws(()=>reorder(Buffer.from(edit(source().toString())),['Right','Left'])));
test('rejects missing duplicated foreign and no-op permutation members',()=>{
 for(const order of [['Left'],['Left','Left'],['Right','Foreign'],['Left','Right']]) assert.throws(()=>reorder(source(),order));
});
test('rejects owner or source hash drift',()=>{
  assert.throws(()=>reorder(source(),['Right','Left'],{owner:'example/Other'}));
  assert.throws(()=>reorder(source(),['Right','Left'],{sha256:'0'.repeat(64)}));
});
test('proposal index is equivalent to first-match ordering lookup',()=>{
  const proposed=Array.from({length:100000},(_,i)=>({owner:'unused/'+i,marker:i}));
  proposed.push({owner:'selected/duplicate',marker:'first'});
  proposed.push({owner:'selected/duplicate',marker:'later'});
  const selections=['selected/duplicate','unused/99999','missing/owner'];
  const expected=selections.map(owner=>proposed.find(row=>row.owner===owner));
  const byOwner=indexProposals(proposed);
  const actual=selections.map(owner=>byOwner.get(owner));
  assert.deepEqual(actual,expected);
  assert.equal(byOwner.get('selected/duplicate').marker,'first');
  assert.equal(byOwner.get('missing/owner'),undefined);
  assert.equal(indexProposals([{owner:'before-null'},null,{owner:'after-null'}]),null);
});
