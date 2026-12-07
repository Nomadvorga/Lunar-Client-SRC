const fs = require('node:fs');
const path = require('node:path');
const runs = process.argv.slice(2).map(name => {
  const root = path.resolve('tools/web-restoration-smoke/run', name);
  const result = JSON.parse(fs.readFileSync(path.join(root, 'evidence/result.json'), 'utf8'));
  const { theme, rawIntervalsMs, ...cadence } = result.screenshots[0].dom;
  const profile = result.scenes.find(scene => scene.id === 'save-native-stage-profile')?.result;
  return { name, artifactSha256: result.artifactSha256, cadence, profile };
});
console.log(JSON.stringify({ runs }, null, 2));
