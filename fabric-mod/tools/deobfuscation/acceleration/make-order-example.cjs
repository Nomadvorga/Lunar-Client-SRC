'use strict';
// Registers sealed research proposals for a NEW source-only materialization.
const fs = require('node:fs');
const path = require('node:path');
const {digest, pinnedReader} = require('./plan.cjs');
const proposalPath = 'decompiled/roundtrip-candidates/acceleration-research-v1/03-declaration-order/result.json';
const output = 'fabric-mod/build/deobfuscation/acceleration/events-order-input-01';
if (fs.existsSync(output)) throw Error('Refuse to replace an existing source-order registration');
const proposalPin = {path:proposalPath, sha256:digest(fs.readFileSync(proposalPath))};
const reader = pinnedReader(process.cwd());
const research = reader.json(proposalPin);
if (research.schema !== 'declaration-order-research-v1' || research.status !== 'RESEARCH_ONLY_NO_PROMOTION' || research.proposed.length !== 5) throw Error('Unexpected sealed proposal set');
const manifest = {schema:'source-declaration-order-input-v1', proposal_file:proposalPin,
  selections:research.proposed.map(row => ({owner:row.owner, source:{path:row.sourcePath, sha256:row.sourceSha256}}))};
reader.verifyUnchanged();
const bytes = Buffer.from(JSON.stringify(manifest, null, 2)+'\n');
fs.mkdirSync(path.dirname(output), {recursive:true});
fs.mkdirSync(output);
const file = output+'/manifest.json';
fs.writeFileSync(file, bytes, {flag:'wx'});
if (!fs.readFileSync(file).equals(bytes)) throw Error('Source-order registration readback differs');
console.log(JSON.stringify({manifest:file, sha256:digest(bytes), source_hypotheses:manifest.selections.length, compiler_invocations:0, oracle_invocations:0, new_accepted_classes:0}));
