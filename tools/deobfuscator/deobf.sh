#!/bin/sh
set -e
DEOBF_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
JAVA=java
if [ -n "$JAVA_HOME" ] && [ -x "$JAVA_HOME/bin/java" ]; then
  JAVA="$JAVA_HOME/bin/java"
fi
if ! command -v "$JAVA" >/dev/null 2>&1; then
  echo "Java was not found. Install JDK 17 or newer and put it on PATH or set JAVA_HOME." >&2
  exit 1
fi
# shellcheck disable=SC2086
exec "$JAVA" $DEOBF_JAVA_OPTS "-Ddeobf.home=$DEOBF_HOME" "$DEOBF_HOME/Launcher.java" "$@"
