# Portable indexed OBJ definitions and placement

`dev.renderhud.cosmetics.indexed` supplies immutable definitions and ordered placement operations for all **1,379 retained indexed OBJ entries**. The native worker can use the sparse profile below now. The package depends on the JDK and Gson only; it owns no game state, graphics resources, model decoding, camera, or texture animation.

**Evidence boundary:** `lunar-original.jar` implements an expanded definition schema requiring `cosmeticType`, `animated`, `name`, `bodyPart`, and `transformations`. The frozen flat keyed `hats.json` and `bodywear.json` contain sparse overrides instead. Their default expansion and procedural placement are recovered from the supplemental installed `offline/multiver/lunar.jar`. The API labels that behavior `SUPPLEMENTAL_SPARSE`; parity with missing main-JAR per-entry expanded definitions is **unestablished**. A missing `transformations` property does not establish an identity transform.

## Native integration

Read the retained indexes once and resolve by the catalog entry's `indexType`. The original manager searches hats before bodywear. All affected catalog entries resolve successfully; no fallback definition is necessary.

```java
import dev.renderhud.cosmetics.indexed.*;
import dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import dev.renderhud.cosmetics.indexed.IndexedPose.*;

var indexes = IndexedDefinitions.readRetained(hatsJson, bodywearJson);
var definition = indexes.find(entry.metadata().get("indexType").getAsString())
        .orElseThrow(() -> new IllegalArgumentException("Missing indexed definition"));

// Bounds of the selected original OBJ, in its original coordinate system.
// The recovered parser stores float positions; widen those floats for Bounds.
var bounds = new Bounds(minX, minY, minZ, maxX, maxY, maxZ);

// Supply evaluated source conditions and the actual active outfit settings.
var eligibility = new Eligibility(playerPresent, invisible, emoting,
        emoteAllowsCosmetics, visibleArmorInAttachmentSlot,
        showOverAttachmentArmor, fastRender);
var context = new Context(sourceVersionIndex, renderAsHat, eligibility,
        emoteBoneAvailable, nativePartAvailable, visiblyCrouching,
        hatHeightOffset, metadataScaleWithHelmet, globalHelmetScale,
        helmetCondition, chestplateCondition, skinLayerCondition);
var plan = IndexedPose.plan(definition, bounds, context);
if (!plan.eligible()) return;

// Start after the caller's entity/world transform, before the cosmetic attachment.
applyIndexed(localMatrix, plan.beforeAttachment());
switch (plan.attachment()) {
    case NATIVE_PART -> localMatrix.mul(posedNativePartMatrix(plan.bodyPart()));
    case EMOTE_BONE -> localMatrix.mul(emoteBoneMatrix(plan.emoteBone()));
    case NONE -> { }
}
applyIndexed(localMatrix, plan.local());
// Multiply localMatrix into the caller stack once, then emit the selected original OBJ.
```

The matrix functions in the example are adapter callbacks, not new package methods. The caller's outer stack must not already contain the selected head/body attachment. Native part matrices include the actual pose, pivots, and native scaling; use the already posed part. For an emote, the source prepends the supplied emote bone matrix to the local matrix. Bone names are `head`, `low_body`, `right_arm`, `left_arm`, `right_leg`, `left_leg`.

`sourceVersionIndex` is the original client's numeric version discriminator, **not** a Minecraft protocol number or minor version. The recovered rules use `<6`, `6..7`, and `>=8`; for a modern native adapter selecting this sparse profile, use a modern branch (`>=8`). Version zero is excluded from the old crouch translation. Choosing a version branch is explicit caller policy.

`renderAsHat` comes from the source category's rendering mode. In this corpus hats, bandannas, masks, and glasses use the HAT route; belts, backpacks, neckwear, and bodywear use BODYWEAR. This flag and `bodyPart` are independent. HATS forces HEAD; BODYWEAR permits an explicit `bodyPart` override. Every referenced BODYWEAR key in this catalog resolves to BODY, but the retained unused `catglasses` and `batglasses` definitions select HEAD. Do not infer attachment solely from a category string.

Keep using the catalog-selected texture and OBJ resource. `definition.defaultMesh()` and `defaultTexture()` expose constructor defaults under `lunar-jit:`; they do not replace explicit catalog resources under `lunar:`. In particular, entry **461** resolves the `bandanna` definition with **`redbandanna/redbandanna.obj`**. The coverage output records this alias.

### Applying operations

Operations are matrix **post-multiplications in list order**. OBJ coordinates already use model units; emit them directly, with no blanket division by 16. The native part implementation itself converts its pixel pivots as needed. `Rotate` carries radians and an explicit arithmetic form because the two source profiles differ.

```java
static void applyIndexed(org.joml.Matrix4f matrix, IndexedTransform transform) {
    for (var operation : transform.operations()) {
        if (operation instanceof IndexedTransform.Translate t) {
            matrix.translate(t.x(), t.y(), t.z());
        } else if (operation instanceof IndexedTransform.Scale s) {
            matrix.scale(s.x(), s.y(), s.z());
        } else if (operation instanceof IndexedTransform.Rotate r) {
            if (r.form() == IndexedTransform.RotationForm.AXIS_MATRIX) {
                switch (r.axis()) {
                    case X -> matrix.rotateX(r.radians());
                    case Y -> matrix.rotateY(r.radians());
                    case Z -> matrix.rotateZ(r.radians());
                }
            } else {
                var quaternion = new org.joml.Quaternionf();
                switch (r.axis()) {
                    case X -> quaternion.rotationX(r.radians());
                    case Y -> quaternion.rotationY(r.radians());
                    case Z -> quaternion.rotationZ(r.radians());
                }
                matrix.rotate(quaternion);
            }
        }
    }
}
```

Applying equivalent quaternions through the native `MatrixStack` is geometrically equivalent but can change float rounding relative to sparse JOML `rotateY/rotateZ`. The oracle uses the precise operation forms above. Recompute the normal matrix from the final local transform when drawing; nonuniform armor fitting changes normals. Mesh decoding/triangulation, UV orientation and atlas selection remain in the existing model and texture APIs.

## Sparse defaults and placement

| Field | Sparse default / source behavior |
| --- | --- |
| Family | Selected by the index file; supplied before `load` |
| Body part | HEAD for HATS, BODY otherwise; HATS getter forces HEAD even with a valid override |
| `showWithArmor` | `true` when absent |
| `compat` | Nullable opaque compatibility preset identifier |
| `scaleWithHelmet` | Nullable; catalog/outfit metadata override takes precedence, then index value, then geometry heuristic |
| `skinLayerFit` | Nullable pair of required floats `translateY` and `scale` |
| `heightOffsetRange` | HATS only, exactly two array elements become `Range.open`; rendering does not clamp |
| Unknown/ignored keys | Preserved by name in `unconsumedKeys`; bodywear's hat-only height range remains unconsumed |

Empty sparse definitions still receive procedural transforms. For an ordinary posed player the order is **native part → armor fit → optional hat height → skin fit → scale(-1,-1,1)**. Old nonzero versions below six add `(0,.2,0)` before the native part when visibly crouching. The native modern pose already owns modern crouching.

With an available emote bone the order is **bone → rotateZ(pi) → rotateY(pi) for HAT, or translate(0,-.35,0) otherwise → armor fit → height → skin fit → basis scale**. The bone is considered only while a player is emoting. Without a player, the source applies `rotateY(pi)` except for BACK geometry, then the basis scale; player fitting and height are skipped. Preview framing outside these local transforms remains caller-owned.

Helmet fitting is gated by the global helmet-scale setting and evaluated HELMET condition. A true resolved `scaleWithHelmet` performs `translate(0,-.25,0)`, uniform `scale(1.25)`, `translate(0,.25,0)`. A false value with bounds translates one-sided X/Z geometry by `1/16` and geometry above `maxY>.53125` down by `1/16`. With no explicit value the heuristic scales when bounds are absent, or when `minY<.46875` and both X and Z extents reach `-.21875` and `+.21875` inclusively.

For non-HEAD attachments, a Z center greater than `.015625` selects BACK. Otherwise geometry crossing strictly below `-.125` and above `+.125` selects AROUND; all other geometry selects FRONT. When CHESTPLATE applies, FRONT translates Z by `-.0625`, BACK by `+.0625`, and AROUND scales `(1.25,1,1.5)`. Bounds must precede the final basis flip.

Hat height uses `setting*.1f`, negated for source versions below six, versions eight and newer, or an available emote bone. A `skinLayerFit` applies `translate(0,translateY,0)` then uniform scale when SKIN_LAYER applies. Bandanna's retained values are `.04f` and `1.1f`.

### Eligibility and evaluated conditions

`eligibility()` rejects invisible players, disallowed emote attachment combinations, modern emotes that suppress cosmetics, and cosmetics hidden by visible armor. With visible armor, versions six and newer reject fast render; otherwise both definition `showWithArmor` and the active setting for the attachment slot must allow the cosmetic. No player bypasses these player checks. HEAD maps to head armor, BODY to chest, legs to leggings, and arms to no armor slot.

The caller computes `visibleArmorInAttachmentSlot` using the source's visible-armor semantics: occupied slot, excluding a chest elytra, excluding armor hidden through Apollo limbs or the armor-hiding module. It is not simply a nonempty equipment stack.

HELMET/CHESTPLATE conditions additionally require a player that passes the source `ijltsdbahhqjgn()` guard and the corresponding show-over-armor setting. Keep this evaluated guard explicit until the adapter maps that bridge query. SKIN_LAYER requires the complementary guard, no HELMET condition, `bridge$showHat`, the source skin-layer visibility query, and show-over-skin setting. The renderer also ORs an alternate path requiring the guard, `bridge$showHat`, a hat render state, show-over-skin, and `opshtpxxdrqcht` (visible, not emoting, no visible helmet, source skin-layer visibility). Pass the final evaluated boolean. This document preserves the exact query boundary instead of assigning an unverified friendly meaning to the obfuscated guard.

The opaque `compat` identifiers, including `headwear_full`, are available to the native outfit selector. This API does not invent their pairwise conflict rules. Outfit selection, resource readiness, global category visibility, distance/LOD, first-person suppression, and skin-layer clipping/occlusion geometry remain caller-owned.

## Main-JAR expanded profile

`OriginalIndexedDefinitions.constructed(...)` reflects the original string constructors: supplied name, HATS/HEAD or BODYWEAR/BODY, caller-supplied transforms, scale `1`, dynamic `false`, show-with-armor `false`. `decodeExpanded(...)` requires the original expanded fields. Absent `dynamic` and `showWithArmor` are false. The original serializer writes `indexType`, while its loader reads `cosmeticType`; the API preserves the loader's contract and rejects sparse objects.

The parser expands condition objects in declaration order: WORLD, GUI, PLAYER, FIRST_PERSON, THIRD_PERSON, HELMET, CHESTPLATE, LEGGINGS, BOOTS, SKIN_LAYER, NONE. Conditional objects take precedence over flat XYZ. Flat rotations read degrees and return X, Y, Z quaternion post-products with `(float)Math.toRadians(angle)` multiplied by each component. This differs from the legacy bridge's axis-angle call. A top-level `condition` field is not read by the manager parser. MIXED requires flat XYZ to enter the construction branch; child conditions are not checked again when applying the combined children. These quirks are exercised against main-JAR bytecode.

The primary render helper applies its selected attachment first, HAT alignment/height and optional display spin next, filtered expanded transforms in order, then definition scale for player rendering. Its old and modern bridge paths have different HAT quarter-turn, emote, and height-sign behavior. The supplemental sparse plan must not be mixed with that primary helper's extra turns. The portable main-JAR decoder exposes its static Matrix4f transform contract; it does not synthesize the unavailable per-model expanded arrays or claim full equivalence among bridge paths.

## Coverage and validation

| Catalog category | Entries | Retained family | Referenced attachment | Defaults/placement evidence |
| --- | ---: | --- | --- | --- |
| hat | 346 | HATS | HEAD | Supplemental sparse |
| bandanna | 456 | HATS | HEAD | Supplemental sparse |
| mask | 255 | HATS | HEAD | Supplemental sparse |
| glasses | 32 | HATS | HEAD | Supplemental sparse |
| belts | 35 | BODYWEAR | BODY | Supplemental sparse |
| backpack | 106 | BODYWEAR | BODY | Supplemental sparse |
| neckwear | 54 | BODYWEAR | BODY | Supplemental sparse |
| bodywear | 95 | BODYWEAR | BODY | Supplemental sparse |
| Total | **1,379** | 269 referenced family/key pairs | 270 OBJ resources | Primary per-entry expansion unestablished |

All 274 definitions in both retained indexes are compared with isolated supplemental constructor/load bytecode, including unused definitions. Corpus checks resolve every affected catalog entry, read all selected OBJ bounds, verify their hashes and index hashes against the frozen catalog, and recheck the frozen catalog and manifest hashes. The bytecode oracle compares fit thresholds and full render matrix ordering against actual selected bytecode; caller state and dependency queries use isolated fixtures. Main-JAR parser/matrix comparisons cover 640 generated conditional, flat, and mixed inputs. No game/client bootstrap occurs.

Run the owned check from the repository root, with no Gradle invocation:

```powershell
& fabric-mod/src/test/java/dev/renderhud/cosmetics/indexed/run-checks.ps1 -Oracle
```

Final isolated verification passed **11,320 corpus/resource assertions** and **568,205 bytecode assertions**. The bytecode run compared all **274 sparse definitions**, **10,566 procedural transform samples**, **7,680 eligibility cases**, and **640 main-JAR parser cases**. The runner compiled the latest main and test sources together, including `Rotate.form()` and `RotationForm`; a separate compilation of the public implementation with only JDK 21 and Gson also passed.

Outputs: `fabric-mod/build/indexed-check/coverage.json` contains all 1,379 rows, chosen meshes, attachments, ignored keys, fit regions, and evidence profile. `bytecode-evidence.json` records whole-JAR and selected-class SHA-256 values and exact assertion/sample counts. Frozen catalog, manifest, index, and selected OBJ hashes passed the corpus checks.

**Stable-source handoff:** indexed implementation and test Java changes are complete and frozen pending root release. The native worker can use this contract for the supplemental sparse profile. Root can recompile main and test sources from the same snapshot; the earlier `Rotate.form()` / `RotationForm` mismatch does not require an API revert. Native integration, the candidate build, and actual game acceptance remain with their owners. No Gradle invocation, native drawing, or game launch is part of this isolated validation.

## Source provenance

Primary authority is `lunar-original.jar`, SHA-256 `6192443e90b113a02cf23a7f9fb4c8b289d9bc28cd607181a6a3a87ceb84e441`. Its indexed base is `com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC`; transform interface and subclasses are under `client/util/RIHOOHIRHCIOROHICIIRRRHOICHOCC`. The manager parser is `client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RRHICHRIRRRCORIIIOICHIOIROCCRO.HHOROIOROHOCRHCRCCCHORRCIORIRI`.

Supplemental sparse authority is `C:/Users/PC/.lunarclient/offline/multiver/lunar.jar`, SHA-256 `adf8d81093bad4fd53dd34e9362cf6185d1a98dfce79950d5e6de3a0d57720b0`. Base/load is `client/zbyormkebtwscz/bqbbetggbvfrnq`; fit helper is `axrnkbodlkzecz/ncnmzdlhdtqtjv/nxslkkrddnmfwi`; renderer is sibling `fzlcjuqppsdfjn`; hat subclass is `client/ssmpdelqclmntm/ygkraympifupqu/ihqepwskouehfl/zateqjmzjxlitn`. The manager's flat-key loading is in `client/fezrnkshcocqyz/ptqluowbnpxkso/jmkmslxjuxulpd`.

The retained indexes are cataloged from `lunar-textures`. Their bytes, catalog, assets, manifest, and cosmetic defaults remain frozen. All recovery implementation and validation live under the new indexed namespace; native render/model/cloth/shared/rigid files remain outside this change.
