# CLAUDE.md - WorkoutLog

## Project Overview

WorkoutLog is a Java console application for logging Push/Pull/Legs (PPL) workouts. Users select a workout type, enter their current training week, input rep counts for each exercise, and receive a summary with week-based progressive overload scaling applied.

All data is in-memory only; nothing is persisted to disk or database.

## Repository Structure

```
WorkoutLog/
├── CLAUDE.md              # This file - AI assistant guide
└── workoutlog.java        # Single source file (entire application)
```

## Tech Stack

- **Language:** Java (no minimum version specified; compatible with Java 8+)
- **Dependencies:** `java.util.Scanner` (standard library only)
- **Build system:** None (manual `javac` compilation)
- **Testing:** None
- **CI/CD:** None
- **Package management:** None

## Build and Run

```bash
# Compile
javac workoutlog.java

# Run
java workoutlog
```

There is no build tool (Maven, Gradle, etc.). The project compiles directly with `javac`.

## Architecture

Single-class, single-method design. All logic lives in `workoutlog.main()`:

1. **Menu loop** (`while(true)`) — user picks push (1), pull (2), legs (3), or quit (4)
2. **Week input** — training week number (1-5), used for progressive scaling
3. **Exercise selection** — hardcoded `String[]` arrays per workout type:
   - Push: bench press, fly, skull crushers
   - Pull: pull ups, rows, curls, deadlifts
   - Legs: squats, deadlifts
4. **Rep collection** — user enters reps per exercise into a parallel `int[]` array
5. **Week scaling** — `reps[i] += (week - 1)` adds progressive overload
6. **Summary output** — prints workout type, week, and scaled reps
7. **Continue prompt** — asks to log another session or exit

## Code Conventions

| Area | Convention | Notes |
|------|-----------|-------|
| Class naming | `workoutlog` (lowercase) | Non-standard for Java; maintain for consistency |
| Variable naming | camelCase (`nextLine`, `exercises`) | Standard Java |
| Data structures | Parallel arrays (`String[]` + `int[]`) | Exercises and reps paired by index |
| I/O | `Scanner` on `System.in` | `nextInt()` followed by `nextLine()` to consume newlines |
| Control flow | `while(true)` + `break`/`continue` | Menu loop pattern |
| Comments | Inline `//` style, informal tone | Sparse but present |

## Key Patterns to Preserve

- **Lowercase class name** `workoutlog` — matches the filename; keep consistent even though it violates Java convention.
- **Scanner newline handling** — every `nextInt()` call is followed by `input.nextLine()` to consume the trailing newline. This is critical for correct input behavior.
- **Parallel arrays** — exercises and reps are stored in separate arrays matched by index.
- **CRLF line endings** — the source file uses Windows-style line endings.

## Known Limitations

- No data persistence (all data lost on exit)
- No input validation (non-integer input causes crash)
- No error handling
- Exercises are hardcoded
- No weight tracking, only reps
- Single monolithic file with no separation of concerns

## Development Notes

- There is no test suite. Any tests would need to be created from scratch.
- There is no `.gitignore` — compiled `.class` files should not be committed.
- The project has a single commit on a single branch.
