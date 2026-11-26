# Demonstration and Oral-Defense Notes

## Suggested 5–10 minute demonstration
1. Introduce the problem: multiple disk I/O requests may be waiting, and the operating system must choose their service order.
2. Show the inputs: initial head, request queue, disk minimum/maximum, and SCAN direction.
3. Run all algorithms with the sample values: head `50`, queue `20, 70, 90, 10, 150, 40`, disk range `0–199`, direction Up.
4. Open each tab and explain its service order, movement table, and total.
5. Point out that the comparison is based on total head movement for the current input.
6. Change the SCAN direction to Down and run again to demonstrate that the initial direction changes the path.
7. Briefly demonstrate input validation by entering a cylinder outside the disk range.

## Key concepts to explain
- **Cylinder:** a numbered track location that the disk head can move to.
- **Head movement:** the distance between the current cylinder and the next cylinder, calculated with `|next − current|`.
- **Total head movement:** the sum of all individual movement distances.
- **FCFS:** first request entered is served first; simple and fair by arrival order, but may cause large movement.
- **SSTF:** chooses the closest pending request; often reduces movement, but requests far away may wait longer.
- **SCAN:** the head sweeps in one direction to the disk boundary, then reverses. It is commonly compared to an elevator.

## Questions the instructor may ask
**Why does FCFS produce 430 cylinders in the sample?**
Because the movements are 50→20 (30), 20→70 (50), 70→90 (20), 90→10 (80), 10→150 (140), and 150→40 (110). Their sum is 430.

**Why does SSTF choose 40 first from head 50?**
Because 40 is 10 cylinders away, closer than the other pending requests. It then repeats the closest-request check from the new head position.

**Why does SCAN include the boundary?**
The assigned project guideline says the head must reach the disk boundary before reversing unless the instructor specifies otherwise. The movement to that boundary is included in the total.

**Is this C-SCAN?**
No. SCAN reverses direction at the boundary. C-SCAN wraps to the other boundary and continues in one direction. The assigned topic and project guideline specify SCAN.

**What happens when two SSTF requests are equally close?**
This implementation uses a deterministic tie-break: it selects the request that appeared earlier in the original input queue.

**Does the lowest movement mean the algorithm is always the best?**
No. The result only compares head movement for the current request queue. Other factors, such as waiting time and fairness, can also matter.

## Code structure
- `parseRequests` and `parseInteger` validate user input.
- `scheduleFCFS` preserves the request order.
- `scheduleSSTF` repeatedly selects the nearest pending request.
- `scheduleSCAN` orders requests according to direction and `buildScanTrace` inserts the boundary visit before the reversal.
- `Movement` stores each from/to pair and its absolute distance.
- `ScheduleResult` stores the service order, path, movement list, and total.
