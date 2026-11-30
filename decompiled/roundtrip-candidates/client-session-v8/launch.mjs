import path from 'node:path';
import {run, scope} from './workflow.mjs';
const [name, script, ...args] = process.argv.slice(2);
const result = run(name, [process.execPath, path.join(scope, script), ...args]);
console.log(JSON.stringify({name, numericExit:result.numericExit, launchError:result.launchError || null}));
process.exitCode = result.numericExit ?? 1;
