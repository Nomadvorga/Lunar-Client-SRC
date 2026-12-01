# Verified Lunar source entry point — frozen 598-class launch baseline

Start with [source-index.md](source-index.md) to browse the materialized Java files. [source-manifest.json](source-manifest.json) maps every source byte version, compiler input, original owner closure and qualification. [class-manifest.json](class-manifest.json) maps all 598 original class identities (286 ordinary, 312 adapted) to those sources and exact native evidence records.

Every Java file is stored once by SHA-256 under `sources/<sha256>/<OriginalOwner>.java`. These are actual source bytes, including separate namespace compiler-input bytes when they differ. Source versions of the same lexical owner remain in separate directories; do not combine or overlay them. This layout is for browsing and deliberate source selection, not an aggregate compiler sourcepath. Package declarations and original identity mappings remain unchanged.

The exact baseline is `cycle-index-v8/class-index.json` plus the seven positive contributions named by `coordinator-admissions-v9/admissions-008.json`. All concurrent v10 work and the four pending v9 proposals are excluded. Bundling adds **zero** recovered classes.

The sources cover all 598 selected identities. The 466 selected source versions comprise 463 versions with native complete-source proof and three historical individual-class-only versions. One complete historical version has only part of its proved emitted closure selected through that byte version. Its alternative historical anonymous-only source version remains incomplete. These facts are retained separately; identity coverage does not upgrade source-version completeness.

[proof-index.json](proof-index.json) supplies hash-pinned, repository-relative native proof references. Large immutable archives are reused in place. Earlier loose-path aliases can be resolved through the pinned v8 `evidence-map.json` and `legacy-path-map.json`; the original alias is not asserted to remain on disk. Read the exact native class record for compile receipts, strict report pointers, stage archives/member hashes, adapters, unavailable historical audits, timing qualifications and context drift. The v9 coordinator record supersedes its embedded historical “pending review” text only for the admitted class set.

Run the independent read-only source/metadata check from the repository root:

```powershell
node --max-old-space-size=512 decompiled/roundtrip-candidates/verified-source-bundle-v10/verify.cjs
```

The script checks the terminal inventory, exact identity selection/classification, materialized source hashes, native closure qualifications, actual compile source mappings, hash-pinned external proof dependencies, saved native class rows and full saved strict report endpoints for the 149 v8/v9 identities beyond the inherited 449 baseline. Earlier complete report coverage remains inherited from the pinned v8 proof readback records. It does not invoke the historical compiler, oracle, adapters, client or native code. See `evidence/independent-check.json` for the actual preseal result and `result.json` for delivery counts. `inventory.json` is written last and excludes only itself; its SHA is returned in the handoff.

This is a usable source/evidence bundle within this repository. It does not include a standalone dependency implementation closure or establish whole-client build/runtime readiness.
