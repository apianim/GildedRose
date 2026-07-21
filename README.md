# Gilded Rose (Java) - Refactored Version

This repository contains a refactored solution of the Gilded Rose kata in Java.

## What Was Implemented

- `updateQuality()` in `src/main/java/com/gildedrose/GildedRose.java` now delegates item behavior instead of using nested conditionals.
- Strategy logic is split into separate files under `src/main/java/com/gildedrose/updater/`.
- Item resolution is handled by `ItemUpdaterResolver` using normalized item names (`trim().toLowerCase()`).
- Shared quality operations are in `src/main/java/com/gildedrose/util/QualityRules.java`.

### Current Strategy Files

- `NormalItemUpdater`
- `AgedBrieItemUpdater`
- `BackstagePassItemUpdater`
- `ConjuredItemUpdater`
- `SulfurasItemUpdater`

## Behavior/Policy Decisions

The code follows the kata requirements with one explicit policy choice for invalid starting input:

- `Aged Brie` and `Backstage passes` are capped at `50` through increment rules.
- `Sulfuras` is always forced to quality `80` and never changes `sellIn`.
- `Normal` and `Conjured` items are allowed to start above `50` and then decay naturally.
  - Example: Normal item quality `55` becomes `54` after one update.

This reflects the interpretation that constraints are primarily about update behavior, while still preserving required bounds during increase/decrease operations.

## Project Layout

- `src/main/java/com/gildedrose/GildedRose.java` - orchestration loop
- `src/main/java/com/gildedrose/Item.java` - kata-owned item model (unchanged)
- `src/main/java/com/gildedrose/updater/` - strategy implementations + resolver
- `src/main/java/com/gildedrose/util/QualityRules.java` - shared quality math
- `src/test/java/com/gildedrose/GildedRoseRequirementsTest.java` - requirements-focused tests

## Get Up And Running

From the `Java/` folder:

```bash
cd /Users/srldeveloper/workspace/GildedRose-Refactoring-Kata-main/Java
```

### Run the requirements test suite (recommended)

```bash
mvn test -Dtest=GildedRoseRequirementsTest -q
```

Note: This suite currently passes.

### Run all tests

```bash
mvn test -q
```

`src/test/java/com/gildedrose/GildedRoseTest.java` has been updated from the starter placeholder to a real regression test (`unknownItemUsesNormalUpdateRules`) that verifies unknown item names fall back to normal-item behavior.

## TextTest Approval Tests

This repo now contains TextTest assets under `Java/texttests/`.

### What is configured

- `texttests/config.gr` is set to run the Java fixture (`com.gildedrose.TexttestFixture`).
- `texttests/environment.gr` classpath points to this `Java/` project layout.
- `texttests/environment.gr` includes both classpath separator variants:
  - macOS/Linux active line uses `:`
  - Windows fallback line uses `;` (commented; uncomment it and comment the macOS/Linux line)
- `start_texttest.sh` now:
  - uses `python3` automatically when `python` is not available,
  - compiles test classes first via `mvn -q test-compile`,
  - then launches TextTest.

### Run TextTest (console)

```bash
./start_texttest.sh -b
```

### Run TextTest directly (after venv install)

```bash
python3 -m venv venv
venv/bin/pip install texttest
mvn -q test-compile
venv/bin/texttest -d . -con -b
```

### Current status of approval test

The TextTest suite executes successfully, but the `ThirtyDays` approval currently fails because the bundled golden master appears to reflect an older/different requirement interpretation.

The current refactored implementation is aligned with `GildedRoseRequirements.md` and `src/test/java/com/gildedrose/GildedRoseRequirementsTest.java`.

The main visible mismatch is `Conjured` item decay in the TextTest expected output versus the requirement-driven implementation.

Example difference:

- expected: `Conjured Mana Cake, 2, 5`
- current: `Conjured Mana Cake, 2, 4`

If this behavior is intentional, review the diff and approve a new golden master in TextTest.

For broader TextTest usage details, see `texttests/README.md`.
