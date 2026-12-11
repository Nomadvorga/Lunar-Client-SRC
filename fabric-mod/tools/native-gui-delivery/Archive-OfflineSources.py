"""Preserve the passing offline candidate's sources; cosmetic bytes stay in its frozen JAR."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import zipfile


PROJECT = Path(__file__).resolve().parents[2]


def sha256(path):
    with path.open('rb') as stream:
        return hashlib.file_digest(stream, 'sha256').hexdigest()


def walk_files(root, excluded):
    for directory, children, names in os.walk(root, followlinks=False):
        parent = Path(directory)
        children[:] = [name for name in children
                       if name not in excluded and not (parent / name).is_symlink()]
        for name in names:
            source = parent / name
            if not source.is_symlink():
                yield source


def archive(receipt_path, destination):
    receipt_path = receipt_path.resolve()
    destination = destination.resolve()
    receipt = json.loads(receipt_path.read_text(encoding='utf-8-sig'))
    if receipt.get('passed') is not True or not receipt.get('sources'):
        raise ValueError('A passing offline receipt with source identities is required')
    if destination.exists() or destination.with_suffix('.json').exists():
        raise FileExistsError('Choose a fresh source archive path')
    pinned = {row['path']: row['sha256'] for row in receipt['sources']}
    for name, expected in pinned.items():
        source = (PROJECT / name).resolve()
        if not source.is_relative_to(PROJECT) or sha256(source) != expected:
            raise ValueError(f'Candidate source differs: {name}')
    files = {PROJECT / name for name in pinned}
    # Keep ordinary resources and the complete catalog/manifest. The original and
    # decoded corpus is already preserved byte-for-byte in the copied candidate.
    files.update(walk_files(PROJECT / 'src', {'original', 'decoded', '__pycache__'}))
    for directory in ['native-gui-delivery', 'cosmetics', 'web-restoration-smoke',
                      'inventory-pack-smoke', 'native-gui-smoke', 'production-smoke']:
        for source in walk_files(PROJECT / 'tools' / directory, {'run', 'runtime', '__pycache__', 'node_modules'}):
            if source.suffix in {'.java', '.ps1', '.gradle', '.py', '.cjs', '.json', '.md', '.html'}:
                files.add(source)
    rows = []
    with zipfile.ZipFile(destination, 'x', compression=zipfile.ZIP_DEFLATED) as output:
        for source in sorted(files):
            name = source.relative_to(PROJECT).as_posix()
            expected = sha256(source)
            if name in pinned and expected != pinned[name]:
                raise ValueError(f'Candidate source changed before archiving: {name}')
            output.write(source, name)
            rows.append({'path': name, 'sha256': expected, 'bytes': source.stat().st_size,
                         'pinnedByOfflineChecks': name in pinned})
    with zipfile.ZipFile(destination) as saved:
        for row in rows:
            with saved.open(row['path']) as stream:
                if hashlib.file_digest(stream, 'sha256').hexdigest() != row['sha256']:
                    raise ValueError(f'Archived source differs: {row["path"]}')
    for name, expected in pinned.items():
        if sha256(PROJECT / name) != expected:
            raise ValueError(f'Candidate source changed during archiving: {name}')
    report = {'passed': True, 'artifactSha256': receipt['artifactSha256'],
              'offlineReceiptSha256': sha256(receipt_path), 'sourceArchive': destination.name,
              'sourceArchiveSha256': sha256(destination), 'files': rows,
              'scope': 'Source identities and byte-verified archive only; runtime acceptance and installation remain pending. '
                       'Original/decoded cosmetics remain in the separate frozen candidate JAR.'}
    destination.with_suffix('.json').write_text(json.dumps(report, indent=2) + '\n', encoding='utf-8')
    print(f'OFFLINE_SOURCES_ARCHIVED {len(rows)} files {destination}')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--receipt', type=Path, required=True)
    parser.add_argument('--destination', type=Path, required=True)
    options = parser.parse_args()
    archive(options.receipt, options.destination)
