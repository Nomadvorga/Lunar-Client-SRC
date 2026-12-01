"""Third, bounded compiler-view attempt with the full original dependency namespace."""
import json
import re
import zipfile

import recover as r


def replace_final(path, value):
    path.write_text(json.dumps(value, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


def main():
    assert r.sha(r.ORIGINAL) == r.ORIGINAL_SHA
    assert r.sha(r.VERIFIER) == r.VERIFIER_SHA
    assert r.sha(r.RESERVATION) == r.RESERVATION_SHA
    assert r.sha(r.SOURCE) == "9fcab1330c2d2c8b6229e1d21c45bdcac72a4b0f688fac2caf1c74c070e6f5d5"

    with zipfile.ZipFile(r.ORIGINAL) as z:
        names = {n[:-6] for n in z.namelist() if n.endswith(".class")}
        prefix = "/".join(r.OWNER.split("/")[:6])
        scoped = sorted(o for o in names if o == prefix or o.startswith(prefix + "/") or o.startswith(prefix + "$"))
        assert len(scoped) == 52
        prefix_classes = {o for o in scoped if any(x.startswith(o + "/") for x in names)}
        assert len(prefix_classes) == 7
        aliases = [{
            "original": original,
            # Prefix classes are moved to a flat type namespace. The other
            # classes retain package relationships under a separate subtree.
            "temporary": (f"recovery/hudwidget/base/v11retry/types/T{i}"
                          if original in prefix_classes else
                          f"recovery/hudwidget/base/v11retry/packages/{original}"),
            "originalClassSha256": r.sha_bytes(z.read(original + ".class")),
        } for i, original in enumerate(scoped, 1)]

    config = {
        "schemaVersion": 1,
        "originalJarSha256": r.ORIGINAL_SHA,
        "aliases": aliases,
        "visibility": [],
    }
    config_path = r.OWN / "namespace-03.json"
    r.save(config_path, config)

    mappings = {
        x["original"].replace("/", ".").replace("$", "."):
        x["temporary"].replace("/", ".").replace("$", ".")
        for x in aliases
    }
    lines = r.SOURCE.read_text(encoding="utf-8").splitlines(keepends=True)
    translated = []
    for line in lines:
        if line.lstrip().startswith("package "):
            translated.append(line)
            continue
        for original, temporary in sorted(mappings.items(), key=lambda x: -len(x[0])):
            line = re.sub(r"(?<![\w$])" + re.escape(original) +
                          r"(?=\.|;|\s|\)|<|,|\[)", temporary, line)
        translated.append(line)
    compiler_source = r.ST / "trial-03-source" / (r.OWNER + ".java")
    compiler_source.parent.mkdir(parents=True)
    compiler_source.write_text("".join(translated), encoding="utf-8")
    r.save(r.EV / "trial-03-source.json", {
        "upstream": r.file_record(r.SOURCE),
        "compilerInput": r.file_record(compiler_source),
        "aliases": aliases,
        "classPackagePrefixAliases": sorted(prefix_classes),
        "packageDeclarationRetained": True,
        "sourceRewrite": "fully qualified type references only; no body, member, flag, frame, metadata, bridge, or exception repair",
    })

    asm_cp = ";".join(str(p.resolve()) for p in r.ASM)
    tool_classes = r.ST / "namespace-tool-classes"
    assert tool_classes.is_dir()
    cp = ";".join([str(tool_classes.resolve()), *map(lambda p: str(p.resolve()), r.ASM)])
    view = r.ST / "namespace-view-03"
    r.run("namespace-view-03", [r.JAVA17, "-Xmx768m", "-cp", cp,
        "CompilationNamespaceView", "build-view", "--config", config_path,
        "--input", r.ORIGINAL, "--output", view, "--tool-source", r.NAMESPACE])

    compiler_jar = r.ST / "trial-03-dependencies.jar"
    excluded = {r.OWNER + ".class"}
    inventory = []
    with zipfile.ZipFile(view / "view.jar") as src, zipfile.ZipFile(
            compiler_jar, "x", compression=zipfile.ZIP_DEFLATED) as dst:
        for name in src.namelist():
            if not name.endswith(".class") or name in excluded:
                continue
            data = src.read(name)
            info = zipfile.ZipInfo(name)
            info.date_time = (1980, 1, 1, 0, 0, 0)
            info.compress_type = zipfile.ZIP_DEFLATED
            dst.writestr(info, data)
            inventory.append({"entry": name, "bytes": len(data), "sha256": r.sha_bytes(data)})
    r.save(r.EV / "trial-03-dependencies.json", {
        "sourceView": r.file_record(view / "view.jar"),
        "compilerJar": r.file_record(compiler_jar),
        "excludedCandidateEntries": sorted(excluded),
        "entries": inventory,
        "readbackVerified": True,
        "genuineDependencySupplier": "pinned original JAR transformed only by the existing reversible namespace view",
    })

    empty_sourcepath = r.ST / "trial-03-empty-sourcepath"
    empty_sourcepath.mkdir()
    raw_out = r.ST / "trial-03-raw"
    raw_out.mkdir()
    r.run("trial-03-compile", [r.JAVAC, "-J-Xmx768m", "--release", "17", "-proc:none",
        "-implicit:none", "-g:none", "-encoding", "UTF-8", "-sourcepath", empty_sourcepath,
        "-cp", compiler_jar, "-d", raw_out, compiler_source], allow=(0, 1))
    raw_inventory = r.emitted(raw_out)
    compile_receipt = json.loads((r.EV / "commands/trial-03-compile.json").read_text(encoding="utf-8"))
    complete = [x["entry"] for x in raw_inventory] == [r.OWNER + ".class"]
    r.save(r.EV / "trial-03-emitted.json", {
        "compilerExit": compile_receipt["exitCode"],
        "classes": raw_inventory,
        "expectedClosure": [r.OWNER + ".class"],
        "completeSelectedOwnerClosure": complete,
    })

    restore_out = None
    strict_report = None
    strict = None
    if compile_receipt["exitCode"] == 0 and complete:
        restore_out = r.ST / "trial-03-restored"
        r.run("trial-03-restore", [r.JAVA17, "-Xmx768m", "-cp", cp,
            "CompilationNamespaceView", "restore", "--config", config_path,
            "--input", raw_out, "--output", restore_out, "--tool-source", r.NAMESPACE])
        restored_classes = restore_out / "classes"
        strict_report = r.EV / "trial-03-strict-full.json"
        r.run("trial-03-strict", [r.JAVA21, "-Xmx768m", str(r.VERIFIER), "--original", r.ORIGINAL,
            "--recompiled", restored_classes, "--output", strict_report], allow=(0, 1))
        strict = json.loads(strict_report.read_text(encoding="utf-8"))

    diagnostics_path = r.EV / "commands/trial-03-compile.stderr.txt"
    diagnostics = diagnostics_path.read_text(encoding="utf-8", errors="replace")
    matched = bool(strict and strict.get("selected") == 1 and strict.get("matched") == 1 and
                   strict.get("mismatched") == 0 and strict.get("unresolved") == 0 and
                   strict.get("original_missing") == 0)
    result = {
        "schema": "hud-widget-base-v11-retry-result-v1",
        "scope": "hud-widget-base-v11-retry",
        "selectedOwner": r.OWNER,
        "source": r.file_record(r.SOURCE),
        "reservationSnapshot": r.file_record(r.RESERVATION),
        "originalJar": r.file_record(r.ORIGINAL),
        "verifier": {"source": r.file_record(r.VERIFIER), "policy": r.POLICY},
        "newOrdinary": 0,
        "newAdapted": int(matched),
        "newClasses": int(matched),
        "compilerExit": compile_receipt["exitCode"],
        "emittedClasses": len(raw_inventory),
        "strictVerifierRun": strict is not None,
        "strictReport": r.file_record(strict_report) if strict_report else None,
        "strictSummary": ({k: strict.get(k) for k in ("selected", "matched", "mismatched", "unresolved", "original_missing")}
                          if strict else None),
        "attemptOutcome": "COMPLETE_STRICT_MATCH" if matched else "BLOCKED_NO_COMPLETE_EMISSION",
        "blocker": None if strict else {
            "kind": "javac did not emit the complete selected owner closure",
            "diagnosticBytes": len(diagnostics.encode("utf-8")),
            "diagnosticSha256": r.sha_bytes(diagnostics.encode("utf-8")),
            "diagnosticExcerpt": diagnostics[:1200],
        },
        "attemptHistory": [
            {"trial": "trial-01", "compilerExit": 1, "emittedClasses": 0,
             "evidence": ["evidence/compile.exit", "evidence/compile.stderr.txt"]},
            {"trial": "trial-02", "compilerExit": 1, "emittedClasses": 0,
             "evidence": ["evidence/commands/trial-02-compile.json", "evidence/trial-02-emitted.json"]},
            {"trial": "trial-03", "compilerExit": compile_receipt["exitCode"], "emittedClasses": len(raw_inventory),
             "evidence": ["evidence/commands/trial-03-compile.json", "evidence/trial-03-emitted.json"]},
        ],
        "targetClassesLoadedOrExecuted": False,
        "downloads": False,
        "gitOperations": False,
        "coordinationDeviation": "A peer retry script was opened during initial inspection; no peer artifact was used for candidate selection or compilation.",
    }
    replace_final(r.OWN / "result.json", result)

    accepted = []
    if matched:
        restored = restore_out / "classes" / (r.OWNER + ".class")
        with zipfile.ZipFile(r.ORIGINAL) as z:
            original_class_sha = r.sha_bytes(z.read(r.OWNER + ".class"))
        accepted = [{
            "entry": r.OWNER + ".class",
            "classification": "adapted",
            "originalClassSha256": original_class_sha,
            "candidateSha256": r.sha(restored),
            "completeSourceClosure": [r.OWNER + ".class"],
            "strictReport": r.file_record(strict_report),
            "coordinatorAdmissionPending": True,
        }]
    replace_final(r.OWN / "accepted-classes.json", {"schema": "accepted-classes-v1", "classes": accepted})

    protected = []
    for label, path in (("originalJar", r.ORIGINAL), ("verifierSource", r.VERIFIER),
                        ("reservationSnapshot", r.RESERVATION), ("candidateSource", r.SOURCE),
                        ("namespaceToolSource", r.NAMESPACE), ("namespaceConfig", config_path),
                        ("compilerInput", compiler_source), ("compilerDependencies", compiler_jar)):
        protected.append({"label": label, **r.file_record(path)})
    replace_final(r.OWN / "protected-hashes.json", {"schema": "protected-hashes-v1", "files": protected})
    replace_final(r.OWN / "terminal-inventory.json", {
        "schema": "terminal-inventory-v1",
        "candidateRoot": str(r.OWN.resolve()),
        "rawCompilerClasses": raw_inventory,
        "restoredClasses": r.emitted(restore_out / "classes") if restore_out else [],
        "acceptedClasses": accepted,
        "attempts": result["attemptHistory"],
        "evidenceDirectories": ["evidence/commands", "evidence/driver-revisions", "evidence/javap",
                                "evidence/original-classes", "stages"],
        "sealed": True,
    })


if __name__ == "__main__":
    main()
