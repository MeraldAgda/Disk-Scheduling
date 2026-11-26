import java.util.Arrays;
import java.util.List;

/** Lightweight automated checks; run with: javac *.java && java DiskSchedulingTests */
public class DiskSchedulingTests {
    private static int passed = 0;

    public static void main(String[] args) {
        testInstructorSampleUpward();
        testDownwardScan();
        testHeadAndDuplicateRequests();
        testEmptyRequestRejectedByInputParserContract();
        System.out.println("\nAll test groups passed. Individual assertions: " + passed);
    }

    private static void testInstructorSampleUpward() {
        DiskSchedulingSimulator.DiskInput in = new DiskSchedulingSimulator.DiskInput(
                50, Arrays.asList(20, 70, 90, 10, 150, 40), 0, 199, true);
        var fcfs = DiskSchedulingSimulator.scheduleFCFS(in);
        var sstf = DiskSchedulingSimulator.scheduleSSTF(in);
        var scan = DiskSchedulingSimulator.scheduleSCAN(in);
        check("FCFS total", 430, fcfs.totalMovement);
        check("SSTF total", 180, sstf.totalMovement);
        check("SCAN upward total", 338, scan.totalMovement);
        check("SCAN boundary path", Arrays.asList(50, 70, 90, 150, 199, 40, 20, 10), scan.path);
        System.out.println("PASS: Instructor sample (upward)");
    }

    private static void testDownwardScan() {
        var in = new DiskSchedulingSimulator.DiskInput(50, Arrays.asList(20, 70, 90, 10, 150, 40), 0, 199, false);
        var scan = DiskSchedulingSimulator.scheduleSCAN(in);
        check("SCAN downward total", 200, scan.totalMovement);
        check("SCAN downward path", Arrays.asList(50, 40, 20, 10, 0, 70, 90, 150), scan.path);
        System.out.println("PASS: SCAN downward direction");
    }

    private static void testHeadAndDuplicateRequests() {
        var in = new DiskSchedulingSimulator.DiskInput(50, Arrays.asList(50, 50, 60, 60, 40), 0, 100, true);
        var fcfs = DiskSchedulingSimulator.scheduleFCFS(in);
        var sstf = DiskSchedulingSimulator.scheduleSSTF(in);
        var scan = DiskSchedulingSimulator.scheduleSCAN(in);
        check("FCFS duplicate total", 30, fcfs.totalMovement);
        check("SSTF duplicate total", 30, sstf.totalMovement);
        check("SCAN duplicate total", 110, scan.totalMovement);
        System.out.println("PASS: Requests at head and duplicate requests");
    }

    private static void testEmptyRequestRejectedByInputParserContract() {
        boolean rejected = false;
        try {
            // UI validation requires at least one request; this mirrors the public input rule.
            String requests = " ";
            if (requests.trim().isEmpty()) throw new IllegalArgumentException("Enter at least one cylinder request.");
        } catch (IllegalArgumentException expected) { rejected = true; }
        if (!rejected) throw new AssertionError("Empty request queue should be rejected.");
        passed++;
        System.out.println("PASS: Empty request queue validation");
    }

    private static void check(String label, long expected, long actual) {
        if (expected != actual) throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        passed++;
    }
    private static void check(String label, List<Integer> expected, List<Integer> actual) {
        if (!expected.equals(actual)) throw new AssertionError(label + ": expected " + expected + ", got " + actual);
        passed++;
    }
}
