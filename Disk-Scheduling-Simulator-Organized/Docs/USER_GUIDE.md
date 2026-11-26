# User Guide — Disk Scheduling Simulator

## 1. Starting the program
Open the project folder in Visual Studio Code with JDK 17+ and the Extension Pack for Java installed. Run `DiskSchedulingSimulator.java`, or use `javac DiskSchedulingSimulator.java` followed by `java DiskSchedulingSimulator` in the terminal.

## 2. Entering values
1. Enter the **Initial head position**.
2. Enter the **Disk minimum** and **Disk maximum**. These define the inclusive cylinder range.
3. Enter the **Request queue** as comma-separated cylinder numbers, such as `20, 70, 90, 10, 150, 40`.
4. Select the initial SCAN direction: **Up** or **Down**.
5. Click **Run All Algorithms**. The program computes all three algorithms using the same input.

Use **Load Sample** to restore the example values (head 50, range 0–199, queue 20, 70, 90, 10, 150, 40, upward direction). Use **Clear Results** to clear the displayed calculations.

## 3. Understanding the results
- **Service sequence** begins with the initial head and then lists requests in service order.
- **Head path** shows every position visited. In SCAN, it also shows the disk boundary reached before reversing.
- **Movement table** lists each step, the head movement (`from → to`), and its absolute distance.
- **Total head movement** is the sum of all movement distances, measured in cylinders.
- The footer compares the totals and reports the lowest one. This identifies the smallest movement for that input; it does not mean the algorithm is always best for every workload.

## 4. Validation messages
The application rejects non-integer values, a minimum that is not below the maximum, an initial head outside the disk range, requests outside the disk range, and an empty request queue. Correct the highlighted input values and run again.

## 5. Algorithm summary
**FCFS:** follows the original request order.

**SSTF:** selects the closest pending request from the current head. When distances tie, the request earlier in the original queue wins.

**SCAN:** moves in the selected direction, services requests encountered, continues to the corresponding boundary, reverses, and services remaining requests. Boundary movement counts toward the total. SCAN is not C-SCAN: it does not wrap from one end of the disk to the other.
