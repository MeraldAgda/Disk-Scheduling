# Disk Scheduling Simulator

A Java Swing desktop application for **PT 101 – Platform Technologies** that simulates three disk-scheduling algorithms:

- **FCFS (First Come, First Served)**
- **SSTF (Shortest Seek Time First)**
- **SCAN (Elevator Algorithm)**

The program accepts disk and request details, calculates each algorithm dynamically, displays the service sequence and head path, lists every movement, and compares total head movement.

## Features

- Graphical interface built with Java Swing
- User-defined initial head position and request queue
- Configurable minimum and maximum cylinder numbers
- Selectable initial SCAN direction (up or down)
- Input validation for cylinder ranges and required values
- Step-by-step movement table with **Step**, **Head Movement**, and **Distance** columns
- Total head movement measured in cylinders
- Side-by-side algorithm comparison
- Automated checks for representative cases
- No third-party libraries or build tools required

## Requirements

- JDK 17 or later
- Windows, macOS, or Linux with a graphical desktop environment
- Visual Studio Code is optional; any Java IDE or terminal can be used

## Run the application

### Using Visual Studio Code

1. Install a JDK (17 or later).
2. Install the **Extension Pack for Java** in VS Code.
3. Clone or download this repository.
4. In VS Code, select **File → Open Folder** and open the repository folder.
5. Open `DiskSchedulingSimulator.java` and click **Run** above the `main` method, or use the terminal commands below.

### Using the terminal

Run these commands from the repository folder:

```bash
javac DiskSchedulingSimulator.java
java DiskSchedulingSimulator
```

On Windows, you can also double-click `run.bat` after installing Java and adding it to your system PATH.

## Run the tests

Compile the application and test class, then run the test runner:

```bash
javac DiskSchedulingSimulator.java DiskSchedulingTests.java
java DiskSchedulingTests
```

The test runner checks expected totals and movement paths for upward SCAN, downward SCAN, duplicate requests, and empty-queue validation.

## Input

| Input | Description |
|---|---|
| Initial head position | Cylinder where the disk head starts |
| Request queue | Pending cylinder numbers, entered in arrival order and separated by commas or spaces |
| Disk minimum | Lowest valid cylinder number |
| Disk maximum | Highest valid cylinder number |
| Initial SCAN direction | Up (toward higher cylinders) or Down (toward lower cylinders) |

All cylinder values must be integers within the inclusive disk range. The request queue must contain at least one request.

## Output

Each algorithm's result includes:

- **Service sequence:** requests in the order they are serviced
- **Head path:** positions visited; for SCAN, this includes the boundary reached before reversing
- **Movement table:** step number, head movement (`from → to`), and distance
- **Total head movement:** sum of all movement distances in cylinders

## Algorithm behavior

### FCFS
Services requests in exactly the order they were entered.

### SSTF
At each step, services the pending request closest to the current head position. If distances tie, the request appearing first in the original queue is selected.

### SCAN (Elevator)
Moves in the selected direction, services requests encountered along the way, continues to the corresponding disk boundary, then reverses and services remaining requests. Movement to the boundary is included in the total. This implementation is **SCAN, not C-SCAN**: it reverses at the boundary instead of wrapping to the opposite end.

## Repository contents

| File | Description |
|---|---|
| `DiskSchedulingSimulator.java` | Swing interface and scheduling algorithms |
| `DiskSchedulingTests.java` | Lightweight automated algorithm checks |
| `USER_GUIDE.md` | Instructions for running and interpreting the application |
| `TEST_CASES.md` | Sample inputs and expected results |
| `PRESENTATION_NOTES.md` | Demo outline and oral-defense preparation |
| `run.bat` | Windows launch script |
| `.gitignore` | Excludes generated files and local IDE settings |

## Upload this project to GitHub

1. Create a **new empty repository** on GitHub.
2. Do not initialize it with a README, `.gitignore`, or license because these files are already included here.
3. Open a terminal in this project folder and run:

```bash
git init
git add .
git commit -m "Initial commit: Disk Scheduling Simulator"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your repository's actual GitHub URL. Alternatively, upload the extracted folder's files through GitHub's **Add file → Upload files** option.

## Academic note

This project is intended for coursework demonstration and learning. All group members should review the implementation, run the test cases, and be prepared to explain the algorithms and calculations. Follow the instructor's requirements for acknowledging assistance and external resources.

## Group Contributions

- [Group Contributions](CONTRIBUTIONS.md) – group member roles and actual contribution record.
