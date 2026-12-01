# Resource loading and dynamic textures

Static map from the supplied readable CFR output and original JAR, whose
SHA-256 is `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`.
The JAR contains binary classes and assets, not original Lunar Java source.
Source-derived call paths below are therefore descriptive evidence; a lookup
does not by itself prove resource presence, successful loading, or runtime use.

## Identifier and texture-manager bridges

`HHHIHHHCCHIORIOORIHOICHOORCOOR` maps directly to Minecraft `ResourceLocation`
in older mappings and `Identifier` from mapping version 35. Its bridge exposes
namespace/domain and path, with factories for namespace/path and combined strings.
The texture-manager bridge exposes `loadTexture`, `deleteTexture`, and
`getDynamicTextureLocation(name, texture)`. The runtime `name` passed to the last
method is not necessarily a bundled asset path.

## Fonts

Five font resource locations are registered: `fonts/roboto-bold.ttf`,
`fonts/roboto-medium.ttf`, `fonts/roboto-light.ttf`,
`fonts/raleway-extrabold.ttf`, and `fonts/raleway-light.ttf`. The registration
class builds font consumers at several sizes and returns them as a set. A font
consumer reads from the default pack if the resource manager is unavailable;
otherwise it queries the manager and reads the returned stream. On a missing
resource or load failure it falls back to Arial. It rasterizes glyphs into a
`1048x1048` `BufferedImage`, converts that to a texture, and uploads it through
the texture-manager bridge.

The JAR contains 14 font files, including nine Roboto variants not among those
five registration locations. Their presence alone does not establish that this
registration class consumes them.

## Static images

The literal image-constructor scan found 185 references and 142 distinct paths;
the extracted `assets/lunar` tree contains 842 files. These are inventory counts,
not a complete consumer graph. Observed groups include:

- Client UI icons under `icons/**`, including cosmetics, menus, controls,
  notifications, and profiles.
- Feature icons constructed as `icons/features/{feature-id}-{variant}.png`;
  the feature lookup also checks through the resource manager.
- Resource-pack preview images, read from a selected or default pack.
- The system-tray logo `logo/logo-64x64.png`, decoded with `ImageIO`.
- Specialized identifiers for mob, Bedwars, SkyBlock dungeon-map, feature, and
  animated-logo resources. A constructed identifier is not proof that its path
  exists in the JAR.

Common image utilities decode file or stream input to `BufferedImage`, with
explicit WebP handling. Resource-manager reads are a separate route. A call-site
reference does not establish which route supplies a particular rendered image.

## Dynamic textures

| Consumer | Observed name/lifecycle |
| --- | --- |
| UUID heads and wrapped bodies | `lunar:download/heads/{uuid}.png` and `lunar:download/wrapped/{uuid}.png`; remote face/body images have bundled Steve fallbacks, locations are cached by UUID, and removed textures are deleted. |
| Resource-pack image previews | Dynamic name derived from the resource path; preview `destroy()` deletes the texture. |
| Server icon | Base64 data is decoded and registered as `server-icon-thumbnail`; texture deletion follows relevant server-state changes. |
| Pack thumbnails | Default uses `default-pack-display-thumbnail`; selected pack uses `pack-display-thumbnail`, falling back to the default when no image is available. |

Other callers pass names such as `background` or path-derived names to
`getDynamicTextureLocation`. Treat those as registration names, not bundled paths.

### Crosshair generated-texture arguments

Original bytecode binds separate base and outline bitmap suppliers to the same
helper type. The base supplier runs in its caller; the outline path submits a
worker, then forwards its update Runnable to `bridge$submit`. The helper converts
its exact `image` field through the texture factory and passes that texture and
its stored `lunar:custom_crosshair_...` identifier to `bridge$loadTexture`.
Its `loaded` flag is not upload-success evidence: the returned Boolean is popped
before `loaded=true` is stored. The outline's 500 ms reload promotion is a
poll-driven condition, not a universal first-load delay. Cleanup suppresses an
update only while the helper's building flag remains false; it does not cancel
the worker or prove safe ordering across a subsequent generation.

The coordinator independently rehashed eight original class entries, sources
and captures and reproduced 113 static evidence checks. Exact descriptors,
offsets, bootstrap handles and remaining provider/runtime boundaries are in the
[Task 16 report](../../../decompiled/agent45-wave2/16-crosshair-flow/REPORT.md).

## Unresolved lookup

A particle subsystem constructs `lunar:particles/textures/default_particles.webp`,
but no matching entry was found in the original JAR listing. The source supports
an attempted lookup only; successful loading and bundled presence are unproven.

## Source map

- Identifier bridge: `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR.java`.
- Texture-manager bridge: `decompiled/render-complete/raw/com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/OHICCRROROHOORIOHHOIHIHHIRCOHC/OICHIRCRICRRCCOCCIRIIOCOOHOHCR.java`.
- Font registrations: `decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.java`.
- Font consumer/atlas: `decompiled/render-complete/raw/com/moonsworth/lunar/client/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- Feature icon lookup: `decompiled/render-complete/raw/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- Tray logo: `decompiled/render-complete/raw/com/moonsworth/lunar/client/util/CHHOCHRCRRORIOIHOOCCCHIHRIHROC.java`.
- Image decoding: `decompiled/render-complete/raw/com/moonsworth/lunar/client/util/RCIHRICOHHRRCHICIICHOHCCIROROH.java`.
- UUID image cache: `decompiled/render-complete/raw/com/moonsworth/lunar/client/util/ROOHICICCOOOCHOHCCRCCIRHCHOHCI.java`.
- Resource-pack preview: `decompiled/render-complete/raw/com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC.java`.
- Server icon: `decompiled/render-complete/raw/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/IOHORHROICOIIHOCIHCRCCIOHHIHRH/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
- Pack thumbnails: `decompiled/render-complete/raw/com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/RCOROIRCCIOOIOHIOICHOHIHCRIRRO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java`.
