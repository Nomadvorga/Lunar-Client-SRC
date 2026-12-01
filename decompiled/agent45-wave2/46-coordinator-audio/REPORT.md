# Audio resource and subtitle boundaries

Status: `STATIC_CAPTURE_COMPLETE` (coordinator-only, no admission proposal).

## Sound mappings resource

The original JAR contains `assets/lunar/sound_mod/sound_mappings.json` (29,683 bytes,
SHA-256 `435fbd4257cf01ac3e3648d729a47c0f97196b8ea3706cb850eccdc43225cb0c`).
The provider's static identifier is `lunar:sound_mod/sound_mappings.json`. Its two
lazy singleton accessors pass `true` for `modern` and `false` for `legacy`; the
resource loader obtains the resource through the bridge, reads its input stream,
parses JSON, and returns an empty provider when lookup returns null or an exception
is caught.

The archive resource contains both branches. Independent JSON traversal found:

| Branch | Name mappings | Top-level categories | Recursive category records | Maximum depth |
| --- | ---: | ---: | ---: | ---: |
| modern | 276 | 6 | 129 | 1 |
| legacy | 74 | 5 | 10 | 1 |

The provider stores identifier-to-name mappings and category records with a
dot-joined path, pretty name, zero-based top-level index, and nested child map.
This confirms the input asset and the provider's static data shape; it does not
prove that a live resource manager successfully installs or consumes the provider.

## Vineflower side-by-side check

The project-local Vineflower 1.12.0 regular JAR was used on an extracted input JAR
containing the provider owner and its nested class. It is pinned at
`decompiled/tools/vineflower/vineflower-1.12.0.jar`, 1,633,863 bytes,
SHA-256 `1dfcfe974395734fa467ce620661c7623d05ba83670de0529b1fbd63ff548b9d`.
The output is retained under `vineflower-output/`; the original CFR source remains
untouched. `vineflower-provider.receipt.json`, stdout/stderr, the extracted input
JAR and source output provide the exact command and hashes. This was decompilation
only, not compilation or runtime execution.

## Kill Sounds

The module ID is `KILL_SOUNDS`. Its constructor registers handlers for seven event
types, then creates one setting bundle per sound category. It maintains a watched
`<dataDir>/<current Minecraft profile>/killsounds` directory, enumerates only
`.mp3` and `.wav` files no larger than 1 MiB, and publishes the file-name list to
settings callbacks. The open-folder action is a separate UI bridge callback.

Playback is statically gated by the category being enabled (or an explicit force
flag), a second category predicate, and positive volume. It resolves the selected
file, converts the integer percentage to `volume / 100.0f`, and calls the sound
handler bridge with the URI and two `false` flags. Exceptions are caught and
reported as a failed playback result. Event delivery, native audio success and
runtime activation remain unproven.

## Audio Subtitles

The module ID is `AUDIO_SUBTITLES`. Enabling it resets the current list and warns
when vanilla's show-subtitles setting is disabled. The event-side setter stores the
subtitle list, count and three camera/orientation vectors; disable clears all of
them. The renderer uses three preview placeholders in editor mode, while live
entries require a non-null location. It subtracts and normalizes the camera vector,
uses two dot products for direction arrows, applies the MC-version sign adjustment,
and draws text with the configured colors/background/border settings.

The renderer refuses to display when vanilla subtitles are disabled, resetting its
placement, and otherwise accepts preview mode or a non-empty live list. These are
bytecode/source navigation boundaries; the native event producer, dispatch cadence,
and runtime rendering activation are not established.

## Inputs and provenance

The input JAR SHA-256 is
`6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441` and was
unchanged. Provider and nested class entries were extracted read-only and checked
with `javap -p -c -s`. No client, target class, native library, network endpoint or
private profile was accessed. The complete coordinator capture inventory is
`inventory.json` (23 files; 114,191 bytes before the inventory itself).

The three CFR source files, Apollo API stubs and their hashes are pinned in
`source-pins.json`; all command receipts and output hashes are retained beside this
report. No source or shared documentation was modified.
