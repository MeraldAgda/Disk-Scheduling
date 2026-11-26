# Test Cases and Expected Results

The values below are suitable for manual demonstrations. Distances are absolute differences between consecutive head positions.

## Test Case 1 — Instructor example, upward SCAN
- Disk range: `0–199`
- Initial head: `50`
- Queue: `20, 70, 90, 10, 150, 40`
- Direction: Up

| Algorithm | Service order after initial head | Head path (SCAN includes boundary) | Expected total |
|---|---|---|---:|
| FCFS | 20, 70, 90, 10, 150, 40 | 50 → 20 → 70 → 90 → 10 → 150 → 40 | 430 |
| SSTF | 40, 20, 10, 70, 90, 150 | 50 → 40 → 20 → 10 → 70 → 90 → 150 | 180 |
| SCAN Up | 70, 90, 150, 40, 20, 10 | 50 → 70 → 90 → 150 → 199 → 40 → 20 → 10 | 338 |

**Important:** The instructor's Chapter 5 slide labels its illustrated wraparound behavior C-SCAN. This project follows the assigned project guideline for SCAN: reach the selected boundary, then reverse direction. Therefore the SCAN total for this case is 338, not the C-SCAN total shown in the slide.

## Test Case 2 — Downward SCAN
- Disk range: `0–199`
- Initial head: `50`
- Queue: `20, 70, 90, 10, 150, 40`
- Direction: Down

| Algorithm | Service order after initial head | Head path | Expected total |
|---|---|---|---:|
| FCFS | 20, 70, 90, 10, 150, 40 | 50 → 20 → 70 → 90 → 10 → 150 → 40 | 430 |
| SSTF | 40, 20, 10, 70, 90, 150 | 50 → 40 → 20 → 10 → 70 → 90 → 150 | 180 |
| SCAN Down | 40, 20, 10, 70, 90, 150 | 50 → 40 → 20 → 10 → 0 → 70 → 90 → 150 | 200 |

## Test Case 3 — Requests at the head and duplicate requests
- Disk range: `0–100`
- Initial head: `50`
- Queue: `50, 50, 60, 60, 40`
- Direction: Up

| Algorithm | Service order after initial head | Expected total |
|---|---|---:|
| FCFS | 50, 50, 60, 60, 40 | 30 |
| SSTF | 50, 50, 60, 60, 40 | 30 |
| SCAN Up | 50, 50, 60, 60, 40 | 110 |

## Validation test
Enter a request outside the selected disk range (for example, request `250` while the maximum is `199`). Expected behavior: the application displays an input error and does not run the simulation until the value is corrected.

## Actual results
Run the project and record the observed totals in your group's demonstration/testing evidence. The automated test runner checks key algorithm totals and paths; screenshots of your own successful run can be added to the final submission.
