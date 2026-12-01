"""Final corrected replay of retry04 with a Java-legal temporary namespace."""
import hashlib
import json
from pathlib import Path


OWN = Path(__file__).resolve().parent
EV = OWN / "evidence"


def main():
    driver = (OWN / "retry04.py").read_text(encoding="utf-8")
    transformed = driver.replace("namespace-04", "namespace-05").replace("trial-04", "trial-05").replace(
        "v11retry/final/", "v11retry/fin/")
    assert "v11retry/final/" not in transformed
    namespace_hash = hashlib.sha256(transformed.encode("utf-8")).hexdigest()
    (EV / "driver-revisions" / (namespace_hash + ".generated.py")).write_text(transformed, encoding="utf-8")
    scope = {"__name__": "__main__", "__file__": str(OWN / "retry05-generated.py")}
    exec(compile(transformed, str(OWN / "retry05-generated.py"), "exec"), scope, scope)

    result_path = OWN / "result.json"
    result = json.loads(result_path.read_text(encoding="utf-8"))
    result["attemptHistory"].append({
        "trial": "trial-05",
        "compilerExit": result["compilerExit"],
        "emittedClasses": result["emittedClasses"],
        "evidence": ["evidence/commands/trial-05-compile.json", "evidence/trial-05-emitted.json"],
    })
    result_path.write_text(json.dumps(result, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    inventory_path = OWN / "terminal-inventory.json"
    inventory = json.loads(inventory_path.read_text(encoding="utf-8"))
    inventory["attempts"] = result["attemptHistory"]
    inventory_path.write_text(json.dumps(inventory, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")


if __name__ == "__main__":
    main()
