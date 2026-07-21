#!/bin/sh

PYTHON_BIN=${PYTHON_BIN:-python3}
if command -v python >/dev/null 2>&1; then
    PYTHON_BIN=python
fi

if [ ! -d "venv" ]; then
    "$PYTHON_BIN" -m venv venv
fi

# TextTest executes com.gildedrose.TexttestFixture from test classes.
mvn -q test-compile

venv/bin/pip install texttest
venv/bin/texttest -d . -con "$@"
