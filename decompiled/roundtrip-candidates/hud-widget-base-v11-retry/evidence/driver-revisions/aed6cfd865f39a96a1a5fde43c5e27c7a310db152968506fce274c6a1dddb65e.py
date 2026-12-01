"""Final corrected replay of retry04 with a Java-legal temporary namespace."""
import hashlib
import json
from pathlib import Path


OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"


def main():
    driver = (OWN / "retry04.py").read_text(encoding="utf-8")
    transformed = (driver.replace("namespace-04", "namespace-06")
                   .replace("namespace-view-04", "namespace-view-06")
                   .replace("trial-04", "trial-06")
                   .replace("v11retry/final/", "v11retry/fin/"))
    assert "v11retry/final/" not in transformed
    generated_hash = hashlib.sha256(transformed.encode("utf-8")).hexdigest()
    generated = EV / "driver-revisions" / (generated_hash + ".generated.py")
    if not generated.exists():
        generated.write_text(transformed, encoding="utf-8")
    scope = {"__name__": "__main__", "__file__": str(OWN / "retry06-generated.py")}
    exec(compile(transformed, str(OWN / "retry06-generated.py"), "exec"), scope, scope)

    result_path = OWN / "result.json"
    result = json.loads(result_path.read_text(encoding="utf-8"))
    result["attemptHistory"].append({
        "trial": "trial-06",
        "compilerExit": result["compilerExit"],
        "emittedClasses": result["emittedClasses"],
        "evidence": ["evidence/commands/trial-06-compile.json", "evidence/trial-06-emitted.json"],
    })
    result_path.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    inventory_path = OWN / "terminal-inventory.json"
    inventory = json.loads(inventory_path.read_text(encoding="utf-8"))
    inventory["attempts"] = result["attemptHistory"]
    inventory_path.write_text(json.dumps(inventory, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


if __name__ == "__main__":
    main()
