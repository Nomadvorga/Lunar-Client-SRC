# Actual bounded JDK commands

All commands ran from `D:/projects/Lunar-client-crack`. Numeric exits, complete argument arrays, source/dependency/executable hashes and unmodified stdout/stderr are in the linked local receipt paths. Reusing these destinations is intentionally unsafe; use a new attempt subtree to reproduce.

## 01-javac17-version — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/01-javac17-version.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' '-version'
```

## 02-java21-version — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/02-java21-version.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-version'
```

## 03-build-verifier — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/03-build-verifier.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe' '-J-Xmx256m' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-g:none' '-sourcepath' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\empty-sourcepath' '-d' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools' 'D:\projects\Lunar-client-crack\fabric-mod\tools\deobfuscation\RecoveredClassVerifier.java'
```

## 04-javap-original-math — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/04-javap-original-math.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' '-v' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\evidence\original\com\moonsworth\lunar\client\util\COCOIIIHIRCIHIRRROHHRIRIHHOOCR.class'
```

## 05-javap-original-formatter — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/05-javap-original-formatter.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' '-v' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\evidence\original\com\moonsworth\lunar\client\util\HOCOROROOHOOCRHOROHHCIOOHIIIRO.class'
```

## 06-compile-math-raw — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/06-compile-math-raw.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' '-J-Xmx256m' '--release' '17' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-g:none' '-sourcepath' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\empty-sourcepath' '-classpath' 'D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\hud-editor\dependencies\lombok-1.18.30.jar' '-d' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-01\math' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\sources\attempt-01\com\moonsworth\lunar\client\util\COCOIIIHIRCIHIRRROHHRIRIHHOOCR.java'
```

## 07-strict-math-raw — exit 1

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/07-strict-math-raw.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-Xmx256m' '-cp' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools' 'RecoveredClassVerifier' '--original' 'D:\projects\Lunar-client-crack\lunar-original.jar' '--recompiled' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-01\math' '--output' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\evidence\math-raw-strict.json'
```

## 08-javap-math-raw — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/08-javap-math-raw.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' '-v' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-01\math\com\moonsworth\lunar\client\util\COCOIIIHIRCIHIRRROHHRIRIHHOOCR.class'
```

## 09-compile-math-refined — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/09-compile-math-refined.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' '-J-Xmx256m' '--release' '17' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-g:none' '-sourcepath' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\empty-sourcepath' '-classpath' 'D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\hud-editor\dependencies\lombok-1.18.30.jar' '-d' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-raw' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\sources\attempt-02\com\moonsworth\lunar\client\util\COCOIIIHIRCIHIRRROHHRIRIHHOOCR.java'
```

## 10-strict-math-refined-raw — exit 1

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/10-strict-math-refined-raw.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-Xmx256m' '-cp' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools' 'RecoveredClassVerifier' '--original' 'D:\projects\Lunar-client-crack\lunar-original.jar' '--recompiled' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-raw' '--output' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\evidence\math-refined-raw-strict.json'
```

## 11-build-frame-tool — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/11-build-frame-tool.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/javac.exe' '-J-Xmx256m' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-g:none' '-sourcepath' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\empty-sourcepath' '-classpath' 'D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-tree-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-analysis-9.8.jar' '-d' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools-pruner' 'D:\projects\Lunar-client-crack\fabric-mod\tools\deobfuscation\PruneDeadFrameLocals.java'
```

## 12-snapshot-math-candidate — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/12-snapshot-math-candidate.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-Xmx256m' '-cp' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools-pruner;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-tree-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-analysis-9.8.jar' 'PruneDeadFrameLocals' '--snapshot' '--input' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-raw' '--report' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-prune-input.tsv'
```

## 13-prune-math-candidate-frames — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/13-prune-math-candidate-frames.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-Xmx256m' '-cp' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools-pruner;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-tree-9.8.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\apollo-contracts-v6\dependencies\asm-analysis-9.8.jar' 'PruneDeadFrameLocals' '--input' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-raw' '--expect-input' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-prune-input.tsv' '--source' 'D:\projects\Lunar-client-crack\fabric-mod\tools\deobfuscation\PruneDeadFrameLocals.java' '--encoding' 'compact' '--output' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-final' '--report' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-prune-report.json'
```

## 14-strict-math-final — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/14-strict-math-final.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-21.0.11.10-hotspot/bin/java.exe' '-Xmx256m' '-cp' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\tools' 'RecoveredClassVerifier' '--original' 'D:\projects\Lunar-client-crack\lunar-original.jar' '--recompiled' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-final' '--output' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\evidence\math-final-strict.json'
```

## 15-javap-math-final — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/15-javap-math-final.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' '-v' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\attempt-02\math-final\com\moonsworth\lunar\client\util\COCOIIIHIRCIHIRRROHHRIRIHHOOCR.class'
```

## retry02-coordinates-owner-javap — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/retry02-coordinates-owner-javap.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\retry-02\evidence\original-support\com\moonsworth\lunar\client\OHICCRROROHOORIOHHOIHIHHIRCOHC\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC\OCOCOCCRHCHOHCCHOROCHRHOIIIIRR\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class'
```

## retry02-coordinates-generic-child-javap — exit 0

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/retry02-coordinates-generic-child-javap.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javap.exe' '-p' '-c' '-s' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\retry-02\evidence\original-support\com\moonsworth\lunar\client\OHICCRROROHOORIOHHOIHIHHIRCOHC\CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC\OCOCOCCRHCHOHCCHOROCHRHOIIIIRR\OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class'
```

## retry02-formatter-compile-01 — exit 1

Receipt: `decompiled/agent45-wave2/02-coordinates-recovery/evidence/commands/retry02-formatter-compile-01.json`

```powershell
& 'C:/Program Files/Eclipse Adoptium/jdk-17.0.19.10-hotspot/bin/javac.exe' '-J-Xmx256m' '--release' '17' '-proc:none' '-implicit:none' '-encoding' 'UTF-8' '-g:none' '-sourcepath' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\empty-sourcepath' '-classpath' 'D:\projects\Lunar-client-crack\lunar-original.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\hud-editor-v3\dependencies\guava-33.3.1-jre.jar;D:\projects\Lunar-client-crack\decompiled\roundtrip-candidates\hud-editor\dependencies\lombok-1.18.30.jar' '-d' 'D:\projects\Lunar-client-crack\fabric-mod\build\agent45-wave2\02-coordinates-recovery\retry-02\formatter-attempt-01' 'D:\projects\Lunar-client-crack\decompiled\agent45-wave2\02-coordinates-recovery\retry-02\sources\formatter-attempt-01\com\moonsworth\lunar\client\util\HOCOROROOHOOCRHOROHHCIOOHIIIRO.java'
```

Read-only orientation and Node driver invocations are qualified in `evidence/invocation-inventory.json`. The three failed preparation attempts performed no target compilation.
