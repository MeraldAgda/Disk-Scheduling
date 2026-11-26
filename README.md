# Disk Scheduling Simulator

A Java Swing application for simulating FCFS, SSTF, and SCAN (Elevator) disk scheduling. Input fields start blank so users can enter their own disk configuration.

## Repository structure

- `src/` — Java application and automated tests.
- `Docs/` — project overview, user guide, test cases, contribution record, and presentation notes.
- `run.bat` — Windows launcher.

## Requirements

- JDK 17 or later
- Visual Studio Code (optional; any Java IDE or terminal can be used)

## Run from the repository root

```bash
javac -d out src/DiskSchedulingSimulator.java
java -cp out DiskSchedulingSimulator
```

## Run automated tests

```bash
javac -d out src/DiskSchedulingSimulator.java src/DiskSchedulingTests.java
java -cp out DiskSchedulingTests
```

See `Docs/USER_GUIDE.md` for input and output details, and `Docs/CONTRIBUTIONS.md` for the group's proposed task assignments. Update the contribution record to reflect actual work completed.
