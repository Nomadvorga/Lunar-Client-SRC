"""Assemble auditable static-flow findings in this task's owned directory."""
import csv
import hashlib
import json
from pathlib import Path
import re
import subprocess
import sys
import zipfile

sys.dont_write_bytecode = True
from inspect_flow import ROOT, OUT, P, W, F, E, REGISTRY, BASE, LIFECYCLE, BRIDGE, JAVAP

PROVIDER = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
BUS = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
MODULE = P + '/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
TOGGLE = P + '/OHICCRROROHOORIOHHOIHIHHIRCOHC'
SUPPORT = P + '/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR'
ALTERNATE = P + '/RRHICHRIRRRCORIIIOICHIOIROCCRO'
CHILDREN = P + '/HRIIORRRCCIIHRRIOHOHHIHROCIOHI'
PARENT = P + '/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
COLOR = E + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC'
RANGE = E + '$CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
LEGACY = E + '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'
KIND = E + '$ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
OP = E + '$CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC'
COLOR_OPTION = 'com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOOIOHCCCRHHIIRHHIORRIOIRORICO'
CONFIG_PROVIDER = 'com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/CRRRHIIOROHIIOHRHHHRHOHIHCROHC'
SOURCE = ROOT / 'decompiled/render-complete/readable'


def sha(path):
    digest = hashlib.sha256()
    with path.open('rb') as stream:
        for chunk in iter(lambda: stream.read(1024 * 1024), b''):
            digest.update(chunk)
    return digest.hexdigest()


def relative(path):
    return path.relative_to(ROOT).as_posix()


def save(name, value):
    (OUT / name).write_text(json.dumps(value, indent=2) + '\n', encoding='utf-8')


def dump_lines(path):
    # Count physical LF-delimited lines as read/rg do. Some javap switch rows
    # contain CRCRLF, so Python's universal-newline reader invents blank lines.
    return [line.rstrip('\r') for line in path.read_bytes().decode('cp1251').split('\n')]


def methods(label, owner):
    path = OUT / (label + '.javap.txt')
    # javap inherited the host's Windows-1251 locale; retain the raw dump bytes.
    lines = dump_lines(path)
    starts = [i for i, line in enumerate(lines) if line.startswith('  ') and not line.startswith('    ')
              and (line.endswith(');') or line == '  static {};')]
    result = {}
    for position, start in enumerate(starts):
        end = starts[position + 1] if position + 1 < len(starts) else next(
            (i for i in range(start + 1, len(lines)) if lines[i] == '}'), len(lines))
        chunk = lines[start:end]
        desc = next((line.strip().split(': ', 1)[1] for line in chunk if line.startswith('    descriptor: ')), None)
        if desc is None:
            continue
        name = '<clinit>' if lines[start] == '  static {};' else lines[start].split('(')[0].split()[-1]
        if name == owner.replace('/', '.'):
            name = '<init>'
        instructions = []
        for offset, line in enumerate(chunk):
            match = re.match(r'\s+(\d+):\s+([a-z][a-z0-9_]*)(?:\s+(.*))?$', line)
            if match:
                instructions.append({'offset': int(match[1]), 'opcode': match[2],
                                      'operand': match[3] or '', 'dump_line': start + offset + 1})
            elif instructions and instructions[-1]['opcode'] in ('tableswitch', 'lookupswitch'):
                target = re.match(r'\s+(-?\d+|default):\s+(-?\d+)\s*$', line)
                if target:
                    instructions[-1].setdefault('switch_targets', {})[target[1]] = int(target[2])
        result[(name, desc)] = {'owner': owner, 'name': name, 'descriptor': desc,
                                'dump': relative(path), 'dump_lines': [start + 1, end],
                                'instructions': instructions,
                                'raw_method_lines': chunk}
    return result


def main():
    command_records = [json.loads(line) for line in (OUT / 'commands.jsonl').read_text().splitlines() if line]
    assert command_records and all(row['exit_code'] == 0 for row in command_records)
    owners = {Path(row['stdout']).name.removesuffix('.javap.txt'): row['argv'][-1].replace('.', '/') for row in command_records}
    parsed = {label: methods(label, owner) for label, owner in owners.items()}
    facts = []

    def add(key, group, label, name, descriptor, offsets, finding, source_owner=None, source_lines=None):
        method = parsed[label][(name, descriptor)]
        instructions = {row['offset']: row for row in method['instructions']}
        assert set(offsets) <= set(instructions), (key, sorted(set(offsets) - set(instructions)))
        source_path = SOURCE / ((source_owner or method['owner']).split('$')[0] + '.java')
        assert source_path.is_file(), source_path
        if source_lines:
            assert 1 <= source_lines[0] <= source_lines[1] <= len(source_path.read_text(encoding='utf-8').splitlines())
        facts.append({'id': key, 'group': group, 'finding': finding,
                      'confidence': 'high for the stated local static bytecode behavior; activation unproven',
                      'method': {k: v for k, v in method.items() if k != 'raw_method_lines'},
                      'selected_offsets': offsets, 'selected_instructions': [instructions[x] for x in offsets],
                      'source': {'path': relative(source_path), 'lines': source_lines}})

    add('registry-construction', 'Registration and Weather helpers', 'registry', 'OOOCIICRRROIHORCROOOOOIRIHCHRO', '()Ljava/util/Set;', [787, 791, 795, 1034, 1038, 1042],
        'The registry allocates, constructs and stores Fog at 787/791/795 and Weather at 1034/1038/1042. This proves construction operands, not activation.', source_lines=[225, 254])
    add('fog-registry-getter', 'Registration and Weather helpers', 'registry', 'IICHRCHIRIRCOIIHRHIHHHOIIRCRIR', '()L' + F + ';', [1, 4],
        'The Fog getter returns the stored module field; the complete original constant-pool scan finds no member reference to this getter.', source_lines=[436, 438])
    add('weather-registry-getter', 'Registration and Weather helpers', 'registry', 'OCHIOCRRIOHOCRORIRIRIIIHOHROHO', '()L' + W + ';', [1, 4],
        'The Weather getter returns the stored module field; the complete original constant-pool scan finds no member reference to this getter.', source_lines=[616, 618])
    add('weather-strength', 'Registration and Weather helpers', 'weather', 'HRHOICCRIRIIHCCCCICRIIOOCIROOH', '()F', [7, 10, 13, 14, 16, 19, 25, 28],
        'CLEAR returns 0; otherwise this helper returns the configured rainStrength. The complete method has no isEnabled check. No caller or incoming renderer argument is established.', source_lines=[44, 49])
    add('weather-predicate', 'Registration and Weather helpers', 'weather', 'HHICRHICCCHHHHCHIRORCOHIOIOOOH', '(F)Z', [1, 4, 8, 26, 64, 68, 70, 71, 78, 82, 83],
        'A disabled module returns false. When enabled, RAIN/SNOW return true, NATURAL tests the incoming float > 0, and CLEAR returns false. The meaning and producer of that float are unproven.', source_lines=[51, 61])
    add('weather-switch-map', 'Registration and Weather helpers', 'weather-switch', '<clinit>', '()V', [12, 18, 27, 33, 42, 48, 57, 63],
        'The synthetic switch map assigns RAIN=1, SNOW=2, NATURAL=3, CLEAR=4; these are switch-map values, not inferred enum ordinals.', source_owner=W, source_lines=[51, 61])

    add('fog-handler-binding', 'Fog arguments and gates', 'fog', '<init>', '()V', [2, 214, 219, 223, 226, 231, 238, 241, 246, 250, 253, 258],
        'super(false) is followed by a version test: <=25 binds the legacy event, >25 binds the combined-range event, and color is always bound. Bootstrap methods 0/1/2 bind the matching private handlers on this instance. A bound callback is not proof of event production or execution.', source_lines=[31, 39])
    add('fog-density-selector', 'Fog arguments and gates', 'fog', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + KIND + ';)F', [8, 41, 57, 73, 89, 104, 105],
        'The event kind selects WATER, RENDER_DISTANCE, ATMOSPHERIC or DIMENSION multiplier fields; the default is 1.0. Exact kind identities are established by fog-switch-map.', source_lines=[83, 91])
    add('fog-switch-map', 'Fog arguments and gates', 'fog-switch', '<clinit>', '()V', [12, 18, 27, 33, 42, 48, 57, 63, 81, 87, 96, 102, 111, 117],
        'The kind map is WATER=1, RENDER_DISTANCE=2, ATMOSPHERIC=3, DIMENSION=4. The Fog handler operation map is DENSITY=1, START=2, END=3.', source_owner=F, source_lines=[55, 115])
    add('fog-legacy-handler', 'Fog arguments and gates', 'fog', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + LEGACY + ';)V', [5, 12, 16, 19, 33, 60, 65, 70, 75, 76, 77, 90, 93, 106, 109],
        'Mutation requires multiplier !=1 and the external fog guard. DENSITY additionally requires MC_VERSION<=7 and passes eventValue*(multiplier*2) at 77. START/END pass the corresponding conversion helper results at 93/109.', source_lines=[54, 73])
    add('fog-range-handler', 'Fog arguments and gates', 'fog', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + RANGE + ';)V', [5, 12, 16, 19, 26, 29, 35, 38, 41],
        'The same multiplier/guard gates apply. Existing event start and end are converted at 29 and 38; both resulting floats are passed to the range setter at 41.', source_lines=[75, 81])
    add('fog-color-handler', 'Fog arguments and gates', 'fog', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + COLOR + ';)V', [2, 5, 10, 14, 17, 22, 27, 32, 35],
        'The handler selects a color option and skips null. It casts the event double to float, computes RGB through three option methods and passes RGB to the color setter at 35. Its body has neither isEnabled nor the external fog-off guard.', source_lines=[46, 52])
    add('fog-color-selector', 'Fog arguments and gates', 'fog', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO', '(L' + KIND + ';)L' + COLOR_OPTION + ';', [8, 40, 46, 50, 56, 64, 70, 74, 80, 88, 94, 98, 104, 108],
        'RENDER_DISTANCE, ATMOSPHERIC and DIMENSION return their color option only when its paired boolean is true. False toggles, WATER and other kinds yield null. There is no external fog-off check in this selector.', source_lines=[93, 116])
    add('fog-external-guard', 'Fog arguments and gates', 'fog', 'HHOIIOHHOOHRICICCHRIHHOIHCRHRC', '()Z', [0, 3, 8, 11, 15, 21],
        'The optional configuration provider is mapped through fog-guard-lambda and defaults true when absent. This guard is invoked by the density handlers, not by the color handler.', source_lines=[118, 120])
    add('fog-guard-lambda', 'Fog arguments and gates', 'fog', 'HRIIORRRCCIIHRRIOHOHHIHROCIOHI', '(L' + CONFIG_PROVIDER + ';)Ljava/lang/Boolean;', [1, 6, 11, 14, 18],
        'The mapped lambda calls getConfig, reads isFogOff and negates it. A provider that reports fog off therefore blocks the density mutation.', source_lines=[118, 120])
    add('fog-start-conversion', 'Fog arguments and gates', 'fog', 'COOCOOOHIOOOOCHRIRIRORHOHIOCHR', '(FF)F', [0, 3, 5, 11, 17, 20, 25, 28, 35, 38, 43, 49, 52, 54, 57, 59, 61, 62, 63, 64, 71, 74, 79, 81, 82],
        'Let m be the multiplier and s the incoming start. For MC_VERSION<=29: m==0 gives s==0 ? 50 : s*5; otherwise the result is (s==0 ? 0.1 : s)*max(2-m,0.01). For >29, a utility enum receiver RIIHIHOIOIRIIOCIRIHRROHRRCIHIC is loaded at 54 and its CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(FFFFF)F is called at 64 with (0.001,0.001,1,1,m), yielding q; the return is s==0 ? 0.1 : s*q. The utility internals are not analyzed here.', source_lines=[122, 128])
    add('fog-end-conversion', 'Fog arguments and gates', 'fog', 'RHRIIIOICIOOICOHOIHHIIRORHORIR', '(FF)F', [3, 7, 9, 14, 16, 17, 19, 22, 23],
        'Let m be the multiplier and e the incoming end. This helper returns e*5 when m==0; otherwise it returns e*max(2-m,0.01). It has no additional enable or renderer check.', source_lines=[130, 132])

    add('color-event-constructor', 'Event payload and renderer boundary', 'fog-color-event', '<init>', '(L' + KIND + ';DFFF)V', [2, 7, 13, 19, 25, 28],
        'The constructor forwards kind to the event base and stores its double plus RGB arguments at 7/13/19/25. The double feeds the Fog color calculation after a double-to-float cast; its external producer and semantic meaning remain unproven.', source_lines=[69, 75])
    add('range-event-constructor', 'Event payload and renderer boundary', 'fog-range-event', '<init>', '(L' + KIND + ';FZFF)V', [2, 7, 12, 18, 24, 27],
        'The constructor forwards kind and stores an initial float/boolean at 7/12, then the start/end payload floats at 18/24. Those last two fields supply the range-handler input. No constructing member reference is identified in the scanned main JAR.', source_lines=[111, 117])
    add('legacy-event-constructor', 'Event payload and renderer boundary', 'fog-legacy-event', '<init>', '(L' + KIND + ';FZL' + OP + ';F)V', [2, 7, 12, 18, 24, 27],
        'The constructor forwards kind and stores an initial float/boolean, the DENSITY/START/END operation and the final float payload at 7/12/18/24. That final float supplies the legacy-handler conversion input. No constructing member reference is identified in the scanned main JAR.', source_lines=[153, 159])
    add('color-payload-setter', 'Event payload and renderer boundary', 'fog-color-event', 'ICOIIRIRRICCHHCCHRIHCHIROCOOHO', '(FFF)V', [2, 7, 12, 15],
        'The color setter only writes event red, green and blue fields. It contains no renderer call or cancellation, so rendering those colors requires an unproven downstream consumer.', source_lines=[77, 81])
    add('range-payload-setter', 'Event payload and renderer boundary', 'fog-range-event', 'RRHICHRIRRRCORIIIOICHIOIROCCRO', '(FF)V', [2, 7, 10],
        'The combined-range setter only writes its two event float fields. It contains no renderer call or cancellation; application of the resulting start/end remains outside the proven path.', source_lines=[119, 122])
    add('legacy-renderer-call', 'Event payload and renderer boundary', 'fog-legacy-event', 'CICIOCIOOCROCIORCRHOHHRRIOOHHI', '(F)V', [11, 36, 40, 48, 52, 60, 65, 68, 72, 79],
        'START calls rendererState.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(F)V at 40; END calls HRIIORRRCCIIHRRIOHOHHIHROCIOHI(F)V at 52. DENSITY calls CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(F)V at 72 only for MC_VERSION<=7. Every normally completing branch then calls setCancelled(true) at 79. The receiver comes from the static provider getter.', source_lines=[161, 176])
    add('legacy-operation-map', 'Event payload and renderer boundary', 'fog-event-switch', '<clinit>', '()V', [12, 18, 27, 33, 42, 48],
        'The legacy event setter uses its own operation switch map START=1, END=2, DENSITY=3. This differs from the Fog module handler map and establishes the bridge call identities.', source_owner=E, source_lines=[161, 176])
    add('renderer-provider-setter', 'Event payload and renderer boundary', 'bridge-provider', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + BRIDGE + ';)V', [0, 1, 4],
        'The setter stores its sole renderer-state argument in private static field OOCICCRCRHCIHCCOHCOCHOIIHRICOH. No incoming member reference to this exact setter exists in any scanned original main-JAR constant pool.', source_lines=[266, 269])
    add('renderer-provider-getter', 'Event payload and renderer boundary', 'bridge-provider', 'ROHRCOCIOHCROOHCICRRCRHIHHOIOI', '()L' + BRIDGE + ';', [0, 3],
        'The getter returns the cached renderer-state field without constructing, validating or adapting it. Its concrete implementation and installation argument remain unknown.', source_lines=[272, 274])

    add('base-handle', 'Listener apply/remove lifecycle', 'module-base', 'handle', '(Ljava/lang/Class;Ljava/util/function/Consumer;)V', [3, 5],
        'The inherited handle overload supplies priority 100 and delegates to the three-argument registration helper.', source_lines=[225, 227])
    add('base-register', 'Listener apply/remove lifecycle', 'module-base', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(Ljava/lang/Class;Ljava/util/function/Consumer;I)V', [1, 4, 9, 18],
        'The helper resolves the regular listener-support key and passes the same event class, Consumer and priority to that support object. Module-base BootstrapMethods entry 13 binds the support factory.', source_lines=[235, 238])
    add('listener-factory', 'Listener apply/remove lifecycle', 'listener-api', 'IOIOHCRCIHRCICHOCOCHHHHCOHCCCC', '()L' + SUPPORT + ';', [0, 4, 7],
        'The default listener-support factory allocates the exact implementation disassembled in listener-lifecycle.javap.txt.', source_lines=[41, 43])
    add('support-store-binding', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(Ljava/lang/Class;Ljava/util/function/Consumer;I)V', [11, 14, 21, 24, 33],
        'The support stores a priority/Consumer pair in its class-keyed map, then immediately registers it only if its cached active flag is true. Merely calling handle during construction does not prove active event-bus registration.', source_lines=[151, 156])
    add('toggle-transition', 'Listener apply/remove lifecycle', 'toggle-api', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + MODULE + ';Z)V', [319, 321, 326, 347, 372, 378, 385],
        'After the transition gate, toggle state is updated at 326; if regular listener support exists it is notified at 372. Only afterward does the module call updateEnabled at 378 and its enabled-change hook at 385. Earlier context/parent gates can prevent or alter this transition.', source_lines=[41, 88])
    add('listener-request', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + MODULE + ';ZZ)V', [5, 46, 71, 104],
        'Unchanged requested state returns. A changed request is stored, any alternate support is cleared, and effective listener state is recomputed at 104.', source_lines=[46, 60])
    add('listener-active-transition', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + ALTERNATE + ';ZL' + CHILDREN + ';L' + PARENT + ';)V', [5, 10, 23, 29, 32, 37, 42, 50, 58, 64, 73, 80],
        'Active = requested && (alternate absent or alternate gate true) && parent-listener-active gate. An unchanged active flag skips apply/remove. A changed flag is stored at 64, followed by apply at 73 or remove at 80; child propagation follows.', source_lines=[67, 87])
    add('listener-parent-gate', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(L' + PARENT + ';)Z', [1, 4, 7, 15, 25, 46, 51, 56],
        'No parent support means true. Otherwise use the parent regular listener active state, recursively checking its parent if regular listener support is absent.', source_lines=[90, 101])
    add('listener-apply', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'RIRHHOCHICIOROCRROOOHROROOHOIC', '()V', [15, 49, 71, 83, 86],
        'Apply iterates stored bindings and passes the stored Class, Consumer and priority to the event bus add API at 86. Other apply callbacks are separate from proof of event execution.', source_lines=[119, 130])
    add('listener-remove', 'Listener apply/remove lifecycle', 'listener-lifecycle', 'OIOHHCOCCIIHCCCOIOIIRCRHICCHCO', '()V', [15, 49, 67, 78],
        'Remove iterates the same stored bindings and sends their Class/Consumer to the event bus removal API at 78. This proves callback removal logic; it does not prove renderer-state restoration.', source_lines=[132, 140])
    add('module-enabled-cache', 'Listener apply/remove lifecycle', 'module-base', 'updateEnabled', '()V', [21, 31, 55, 73, 83, 107, 134, 144, 147, 151],
        'updateEnabled computes a separate enabled cache from parent, context restrictions, optional override and the default support result. It must not be treated as synonymous with regular listener teardown.', source_lines=[114, 137])
    add('module-enabled-followup', 'Listener apply/remove lifecycle', 'module-base', 'ROOCIHRRHRCOOICICCHRRRIIRCRHCH', '()V', [4, 7, 14, 17, 22],
        'The private follow-up only reaches the optional alternate-support action when regular listener support is absent. The toggle/support active-state route above is the demonstrated normal callback teardown route.', source_lines=[139, 143])

    add('event-bus-add-wrapper', 'Event bus mutation boundary', 'event-bus', 'OOCOIOIHCHOOHHROIHHRIRHIOCCOHO', '(Ljava/lang/Class;Ljava/util/function/Consumer;I)V', [4, 7, 14, 22, 29, 36, 48],
        'The add API delegates to its private mutation body while the current thread holds the reentrant lock, acquiring and releasing that lock when needed. Listener apply passes its stored class, Consumer and priority to this API.', source_lines=[57, 69])
    add('event-bus-add-body', 'Event bus mutation boundary', 'event-bus', 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', '(Ljava/lang/Class;Ljava/util/function/Consumer;I)V', [4, 7, 15, 19, 22, 25, 31, 52, 62, 67],
        'A nonzero dispatch-depth counter defers addition by creating a mutation record with register=true and the same class/Consumer/priority, then queues it at 22 and returns. Otherwise the class-keyed callback map is updated through compute at 67. This body does not dispatch a Fog event.', source_lines=[71, 89])
    add('event-bus-remove-wrapper', 'Event bus mutation boundary', 'event-bus', 'CRRRHIIOROHIIOHRHHHRHOHIHCROHC', '(Ljava/lang/Class;Ljava/util/function/Consumer;)V', [4, 7, 13, 21, 27, 34, 45],
        'The removal API uses the same lock discipline and delegates to the private remove body. Listener removal supplies the stored Class/Consumer pair to this API.', source_lines=[91, 103])
    add('event-bus-remove-body', 'Event bus mutation boundary', 'event-bus', 'CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC', '(Ljava/lang/Class;Ljava/util/function/Consumer;)V', [4, 7, 15, 18, 19, 22, 25, 32, 37, 42, 47],
        'A nonzero dispatch-depth counter defers removal with register=false and priority=0. Otherwise computeIfPresent at 37 applies the Consumer-filtering helper; a null resulting callback array reaches the class cleanup call at 47.', source_lines=[105, 124])
    callback = 'com/moonsworth/lunar/client/OOOIOHCCCRHHIIRHHIORRIOIRORICO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO'
    add('event-bus-remove-identity', 'Event bus mutation boundary', 'event-bus', 'CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', '(Ljava/util/function/Consumer;Ljava/lang/Class;[L' + callback + ';)[L' + callback + ';', [35, 39, 45, 58, 63, 66, 67, 73, 81],
        'The remove compute helper drops entries whose stored Consumer is the exact same reference as the supplied Consumer (if_acmpeq at 39). It returns null when no entries remain and otherwise returns the retained array. Event-bus BootstrapMethods entry 3 binds this helper to the remove body.', source_lines=[110, 120])

    # Bounded comparison callers: read the exact original methods identified in the existing index.
    boundary = json.loads((OUT / 'boundary-queries.json').read_text())
    other_calls = boundary['queries']['fog_event_member_calls_outside_event_family']
    other_owners = sorted({row['source_class'] for row in other_calls if not row['source_class'].startswith(F)})
    other_labels = ['fog-other-render-support', 'fog-other-visual-module', 'fog-other-replay-support']
    for owner, label in zip(other_owners, other_labels):
        groups = {}
        for row in other_calls:
            if row['source_class'] == owner:
                groups.setdefault((row['source_method'], row['source_descriptor']), []).append(int(row['offset']))
        for position, ((name, descriptor), offsets) in enumerate(groups.items(), 1):
            add(label + '-' + str(position), 'Bounded other callers', label, name, descriptor, sorted(offsets),
                {'fog-other-render-support': 'This method receives an existing fog event, reads its kind at 2 and stores that kind at 5; it does not construct the event.',
                 'fog-other-visual-module': 'This other visual-module method receives an existing color event and calls its RGB setter at 62/92; it is a consumer/mutator, not a demonstrated event producer.',
                 'fog-other-replay-support': 'This replay-support method receives an existing color event, reads kind/double at 40/50 and mutates RGB at 80; it is not a demonstrated event producer.'}[label])

    cp = json.loads((OUT / 'original-cp-scan.json').read_text())
    provider = json.loads((OUT / 'provider-original-scan.json').read_text())
    expected_hash = '6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441'
    assert cp['jar_sha256'] == provider['jar_sha256'] == sha(ROOT / 'lunar-original.jar') == expected_hash
    assert cp['class_entries_scanned'] == provider['class_entries_scanned'] == 17432
    assert not cp['failures'] and not provider['parse_failures']
    assert not provider['classes_index_hash_comparison']['differences'] and not provider['classes_index_hash_comparison']['index_only']
    assert not provider['renderer_setter_memberrefs'] and not provider['renderer_concrete_descendants']
    metrics = dict(boundary['measurements'])
    metrics.update(javap_commands=len(command_records), javap_nonzero_exits=0,
                   proven_method_records=len(facts), checked_bytecode_offsets=sum(len(f['selected_offsets']) for f in facts),
                   renderer_setter_original_memberrefs=len(provider['renderer_setter_memberrefs']),
                   renderer_concrete_descendants_identified=len(provider['renderer_concrete_descendants']),
                   original_classes_matching_index=provider['classes_index_hash_comparison']['compared'])
    save('method-evidence.json', {'facts': facts, 'bootstrap_evidence': {
        label: {'path': relative(OUT / (label + '.javap.txt')), 'text': text[text.index('BootstrapMethods:'):]} for label in ('fog', 'module-base', 'event-bus')
        for text in [(OUT / (label + '.javap.txt')).read_text(encoding='cp1251')]}})

    input_files = {ROOT / 'lunar-original.jar', JAVAP,
                   ROOT / 'fabric-mod/build/deobfuscation/bytecode/classes.csv',
                   ROOT / 'fabric-mod/build/deobfuscation/bytecode/inheritance.csv',
                   ROOT / 'fabric-mod/build/deobfuscation/bytecode/references.csv',
                   ROOT / 'fabric-mod/docs/generated/native-module-traces.csv',
                   ROOT / 'fabric-mod/docs/deobfuscation/README.md',
                   ROOT / 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md',
                   ROOT / 'fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md',
                   ROOT / 'decompiled/agent45-wave2/README.md'}
    input_files |= {ROOT / fact['source']['path'] for fact in facts}
    pins = {'jar_sha256': expected_hash, 'files': [], 'original_class_entries': {}}
    for path in sorted(input_files, key=str):
        pins['files'].append({'path': relative(path) if path.is_relative_to(ROOT) else str(path),
                              'bytes': path.stat().st_size, 'sha256': sha(path)})
    with zipfile.ZipFile(ROOT / 'lunar-original.jar') as jar:
        for owner in sorted(set(owners.values()) | {BRIDGE + '$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC', BRIDGE + '$OOCOIOIHCHOOHHROIHHRIRHIOCCOHO'}):
            entry = owner + '.class'
            pins['original_class_entries'][entry] = hashlib.sha256(jar.read(entry)).hexdigest()
    save('input-pins.json', pins)
    javap_version = subprocess.run([str(JAVAP), '-version'], capture_output=True, text=True)
    assert javap_version.returncode == 0
    save('toolchain.json', {'python': sys.version, 'python_executable': sys.executable,
                           'javap': str(JAVAP), 'javap_version': javap_version.stdout.strip() or javap_version.stderr.strip(),
                           'javap_dump_encoding': 'cp1251 (raw bytes preserved; localized date header)',
                           'dump_line_convention': '1-based physical LF-delimited lines; trailing CR bytes ignored, raw files unchanged',
                           'compiler_invoked': False, 'target_classes_loaded_or_executed': False})

    unknowns = [
        {'id': 'weather-renderer-input', 'gap': 'No original direct consumer of either Weather helper or registry getter is identified; the float argument producer and actual weather/rain/thunder application route remain unproven.'},
        {'id': 'fog-event-production', 'gap': 'No member reference constructs any of the three concrete Fog events in the main JAR; hook owner, input kind/double/start/end/density provenance and dispatch site remain unproven.'},
        {'id': 'renderer-installation', 'gap': 'The renderer-state setter has no original member reference and no concrete interface descendant is identified in the scanned declaration graph. The incoming object, installation path and actual renderer implementation are unknown.'},
        {'id': 'post-event-application', 'gap': 'Color/range setters only mutate payload fields. The downstream reader and final renderer application, callback ordering/precedence, cancellation handling and restoration across disable/world changes remain unproven.'},
        {'id': 'runtime-activation', 'gap': 'Static constructor bindings and listener add/remove logic do not establish that any toggle transition, event dispatch or renderer call actually occurs in the target runtime.'},
    ]
    next_action = ('Locate a repository-supplied version-specific bridge/transformation input, if available, using the exact renderer setter/field, Weather helper descriptors and Fog event constructor descriptors in this result. Trace its original static bytecode from object allocation/installation and event construction/dispatch to payload reads. If those inputs are absent, retain this blocker; do not replace the missing route with guessed Fabric behavior or execute the client.')
    caveats = [
        'Only the repository main JAR and pinned local navigation sources/indexes were examined; no network, client/native execution, nested agents, dependency installation, commits or pushes.',
        'MC_VERSION values 7/25/26 are internal integer comparisons; no mapping to named Minecraft releases is asserted.',
        'Source line ranges refer to the current CFR-readable files. Original LineNumberTable values differ and are not interchangeable with those source lines or bytecode offsets.',
        'Dump citations count physical LF-delimited lines. Some original javap switch rows contain CRCRLF; raw evidence is preserved and extra CR bytes are ignored for parsing, not counted as extra lines.',
        'The >29 start conversion is proved through its exact utility-call arguments and subsequent multiplication; the utility implementation and any external renderer consumption remain outside this bounded trace.',
        'Negative constant-pool evidence excludes exact symbolic references within the scanned JAR only. Reflection, native injection, external version jars, generated classes and transformed runtime bytecode are not ruled out.',
        'Zero concrete descendants means zero identified through declared in-JAR superclass/interface edges; it does not rule out an external superclass, external implementation or generated proxy.',
        'Class hash concordance pins the instruction/hierarchy index inputs to the original JAR; it does not independently certify the indexer. Selected behavior is checked against original javap dumps.',
        'No historical whole-workspace hash baseline was available. All task writes use the owned directory; concurrent dirty workspace changes are neither attributed nor reverted.',
        'No source recovery, compilation, native behavior change, Fabric mapping, renderer restoration or whole-client readiness is claimed.',
        'The first boundary-query script attempt used an incorrect CSV column (class instead of source_class) and failed; the corrected run supplied boundary-queries.json. A preliminary supplemental scanner count included control classes; the corrected descendant-only filter produced the saved final zero. Neither preliminary result is used as proof.',
    ]
    result = {'task': 24, 'topic': 'weather-fog-flow', 'status': 'NEW_STATIC_BOUNDARIES_PROVEN_PROVIDER_ROUTE_STILL_BLOCKED',
              'new_proof_obtained': True, 'provider_route_resolved': False, 'runtime_activation_proven': False,
              'owned_directory': relative(OUT), 'input_jar_sha256': expected_hash,
              'summary': 'Proved local Weather gates, versioned Fog callback arguments/mutations and toggle-to-listener apply/remove logic; bounded the unresolved provider/event-producer route with original constant-pool/type-header evidence.',
              'confidence': {'local_methods': 'high', 'bounded_negative_evidence': 'high within exact stated scan scope', 'runtime_provider_argument_route': 'unproven'},
              'measurements': metrics, 'boundaries': facts,
              'renderer_provider_original_scan': relative(OUT / 'provider-original-scan.json'),
              'original_constant_pool_scan': relative(OUT / 'original-cp-scan.json'),
              'bounded_index_queries': relative(OUT / 'boundary-queries.json'),
              'input_hashes': relative(OUT / 'input-pins.json'),
              'commands_actually_run': {'exact_original_javap_argv_and_results': command_records,
                                       'final_evidence_scripts': ['py -3 decompiled/agent45-wave2/24-weather-fog-flow/collect_boundaries.py',
                                                                  'py -3 -B decompiled/agent45-wave2/24-weather-fog-flow/verify_provider_boundary.py',
                                                                  'py -3 -B decompiled/agent45-wave2/24-weather-fog-flow/finalize_report.py'],
                                       'scope': 'Primary evidence-producing commands; read/search/navigation calls are not presented as a complete shell transcript.'},
              'remaining_unknowns': unknowns, 'next_action': next_action, 'caveats': caveats,
              'guide_comparison': [{'path': 'fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md', 'lines': [38, 38],
                                    'finding': 'The existing guide groups density and optional colors under the fog-off guard. Original bytecode narrows that guard to density handlers; the color path uses its own kind/toggle selector. Local conversion/argument and listener teardown boundaries are now offset-backed; Fabric event mapping remains unresolved.'},
                                   {'path': 'fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md', 'lines': [12, 58],
                                    'finding': 'Weather was described as an option contract. This work adds exact original helper branch/gate proof but finds no direct renderer consumer, so it does not promote runtime weather behavior.'}],
              'verification': {'original_jar_hash_matches': True, 'all_17432_classes_match_index_hashes': True,
                               'all_javap_commands_exit_zero': True, 'all_selected_descriptors_found': True,
                               'all_selected_offsets_exist': True, 'all_referenced_source_files_exist': True,
                               'scope_is_static_only': True}}

    groups = list(dict.fromkeys(fact['group'] for fact in facts))
    report = ['# Task 24 — Weather/Fog static flow boundaries', '',
              '**Status: NEW_STATIC_BOUNDARIES_PROVEN_PROVIDER_ROUTE_STILL_BLOCKED.**', '',
              result['summary'], '',
              'New proof was obtained. The renderer-provider argument route is still unresolved, and runtime activation is not established.', '',
              '## Scope and evidence standard', '',
              'All task artifacts are under `decompiled/agent45-wave2/24-weather-fog-flow/`. Original `lunar-original.jar` bytecode is authoritative; existing indexes and CFR sources provide navigation and corroboration. No shared source, native code or Fabric behavior was changed by this task.', '',
              f'Original JAR SHA-256: `{expected_hash}`. `input-pins.json` pins every supporting source/index/guide and the selected original class entries. `toolchain.json` records the actual disassembler/Python versions; no target class or native library was executed.', '',
              '## Difference from existing guides', '',
              '`fabric-mod/docs/deobfuscation/REMAINING-MODULE-FLOWS.md:38` groups density and optional colors under the external fog-off guard. The original color handler and selector have no such check; only the density handlers use it. Colors are gated by event kind and their paired color toggle, with callback eligibility controlled separately by listener lifecycle.', '',
              '`fabric-mod/docs/deobfuscation/RESTORED-MODULE-BATCH-02.md:12,45–58` labels Weather option-contract coverage. This work adds exact helper branch/gate proof and bounded negative consumer evidence. It does not establish a weather renderer hook. The previously mentioned visual-effects report was not located and is not treated as evidence.', '',
              '## Measurements', '',
              '| Check | Result |', '| --- | --- |',
              f'| Original class entries / parse failures | {cp["class_entries_scanned"]:,} / 0 |',
              '| Original class hashes concordant with classes.csv | 17,432 / 17,432; no missing or extra indexed entries |',
              f'| Original javap commands / nonzero exits | {len(command_records)} / 0 |',
              f'| Exact method records / checked offsets | {len(facts)} / {metrics["checked_bytecode_offsets"]} |',
              '| Existing instruction reference rows queried | 1,139,661 |',
              '| Weather helper calls / exact registry getter calls | 0 / 0 |',
              '| Concrete Fog-event constructor references | 0 in both original CP scan and instruction query |',
              '| Renderer setter original CP member references | 0 |',
              '| Renderer interface descendants identified | 2 subinterfaces; 0 concrete descendants |',
              '| Other event-family invoke operands outside that family | 34; includes Fog itself and synthetic switch-map use |', '',
              'Counts of references, declarations or callbacks are not counts of runtime activations. `boundary-queries.json`, `original-cp-scan.json` and `provider-original-scan.json` retain exact rows, scopes and hashes.', '',
              '## Proven local methods', '',
              'All descriptors below are expanded JVM descriptors. Offsets are within the named method. Dump citations use 1-based physical LF-delimited lines, ignoring trailing CR bytes. Source ranges are current CFR source lines; they differ from the original LineNumberTable. Method instructions, switch targets and callback bootstrap evidence are retained in `method-evidence.json`.', '']
    for group in groups:
        report += ['### ' + group, '']
        for fact in [x for x in facts if x['group'] == group]:
            method = fact['method']
            source = fact['source']
            report += ['**' + fact['id'] + '** — ' + fact['finding'], '',
                       '- Owner: `' + method['owner'] + '`',
                       '- Method: `' + method['name'] + method['descriptor'] + '`',
                       '- Bytecode offsets: `' + ', '.join(map(str, fact['selected_offsets'])) + '`; evidence `' + Path(method['dump']).name + ':' + str(method['dump_lines'][0]) + '–' + str(method['dump_lines'][1]) + '`.',
                       '- Supporting source: `' + source['path'] + (':' + '–'.join(map(str, source['lines'])) if source['lines'] else ' (matching method; bytecode evidence above is authoritative)') + '`.', '']
    report += ['## Provider and producer limits', '',
               'The proven legacy path is: Fog handler → legacy event setter(float) → cached provider getter → renderer-state interface(float). The provider setter simply stores its incoming object, and the getter simply reads it. That establishes the local receiver handoff, not where the incoming object originated.', '',
               'The original supplemental scan finds no member reference to the exact renderer setter and only one constant-pool field reference to its cached renderer field, in the provider class itself. The saved provider dump contains only its setter/getter field access instructions. The scanned declaration graph reaches only two renderer subinterfaces, both access=0x0601 (public/interface/abstract); no concrete descendant is identified.', '',
               'The original initial scan finds the registry constructor as Weather’s sole external member reference. Neither Weather helper nor registry getter has a call operand in the instruction index. No scanned original member reference constructs the three concrete Fog-event classes. These are exact symbolic-scope negatives; externally injected or transformed code is not excluded.', '',
               'The bounded other callers receive already-created events: registry-side render support stores their kind, another visual module mutates RGB, and replay support checks kind/interpolation input before mutating RGB. None closes the producer/provider gap. Their original methods are saved and described above.', '',
               '## Listener removal is a separate boundary', '',
               'Constructor callback binding, active callback registration, module enabled cache, payload mutation and renderer application are distinct. A transition into active listener support adds the stored callback; a transition out removes that same Class/Consumer pair. `updateEnabled()` alone is not a demonstrated regular-listener removal call. No global fog/rain reset or renderer-state restoration follows merely from this proof.', '',
               'The event-bus method records above prove that add/remove paths can defer mutations while dispatch is active, and that removal filters by Consumer reference identity. They do not establish immediate removal during every in-flight callback or execution order between competing modules.', '',
               '## Exact remaining gaps', '']
    report += ['- **' + row['id'] + ':** ' + row['gap'] for row in unknowns]
    report += ['', '## Next action', '', next_action, '',
               '## Commands and reproducibility', '',
               '`commands.jsonl` contains every actual original-JAR javap argv, exit code and stdout/stderr file. It is an evidence-command log, not a complete transcript of navigation tools. The result embeds those same command records. All output paths below are owned by task 24.', '',
               'Primary successful evidence script invocations:', '', '```powershell',
               *result['commands_actually_run']['final_evidence_scripts'], '```', '',
               'The saved `inspect_flow.py` provides `initial`, `refs`, `support`, `extra` and `dump OWNER LABEL` modes used for extraction. Existing-index queries do not regenerate shared indexes. The last script checks the original JAR hash, class/index concordance, selected method descriptors/offsets, source paths and original disassembly exits before assembling these deliverables.', '',
               '## Caveats', '']
    report += ['- ' + caveat for caveat in caveats]
    expected_generated = {'REPORT.md', 'result.json', 'artifact-manifest.json'}
    owned_files = sorted({p.relative_to(OUT).as_posix() for p in OUT.rglob('*') if p.is_file()} | expected_generated)
    result['changed_files'] = [relative(OUT / name) for name in owned_files]
    result['changed_file_inventory_scope'] = 'All files in the task-owned, previously untracked work tree; includes the earlier interpreter cache, which is not proof evidence. No unrelated workspace changes are attributed.'
    report += ['', '## Exact task-owned file inventory', '',
               '`artifact-manifest.json` pins each file by byte count and SHA-256; it excludes only its own self-hash. The interpreter cache is inventory-only. Other dirty workspace files were not edited, reverted or inventoried as task changes.', '']
    report += ['- `' + relative(OUT / name) + '`' for name in owned_files]
    (OUT / 'REPORT.md').write_text('\n'.join(report) + '\n', encoding='utf-8')
    save('result.json', result)
    files = sorted(p for p in OUT.rglob('*') if p.is_file() and p.name != 'artifact-manifest.json')
    save('artifact-manifest.json', {'scope': relative(OUT), 'self_hash_excluded': True,
                                   'files': [{'path': relative(p), 'bytes': p.stat().st_size, 'sha256': sha(p)} for p in files]})
    # Read back the written deliverables; do not infer successful writes from source code.
    reread = json.loads((OUT / 'result.json').read_text(encoding='utf-8'))
    text = (OUT / 'REPORT.md').read_text(encoding='utf-8')
    assert reread['status'] in text and len(reread['boundaries']) == len(facts)
    assert set(reread['changed_files']) == {relative(p) for p in OUT.rglob('*') if p.is_file()}
    for fact in reread['boundaries']:
        method = fact['method']
        lines = dump_lines(ROOT / method['dump'])
        start, end = method['dump_lines']
        assert method['descriptor'] == lines[start].strip().removeprefix('descriptor: '), fact['id']
        for instruction in method['instructions']:
            raw = lines[instruction['dump_line'] - 1].strip()
            expected = str(instruction['offset']) + ': ' + instruction['opcode']
            assert re.sub(r'\s+', ' ', raw).startswith(expected), (fact['id'], instruction)
    manifest = json.loads((OUT / 'artifact-manifest.json').read_text(encoding='utf-8'))
    assert len(manifest['files']) + 1 == len(owned_files)
    for entry in manifest['files']:
        path = ROOT / entry['path']
        assert path.stat().st_size == entry['bytes'] and sha(path) == entry['sha256'], entry['path']
    print(json.dumps({'status': reread['status'], 'method_records': len(facts),
                      'checked_offsets': metrics['checked_bytecode_offsets'], 'owned_files': len(owned_files),
                      'report_bytes': (OUT / 'REPORT.md').stat().st_size,
                      'result_bytes': (OUT / 'result.json').stat().st_size, 'deliverables_read_back': True}, indent=2))


if __name__ == '__main__':
    main()
