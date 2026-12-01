// Parse saved static evidence only. Never imports, loads, or executes target classes.
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const assert = require('node:assert/strict');
const root = path.resolve(__dirname, '../../..');
const read = p => fs.readFileSync(path.resolve(root, p), 'utf8').replace(/^\uFEFF/, '');
const json = p => JSON.parse(read(p));
const hash = p => crypto.createHash('sha256').update(fs.readFileSync(path.resolve(root, p))).digest('hex');
const local = path.relative(root, __dirname).replaceAll('\\', '/');
const write = (p, data) => fs.writeFileSync(path.join(__dirname, p), JSON.stringify(data, null, 2) + '\n');
const manifest = json(local + '/evidence/original-manifest.json');
const index = json(local + '/tab-index-evidence.json');
const indexReport = json('fabric-mod/build/deobfuscation/bytecode/report.json');
const originals = Object.fromEntries(manifest.classes.map(c => [c.alias, c]));
const parsed = {};
for (const c of manifest.classes) {
  assert.equal(hash(c.source), c.sourceSha256, 'Source drift: ' + c.source);
  const file = local + '/' + c.evidence;
  const lines = read(file).split(/\r?\n/);
  const methods = [];
  for (let i = 0; i < lines.length; i++) {
    if (!/^  (public|private|protected) .*\);$/.test(lines[i])) continue;
    const declaration = lines[i].trim();
    const token = declaration.slice(0, declaration.indexOf('(')).split(/\s+/).at(-1);
    const descriptor = lines[i + 1]?.trim().replace(/^descriptor: /, '');
    assert.ok(descriptor?.startsWith('('), 'Missing descriptor at ' + file + ':' + (i + 1));
    let end = i + 1;
    while (end < lines.length && !/^  (public|private|protected) /.test(lines[end]) && lines[end] !== '}') end++;
    const instructions = [];
    let code = false;
    for (let j = i + 1; j < end; j++) {
      if (lines[j].trim() === 'Code:') code = true;
      if (/^      (LineNumberTable|StackMapTable|LocalVariableTable|Exception table):/.test(lines[j])) code = false;
      const m = code && lines[j].match(/^\s+(\d+):\s+([a-z][a-z0-9_]*)\b(.*)$/);
      if (m) instructions.push({ offset: Number(m[1]), opcode: m[2], text: lines[j].trim(), evidence_line: j + 1 });
    }
    methods.push({ owner: c.owner, name: token.includes('.') ? '<init>' : token, descriptor,
      declaration, evidence: file, evidence_lines: [i + 1, end], instructions });
  }
  parsed[c.alias] = methods;
}
const methods = {};
function select(id, alias, name, descriptor) {
  const candidates = parsed[alias].filter(m => m.name === name && (!descriptor ||
    (descriptor instanceof RegExp ? descriptor.test(m.descriptor) : m.descriptor === descriptor)));
  assert.equal(candidates.length, 1, id + ': expected unique original method');
  methods[id] = candidates[0];
}
const n = 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC';
const o = 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO';
select('tab_init', 'tab', '<init>', '()V');
select('tab_id', 'tab', 'getId', '()Ljava/lang/String;');
select('tab_configure', 'tab', n, /;\)V$/);
select('tab_press', 'tab', 'IOHOIIIRIHIICHRRHORRRCIRRRORRI', '()V');
select('tab_release', 'tab', 'CHHRICCRCCOORIRCOOCOHRRHRRROCO', '(Z)V');
select('tab_active', 'tab', 'isActive', '()Z');
select('ping_draw', 'tab', n, /;IFF\)Z$/);
select('ping_filter', 'tab', 'ICHOCHCHOIORIOCHHCOROIIRICICIC', '(I)Z');
select('ping_color', 'tab', 'IHOROIOOICOOHOCCRCOHHRCHICICHC', '(I)I');
select('logo_wrapper', 'tab', n, /;FFLjava\/util\/UUID;\)Z$/);
select('badge_wrapper', 'tab', o, /;FFLjava\/util\/UUID;\)Z$/);
select('logo_draw', 'tab', n, /;FFFLjava\/util\/UUID;\)Z$/);
select('badge_draw', 'tab', o, /;FFFLjava\/util\/UUID;\)Z$/);
select('hide_npc_gate', 'tab', 'IHIHRRROROHRIRIIROOROOHCRICCII', '()Z');
select('move_self_gate', 'tab', 'HHOHRRHORCROOHCCHCIIICCCRHROIH', '()Z');
select('right_icon_gate', 'tab', 'HOOCRHIRCRIHHRRCIHRICIOIRORORC', '()Z');
select('header_color_getter', 'tab', 'CROHCOCCRHIRCCOCHCRCIHOHIHCHOC');
select('footer_color_getter', 'tab', 'RRORHIICIRRCCORHOIOHCIOIIHRIOC');
select('disable_header_getter', 'tab', 'RCORCRCOHCICCICORORIIOCCHOOOHC');
select('disable_footer_getter', 'tab', 'IRRIIOORRCHHIOOCIOOOHRORIOHICH');
select('keybind_base_init', 'keybindBase', '<init>', /^\(Lcom\/moonsworth\/lunar\/client\/OHIC.*Ljava\/lang\/Object;\)V$/);
select('press_register', 'keybindBase', 'COCICIOHOOIIHHHIRCHORHIIHOHRIR');
select('release_register', 'keybindBase', n, /^\(Lit\/unimi\/dsi\/fastutil\/booleans\/BooleanConsumer;/);
select('screen_gate_setter', 'keybindBase', 'RCOHCIHCCCHCRORRCRIIIRHRRHORIR');
select('keybind_bind_vanilla', 'keybind', o);
select('keybind_ready', 'keybind', 'IOHRRHRIRCOIOORHIRHIICICIOROIR', '()Z');
select('dispatch', 'keybindDispatcher', n, /;Z\)V$/);
select('keyboard_event', 'keybindDispatcher', 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI');
select('keybind_registry_add', 'keybindDispatcher', o);
select('replay_consumer', 'replayKeySnapshot', n);
select('global_icon_gate', 'generalSettings', 'RRHCCRHIIRRRRIHIOOIRIIHOOOOOOH', '()Z');
select('global_logo_getter', 'generalSettings', 'HHHHRCHRCORHRIHOCCOIRHOCIOCCRR');
select('global_badge_getter', 'generalSettings', 'RCHCCCOIRHCRRCHRRCRRCHHOORHOOC');
select('location_getter', 'locationResource', 'ICRCRROHOROIHORIHHIIRICCOCROHI');
select('location_lobby_gate', 'locationState', 'IICHRCOIHRHIIOORROHOIHCOCCCHHC', '()Z');

const siteSpecs = {
  tab_init: [[9, 'COOCOOOHIOOOOCHRIRIRORHOHIOCHR:'], [15, 'putfield'], [446, 'KEY_TAB'], [461, 'bridge$keyBindPlayerList:'], [466, '.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:'], [479, 'iconst_0'], [486, 'RIHIHOCIOCCOHIHHICCOCCICIHHOII:']],
  tab_configure: [[82, 'InvokeDynamic #4:run:'], [87, 'COCICIOHOOIIHHHIRCHORHIIHOHRIR:'], [91, 'InvokeDynamic #5:accept:'], [96, '.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:'], [104, 'iconst_0'], [105, 'RCOHCIHCCCHCRORRCRIIIRHRRHORIR:']],
  tab_press: [[0, 'IHORCCRIHROICOIRHOCICHIOOIHIIR:'], [3, 'ifnonnull'], [15, 'active:Z'], [25, 'lconst_0'], [26, 'IOHORHROICOIIHOCIHCRCCIOHHIHRH:']],
  tab_release: [[1, 'RIHIHOCIOCCOHIHHICCOCCICIHHOII:'], [10, 'ifeq'], [14, 'ifeq'], [17, 'return'], [20, 'active:Z']],
  tab_active: [[1, 'active:Z'], [4, 'ireturn']],
  keybind_base_init: [[33, 'sipush        200'], [36, 'OHRHCCIHCOOIOROOHIOOHRIIHHRIOI:I'], [63, 'CORRHHIOCHHIIIHOHHCHHIHCOCHIHC:'], [67, '.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO:']],
  press_register: [[1, 'OCHCHCHHRCIOCOIOOHOIRRIHHHRHII:'], [5, 'List.add:']],
  release_register: [[1, 'HICOCCCOIRIRICORCOOCIOCOIOOCRO:'], [5, 'List.add:']],
  screen_gate_setter: [[2, 'HOHRRIHROCOROCHCIRIIRCCOICIRIR:']],
  keybind_bind_vanilla: [[2, 'HCOORHCIHHRHRCCRORHIRRICOOCIIO:'], [10, 'HashBiMap.put:']],
  keybind_ready: [[0, 'iconst_1']],
  dispatch: [[5, '.equals:'], [23, '.isEnabled:'], [33, '.HHCRHRHIIHOICOIIHOOHRHRICCRCHI:'], [47, '.IOIIHIRROOHCIHIOOHOIHCRCCRHRIO:'], [61, '.isKeyDown:'], [68, '.IOHRRHRIRCOIOORHIRHIICICIOROIR:'], [79, 'System.currentTimeMillis:'], [82, '.IOHORHROICOIIHOCIHCRCCIOHHIHRH:'], [87, '.HHHICCOCCOHIICCHRIHIOOOHHHROHH:'], [133, 'Runnable.run:'], [143, '.isDown:'], [162, '.HHHICCOCCOHIICCHRIHIOOOHHHROHH:'], [165, 'System.currentTimeMillis:'], [169, '.HIOHCHOIOIHRCIICRIOHROCCOHORIH:'], [174, '.OIICIIRHCICIHORRCRIOCIORRORCIH:'], [179, 'ifgt          235'], [225, 'iconst_1'], [226, 'BooleanConsumer.accept:'], [278, 'iconst_0'], [279, 'BooleanConsumer.accept:']],
  replay_consumer: [[32, '.isEnabled:'], [40, '.isActive:'], [48, '.bridge$isKeyDown:'], [56, '.IHCHIRHRROOICIRIHRHICHRRRCHCHO:'], [78, '.TAB:'], [83, 'invokespecial'], [90, 'invokeinterface'], [98, 'HOIOIOROHIHORIHRICRCIOHCCCCHHR:']],
  ping_draw: [[1, 'isEnabled:'], [8, 'IOIHCHCHIRORIOORIORCHOHRHCHIOO:'], [27, 'makeConcatWithConstants:'], [35, 'CHOCOCICICOCCHHRRHOHCIOHCORHOO:'], [52, 'HHOOHHCICIICOHRRCORRHIOOCORHII:'], [65, 'IHOROIOOICOOHOCCRCOHHRCHICICHC:'], [71, 'OHRCHIOICRICRCRHCRIHOOHOCCIICC:'], [95, 'HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR:'], [106, ';Ljava/lang/String;DDIZ)F'], [137, ';Ljava/lang/String;DDIZZ)F'], [146, 'ireturn']],
  ping_filter: [[1, 'ifge'], [8, 'OHRROIIRRCHIRHIHROOOHICHRICCOC:'], [16, 'if_icmpne'], [22, 'isEnabled:'], [25, 'ifeq          41'], [29, 'HRHIOHRRICRRHHIIOICOIOOCIHHHCH:'], [42, 'ifle          65'], [46, 'sipush        500'], [53, 'IROCIIIIOHHCROOORORIHRCCRRROOO:']],
  ping_color: [[1, 'ifge          16'], [17, 'bipush        65'], [35, 'bipush        120'], [53, 'sipush        250'], [72, 'IRIOCIHCIRIOHIRHHOOCOCIIORRHCR:']],
  logo_wrapper: [[9, 'HHHHRCHRCORHRIHOCCOIRHOCIOCCRR:'], [30, ';FFFLjava/util/UUID;)Z']],
  badge_wrapper: [[9, 'RCHCCCOIRHCRRCHRRCRRCHHOORHOOC:'], [26, 'fadd'], [32, ';FFFLjava/util/UUID;)Z']],
  logo_draw: [[8, 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC:'], [15, 'ifnonnull'], [120, 'OIHOCIHORICCICHRCOIROIHICCIHOI:'], [123, ';FFFFI)V'], [128, 'CHIOIOOOHHORHRIOROCRICHOICCHOH:'], [174, ';FFFFI)V']],
  badge_draw: [[8, 'CHRCRHIHIIIHCRIHHOHHCCCHHHICOC:'], [20, 'CHHIRCHRCRIORHHOIIHIOOOOHHRIIC:'], [43, 'CHHIRCHRCRIORHHOIIHIOOOOHHRIIC:'], [51, ';FFFFI)V']],
  hide_npc_gate: [[1, 'isEnabled:'], [8, 'HRCCIHRCHOHROORRCRORRHCCCIRRII:'], [20, 'HCHROCHIOCRHRCCCOCCRIRIICICORH:'], [23, '.ICRCRROHOROIHORIHHIIRICCOCROHI:'], [26, '.IICHRCOIHRHIIOORROHOIHCOCCCHHC:']],
  right_icon_gate: [[1, 'isEnabled:'], [8, 'ICOIRHHRIRCIIIHOCOHHOCCICOHCIR:']],
  global_icon_gate: [[9, '.HOOCRHIRCRIHHRRCIHRICIOIRORORC:'], [16, 'HCIHOORIRCRHHIRCICHORIROOHCIIH:'], [29, 'IHRIICRROIORHCIOHOOCCIHHCHOHOO:']],
  global_logo_getter: [[1, 'HCIHOORIRCRHHIRCICHORIROOHCIIH:']],
  global_badge_getter: [[1, 'IHRIICRROIORHCIOHOOCCIHHCHOHOO:']],
  location_getter: [[1, 'IHHIHOOCICHRHCHOOOCOCHCHIHICCH:'], [4, '.get:']],
  location_lobby_gate: [[1, 'CHOCHOCHHRICHHOHOCIORIHRICCIIO:'], [4, 'ifnull']],
  header_color_getter: [[1, 'COIHRRIOOCHIOHCRCOCIHOOHHIRCCC:']],
  footer_color_getter: [[1, 'HRRCCORIICOCIIIROROOHORHIOCHRO:']],
  disable_header_getter: [[1, 'ORCOICROIHRRHCCRRCCRRHOCCCOIHO:']],
  disable_footer_getter: [[1, 'OIROIOCRRIHRROROCHORHIOCIRROHI:']]
};
const sites = [];
for (const [id, specs] of Object.entries(siteSpecs)) for (const [offset, includes] of specs) {
  const instruction = methods[id].instructions.find(i => i.offset === offset);
  assert.ok(instruction?.text.includes(includes), `${id}@${offset}: expected ${includes}; got ${instruction?.text}`);
  sites.push({ method: id, ...instruction });
}
const tabLines = read(local + '/evidence/tab.javap.txt').split(/\r?\n/);
const bootstrapBindings = [4, 5].map(number => {
  const start = tabLines.findIndex((l, i) => i > 2400 && l.startsWith('  ' + number + ':'));
  assert.ok(start >= 0);
  const evidence = tabLines.slice(start, start + 5).map((text, i) => ({ line: start + i + 1, text }));
  assert.ok(evidence[3].text.includes(number === 4 ? '.IOHOIIIRIHIICHRRHORRRCIRRRORRI:()V' : '.CHHRICCRCCOORIRCOOCOHRRHRRROCO:(Z)V'));
  return { bootstrap_index: number, evidence };
});
const sourceSpecs = {
  tab: [[27, 54], [65, 102], [109, 219], [222, 269], [347, 359]],
  keybind: [[49, 68], [124, 138]],
  keybindBase: [[33, 67], [149, 186], [199, 206]],
  keybindDispatcher: [[23, 30], [46, 88]],
  replayKeySnapshot: [[24, 33]],
  generalSettings: [[73, 74], [359, 360], [598, 604]],
  locationResource: [[22, 25], [165, 166]],
  locationState: [[19, 36], [48, 50]],
  apolloModTab: [[11, 38]]
};
const extraSources = {
  apolloRoute: { source: 'decompiled/render-complete/readable/com/moonsworth/lunar/client/' + [n, n, n, n, n + '.java'].join('/'), ranges: [[113, 122], [165, 205], [207, 216]] },
  screenUtil: { source: 'decompiled/render-complete/readable/com/moonsworth/lunar/client/util/OCCCRIOCCCOCOHHROCOICRIIHCICIC.java', ranges: [[116, 135]] },
  eventResourceDoc: { source: 'fabric-mod/docs/deobfuscation/EVENT-RESOURCES.md', ranges: [[141, 162]] }
};
const sources = {};
for (const [alias, ranges] of Object.entries(sourceSpecs)) extraSources[alias] = { source: originals[alias].source, ranges };
for (const [alias, spec] of Object.entries(extraSources)) {
  const lines = read(spec.source).split(/\r?\n/);
  sources[alias] = { path: spec.source, sha256: hash(spec.source), excerpts: spec.ranges.map(([start, end]) => {
    assert.ok(start > 0 && end <= lines.length, alias + ': source range out of bounds');
    return { start_line: start, end_line: end, lines: lines.slice(start - 1, end).map((text, i) => ({ line: start + i, text })) };
  }) };
}
assert.equal(manifest.unchanged, true);
assert.equal(hash(manifest.jar), manifest.jarSha256Before, 'Original JAR drift');
assert.equal(indexReport.complete, true);
assert.equal(indexReport.counters.failed, 0);
assert.equal(indexReport.input.sha256, manifest.jarSha256Before);
assert.equal(parsed.tab.length, 51);
assert.equal(index.methods.filter(m => m.class === index.tabOwner).length, 51);
assert.equal(index.externalCalls.length, 4);
const externalBootstrapHandles = index.bootstraps.filter(b => b.target_owner === index.tabOwner && b.source_class !== index.tabOwner);
assert.equal(externalBootstrapHandles.length, 0);
write('evidence/method-proof.json', { methods, checked_sites: sites, bootstrap_bindings: bootstrapBindings });
write('evidence/source-proof.json', sources);
const headerNames = ['CROHCOCCRHIRCCOCHCRCIHOHIHCHOC', 'RRORHIICIRRCCORHOIOHCIOIIHRIOC', 'RCORCRCOHCICCICORORIIOCCHOOOHC', 'IRRIIOORRCHHIOOCIOOOHRORIOHICH'];
const targetedNames = [...headerNames, n, o, 'ICHOCHCHOIORIOCHHCOROIIRICICIC', 'IHIHRRROROHRIRIIROOROOHCRICCII', 'isActive'];
const callsiteAudit = targetedNames.map(name => ({ name, external_direct_calls: index.externalCalls.filter(r => r.target_name === name) }));
write('evidence/callsite-audit.json', { scope: 'Only explicit owner-qualified invoke and bootstrap linkage rows in the supplied original-JAR index; excludes reflective, generated, native, transformed, or external-game code.',
  external_direct_calls: index.externalCalls, external_bootstrap_handles: externalBootstrapHandles, callsite_audit: callsiteAudit,
  index_report: { path: 'fabric-mod/build/deobfuscation/bytecode/report.json', sha256: hash('fabric-mod/build/deobfuscation/bytecode/report.json'), ...indexReport },
  selected_rows: { references: index.references.length, methods: index.methods.length, tab_declared_methods: parsed.tab.length, classes: index.classes.length, bootstraps: index.bootstraps.length } });
console.log(JSON.stringify({ selected_methods: Object.keys(methods).length, checked_sites: sites.length, bootstrap_bindings: bootstrapBindings.length,
  source_files: Object.keys(sources).length, original_jar_unchanged: true, original_tab_methods: parsed.tab.length,
  external_direct_calls: index.externalCalls.length, external_bootstrap_handles: externalBootstrapHandles.length,
  selected_method_lines: Object.fromEntries(Object.entries(methods).map(([id, m]) => [id, { descriptor: m.descriptor, lines: m.evidence_lines }])) }, null, 2));
