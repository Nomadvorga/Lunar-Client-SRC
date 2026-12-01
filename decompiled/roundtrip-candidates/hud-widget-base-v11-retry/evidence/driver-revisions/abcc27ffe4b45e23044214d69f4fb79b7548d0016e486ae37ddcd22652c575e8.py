"""Final namespace retry: legal temporary packages preserve original simple names."""
import hashlib
import json
from pathlib import Path


OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"


def main():
    driver = (OWN / "retry04.py").read_text(encoding="utf-8")
    transformed = (driver.replace("namespace-04", "namespace-07")
                   .replace("namespace-view-04", "namespace-view-07")
                   .replace("trial-04", "trial-07")
                   .replace("v11retry/final/", "v11retry/fin/"))
    transformed = transformed.replace(
        'f"recovery/hudwidget/base/v11retry/fin/types/T{i}"',
        'f"recovery/hudwidget/base/v11retry/fin/types/c{i}/{original.rsplit(\'/\', 1)[-1]}"')
    assert "v11retry/final/" not in transformed
    assert "/types/T{i}" not in transformed
    generated_hash = hashlib.sha256(transformed.encode("utf-8")).hexdigest()
    generated = EV / "driver-revisions" / (generated_hash + ".generated.py")
    if not generated.exists():
        generated.write_text(transformed, encoding="utf-8")
    scope = {"__name__": "__main__", "__file__": str(OWN / "retry07-generated.py")}
    exec(compile(transformed, str(OWN / "retry07-generated.py"), "exec"), scope, scope)

    # The generated base script records this run as trial-07. Restore the
    # complete chronological attempt list, including the interrupted wrapper
    # correction and the invalid-keyword trial, without rewriting any command
    # evidence.
    result_path = OWN / "result.json"
    result = json.loads(result_path.read_text(encoding="utf-8"))
    result["attemptHistory"] = [
        {"trial": "trial-01", "compilerExit": 1, "emittedClasses": 0,
         "evidence": ["evidence/compile.exit", "evidence/compile.stderr.txt"]},
        {"trial": "trial-02", "compilerExit": 1, "emittedClasses": 0,
         "evidence": ["evidence/commands/trial-02-compile.json", "evidence/trial-02-emitted.json"]},
        {"trial": "trial-03", "compilerExit": 1, "emittedClasses": 0,
         "evidence": ["evidence/commands/trial-03-compile.json", "evidence/trial-03-emitted.json"]},
        {"trial": "trial-04", "compilerExit": 1, "emittedClasses": 0,
         "evidence": ["evidence/commands/trial-04-compile.json", "evidence/trial-04-emitted.json"]},
        {"trial": "trial-05-wrapper", "compilerExit": None, "emittedClasses": 0,
         "evidence": ["retry05.py", "evidence/driver-revisions/6a80a8415ca78cae3f560de7143a995dff40e97f7d4219cf78ffa4bace3455f4.py"]},
        {"trial": "trial-06", "compilerExit": 1, "emittedClasses": 0,
         "evidence": ["evidence/commands/trial-06-compile.json", "evidence/trial-06-emitted.json"]},
        {"trial": "trial-07", "compilerExit": result["compilerExit"], "emittedClasses": result["emittedClasses"],
         "evidence": ["evidence/commands/trial-07-compile.json", "evidence/trial-07-emitted.json"]},
    ]
    result_path.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    inventory_path = OWN / "terminal-inventory.json"
    inventory = json.loads(inventory_path.read_text(encoding="utf-8"))
    inventory["attempts"] = result["attemptHistory"]
    inventory_path.write_text(json.dumps(inventory, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


if __name__ == "__main__":
    main()
