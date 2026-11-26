import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Disk Scheduling Simulator - PT 101 Final Project
 * Implements FCFS, SSTF, and SCAN (Elevator) disk scheduling.
 * Requires Java 17 or later. No external libraries are needed.
 */
public class DiskSchedulingSimulator extends JFrame {
    private static final Color NAVY = new Color(20, 39, 68);
    private static final Color BLUE = new Color(39, 103, 174);
    private static final Color PALE = new Color(239, 244, 250);
    private static final Color TEXT = new Color(35, 48, 65);
    private static final Color GREEN = new Color(30, 125, 86);

    private final JTextField headField = new JTextField("", 7);
    private final JTextField requestsField = new JTextField("", 28);
    private final JTextField minField = new JTextField("", 6);
    private final JTextField maxField = new JTextField("", 6);
    private final JComboBox<String> directionBox = new JComboBox<>(new String[]{"Up (toward higher cylinders)", "Down (toward lower cylinders)"});
    private final JLabel statusLabel = new JLabel("Enter disk details, then click Run Simulation.");
    private final JLabel summaryLabel = new JLabel("No simulation has been run yet.");
    private final JTabbedPane resultTabs = new JTabbedPane();
    private final Map<String, ResultPanel> resultPanels = new LinkedHashMap<>();

    public DiskSchedulingSimulator() {
        super("Disk Scheduling Simulator | PT 101");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(980, 700));
        setSize(1120, 790);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(PALE);
        add(buildHeader(), BorderLayout.NORTH);
        add(buildMain(), BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    private JComponent buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(20, 26, 18, 26));
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("DISK SCHEDULING SIMULATOR");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        JLabel subtitle = new JLabel("FCFS  •  SSTF  •  SCAN (ELEVATOR)");
        subtitle.setForeground(new Color(194, 214, 239));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        titles.add(title);
        titles.add(Box.createVerticalStrut(5));
        titles.add(subtitle);
        header.add(titles, BorderLayout.WEST);
        JLabel course = new JLabel("PT 101  |  FINAL PROJECT");
        course.setForeground(new Color(220, 230, 243));
        course.setFont(new Font("SansSerif", Font.BOLD, 12));
        header.add(course, BorderLayout.EAST);
        return header;
    }

    private JComponent buildMain() {
        JPanel main = new JPanel(new BorderLayout(14, 14));
        main.setBackground(PALE);
        main.setBorder(new EmptyBorder(18, 20, 12, 20));
        main.add(buildInputCard(), BorderLayout.NORTH);
        JPanel results = new JPanel(new BorderLayout(0, 8));
        results.setOpaque(false);
        JLabel resultsTitle = new JLabel("SIMULATION RESULTS");
        resultsTitle.setFont(new Font("SansSerif", Font.BOLD, 16));
        resultsTitle.setForeground(TEXT);
        results.add(resultsTitle, BorderLayout.NORTH);
        resultTabs.setFont(new Font("SansSerif", Font.BOLD, 13));
        resultTabs.setBackground(Color.WHITE);
        resultPanels.put("FCFS", new ResultPanel());
        resultPanels.put("SSTF", new ResultPanel());
        resultPanels.put("SCAN", new ResultPanel());
        resultTabs.addTab("FCFS", resultPanels.get("FCFS"));
        resultTabs.addTab("SSTF", resultPanels.get("SSTF"));
        resultTabs.addTab("SCAN (Elevator)", resultPanels.get("SCAN"));
        results.add(resultTabs, BorderLayout.CENTER);
        main.add(results, BorderLayout.CENTER);
        return main;
    }

    private JComponent buildInputCard() {
        JPanel card = new JPanel(new BorderLayout(12, 12));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 224, 235)), new EmptyBorder(15, 17, 14, 17)));
        JLabel heading = new JLabel("DISK CONFIGURATION & REQUEST QUEUE");
        heading.setFont(new Font("SansSerif", Font.BOLD, 14));
        heading.setForeground(TEXT);
        card.add(heading, BorderLayout.NORTH);

        JPanel fields = new JPanel(new GridBagLayout());
        fields.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 6, 5, 12);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        addField(fields, c, 0, 0, "Initial head position", headField);
        addField(fields, c, 1, 0, "Disk minimum", minField);
        addField(fields, c, 2, 0, "Disk maximum", maxField);
        addField(fields, c, 0, 1, "Request queue (comma-separated)", requestsField);
        addField(fields, c, 1, 1, "Initial SCAN direction", directionBox);
        c.gridx = 2; c.gridy = 1; c.weightx = 0;
        JButton sample = new JButton("Load Sample");
        styleSecondary(sample);
        sample.addActionListener(e -> loadSample());
        fields.add(sample, c);
        card.add(fields, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        actions.setOpaque(false);
        JButton run = new JButton("▶  Run All Algorithms");
        run.setFont(new Font("SansSerif", Font.BOLD, 13));
        run.setForeground(Color.WHITE);
        run.setBackground(BLUE);
        run.setFocusPainted(false);
        run.setBorder(new EmptyBorder(10, 17, 10, 17));
        run.addActionListener(e -> runSimulation());
        JButton clear = new JButton("Clear Results");
        styleSecondary(clear);
        clear.addActionListener(e -> clearResults());
        actions.add(run);
        actions.add(clear);
        card.add(actions, BorderLayout.SOUTH);
        return card;
    }

    private void addField(JPanel panel, GridBagConstraints c, int x, int y, String label, JComponent field) {
        JPanel wrapper = new JPanel();
        wrapper.setOpaque(false);
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.BOLD, 11));
        l.setForeground(new Color(82, 98, 119));
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        wrapper.add(l);
        wrapper.add(Box.createVerticalStrut(5));
        wrapper.add(field);
        c.gridx = x; c.gridy = y; c.weightx = (x == 0 && y == 1) ? 1.0 : 0;
        panel.add(wrapper, c);
    }

    private JComponent buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(229, 236, 245));
        footer.setBorder(new EmptyBorder(9, 22, 9, 22));
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(75, 91, 111));
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        summaryLabel.setForeground(GREEN);
        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(summaryLabel, BorderLayout.EAST);
        return footer;
    }

    private void styleSecondary(JButton button) {
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(NAVY);
        button.setBackground(new Color(232, 239, 248));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(9, 13, 9, 13));
    }

    private void loadSample() {
        headField.setText("50"); minField.setText("0"); maxField.setText("199");
        requestsField.setText("20, 70, 90, 10, 150, 40");
        directionBox.setSelectedIndex(0);
        statusLabel.setText("Sample values loaded. Click Run All Algorithms.");
    }

    private void clearResults() {
        for (ResultPanel panel : resultPanels.values()) panel.clear();
        summaryLabel.setText("No simulation has been run yet.");
        statusLabel.setText("Results cleared.");
    }

    private void runSimulation() {
        try {
            int min = parseInteger(minField.getText(), "Disk minimum");
            int max = parseInteger(maxField.getText(), "Disk maximum");
            int head = parseInteger(headField.getText(), "Initial head position");
            if (min >= max) throw new IllegalArgumentException("Disk minimum must be less than disk maximum.");
            if (head < min || head > max) throw new IllegalArgumentException("Initial head must be within the disk range " + min + " to " + max + ".");
            List<Integer> requests = parseRequests(requestsField.getText(), min, max);
            boolean upward = directionBox.getSelectedIndex() == 0;
            DiskInput input = new DiskInput(head, requests, min, max, upward);

            ScheduleResult fcfs = scheduleFCFS(input);
            ScheduleResult sstf = scheduleSSTF(input);
            ScheduleResult scan = scheduleSCAN(input);
            resultPanels.get("FCFS").showResult(fcfs, input);
            resultPanels.get("SSTF").showResult(sstf, input);
            resultPanels.get("SCAN").showResult(scan, input);

            long bestValue = Math.min(fcfs.totalMovement, Math.min(sstf.totalMovement, scan.totalMovement));
            List<String> winners = new ArrayList<>();
            if (fcfs.totalMovement == bestValue) winners.add("FCFS");
            if (sstf.totalMovement == bestValue) winners.add("SSTF");
            if (scan.totalMovement == bestValue) winners.add("SCAN");
            summaryLabel.setText("Lowest movement: " + String.join(" / ", winners) + " (" + bestValue + " cylinders)");
            statusLabel.setText("Simulation completed successfully. Compare the three tabs for step-by-step movement.");
            resultTabs.setSelectedIndex(0);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Invalid Input", JOptionPane.ERROR_MESSAGE);
            statusLabel.setText("Please correct the input and run the simulation again.");
        }
    }

    private static int parseInteger(String value, String field) {
        try { return Integer.parseInt(value.trim()); }
        catch (NumberFormatException ex) { throw new IllegalArgumentException(field + " must be a whole number."); }
    }

    private static List<Integer> parseRequests(String text, int min, int max) {
        if (text == null || text.trim().isEmpty()) throw new IllegalArgumentException("Enter at least one cylinder request.");
        String[] parts = text.trim().split("[,\\s]+");
        List<Integer> requests = new ArrayList<>();
        for (String part : parts) {
            int value;
            try { value = Integer.parseInt(part); }
            catch (NumberFormatException ex) { throw new IllegalArgumentException("Invalid request value: '" + part + "'. Use whole cylinder numbers separated by commas."); }
            if (value < min || value > max) throw new IllegalArgumentException("Request " + value + " is outside the disk range " + min + " to " + max + ".");
            requests.add(value);
        }
        return requests;
    }

    // Pure algorithm methods are package-visible so the test class can verify them.
    static ScheduleResult scheduleFCFS(DiskInput in) {
        List<Integer> order = new ArrayList<>(in.requests);
        return buildResult("FCFS", in, order, false);
    }

    static ScheduleResult scheduleSSTF(DiskInput in) {
        List<Integer> pending = new ArrayList<>(in.requests);
        List<Integer> order = new ArrayList<>();
        int current = in.head;
        while (!pending.isEmpty()) {
            int bestIndex = 0;
            int bestDistance = Math.abs(pending.get(0) - current);
            for (int i = 1; i < pending.size(); i++) {
                int distance = Math.abs(pending.get(i) - current);
                // Stable tie-break: keep the earliest request in the original queue.
                if (distance < bestDistance) { bestDistance = distance; bestIndex = i; }
            }
            current = pending.remove(bestIndex);
            order.add(current);
        }
        return buildResult("SSTF", in, order, false);
    }

    static ScheduleResult scheduleSCAN(DiskInput in) {
        List<Integer> lower = new ArrayList<>(), upper = new ArrayList<>(), order = new ArrayList<>();
        for (int request : in.requests) {
            if (request < in.head) lower.add(request);
            else if (request > in.head) upper.add(request);
            else order.add(request); // A request at the current head is served immediately.
        }
        Collections.sort(lower);
        Collections.sort(upper);
        if (in.upward) {
            order.addAll(upper);
            Collections.reverse(lower);
            order.addAll(lower);
        } else {
            lower.sort(Collections.reverseOrder());
            order.addAll(lower);
            order.addAll(upper);
        }
        return buildResult("SCAN", in, order, true);
    }

    private static ScheduleResult buildResult(String name, DiskInput in, List<Integer> order, boolean scan) {
        List<Movement> movements = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        path.add(in.head);
        int current = in.head;
        long total = 0;
        boolean hasRequests = !order.isEmpty();
        for (int target : order) {
            if (target == current) continue;
            int distance = Math.abs(target - current);
            movements.add(new Movement(current, target, distance));
            total += distance;
            current = target;
            path.add(current);
        }
        if (scan && hasRequests) {
            int boundary = in.upward ? in.max : in.min;
            // The SCAN head must visit the disk boundary before reversing direction.
            if (current != boundary && ((in.upward && current < boundary) || (!in.upward && current > boundary))) {
                int distance = Math.abs(boundary - current);
                movements.add(new Movement(current, boundary, distance));
                total += distance;
                current = boundary;
                path.add(current);
            }
            // Requests on the opposite side are serviced after the boundary reversal.
            // If there are no requests on that side, the boundary is still reached as required.
            // (The order list already places opposite-side requests after the first side.)
        }
        // SCAN order is constructed in service order, but the boundary must occur between sides.
        // Rebuild SCAN trace explicitly to insert the boundary at the correct point.
        if (scan && hasRequests) return buildScanTrace(in, order);
        return new ScheduleResult(name, order, path, movements, total);
    }

    private static ScheduleResult buildScanTrace(DiskInput in, List<Integer> order) {
        List<Integer> path = new ArrayList<>();
        List<Movement> moves = new ArrayList<>();
        path.add(in.head);
        int current = in.head;
        long total = 0;
        List<Integer> firstSide = new ArrayList<>(), secondSide = new ArrayList<>();
        for (int r : order) {
            if (r == in.head) continue;
            boolean inInitialDirection = in.upward ? r > in.head : r < in.head;
            (inInitialDirection ? firstSide : secondSide).add(r);
        }
        // Add any at-head request to the front of service order without movement.
        List<Integer> actualOrder = new ArrayList<>();
        for (int r : in.requests) if (r == in.head) actualOrder.add(r);
        actualOrder.addAll(firstSide);
        for (int target : firstSide) {
            int d = Math.abs(target - current);
            moves.add(new Movement(current, target, d)); total += d; current = target; path.add(current);
        }
        int boundary = in.upward ? in.max : in.min;
        if (current != boundary) {
            int d = Math.abs(boundary - current);
            moves.add(new Movement(current, boundary, d)); total += d; current = boundary; path.add(current);
        }
        if (in.upward) secondSide.sort(Collections.reverseOrder()); else Collections.sort(secondSide);
        actualOrder.addAll(secondSide);
        for (int target : secondSide) {
            int d = Math.abs(target - current);
            moves.add(new Movement(current, target, d)); total += d; current = target; path.add(current);
        }
        return new ScheduleResult("SCAN", actualOrder, path, moves, total);
    }

    static final class DiskInput {
        final int head, min, max; final List<Integer> requests; final boolean upward;
        DiskInput(int head, List<Integer> requests, int min, int max, boolean upward) {
            this.head = head; this.requests = new ArrayList<>(requests); this.min = min; this.max = max; this.upward = upward;
        }
    }
    static final class Movement {
        final int from, to, distance;
        Movement(int from, int to, int distance) { this.from = from; this.to = to; this.distance = distance; }
    }
    static final class ScheduleResult {
        final String algorithm; final List<Integer> serviceOrder, path; final List<Movement> movements; final long totalMovement;
        ScheduleResult(String algorithm, List<Integer> serviceOrder, List<Integer> path, List<Movement> movements, long totalMovement) {
            this.algorithm = algorithm; this.serviceOrder = new ArrayList<>(serviceOrder); this.path = new ArrayList<>(path);
            this.movements = new ArrayList<>(movements); this.totalMovement = totalMovement;
        }
    }

    private static String joinNumbers(List<Integer> values) {
        if (values.isEmpty()) return "—";
        StringJoiner joiner = new StringJoiner("  →  ");
        for (int value : values) joiner.add(String.valueOf(value));
        return joiner.toString();
    }

    private static class ResultPanel extends JPanel {
        private final JLabel service = new JLabel("Service sequence: —");
        private final JLabel path = new JLabel("Head path: —");
        private final JLabel total = new JLabel("0 cylinders");
        private final JLabel detail = new JLabel("Run a simulation to view the movement breakdown.");
        private final DefaultTableModel model = new DefaultTableModel(new Object[]{"Step", "Head movement", "Distance"}, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        private final JTable table = new JTable(model);
        private final JTextArea explanation = new JTextArea(3, 20);

        ResultPanel() {
            setLayout(new BorderLayout(10, 10));
            setBackground(Color.WHITE);
            setBorder(new EmptyBorder(15, 15, 15, 15));
            JPanel top = new JPanel(); top.setOpaque(false); top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
            service.setFont(new Font("SansSerif", Font.BOLD, 13)); service.setForeground(TEXT);
            path.setFont(new Font("SansSerif", Font.PLAIN, 12)); path.setForeground(new Color(78, 94, 114));
            top.add(service); top.add(Box.createVerticalStrut(7)); top.add(path);
            add(top, BorderLayout.NORTH);
            table.setRowHeight(27); table.setFont(new Font("SansSerif", Font.PLAIN, 12));
            table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
            table.getTableHeader().setBackground(new Color(232, 239, 248));
            table.setGridColor(new Color(226, 232, 240));
            add(new JScrollPane(table), BorderLayout.CENTER);
            JPanel bottom = new JPanel(new BorderLayout(5, 7)); bottom.setOpaque(false);
            JPanel totalPanel = new JPanel(new BorderLayout()); totalPanel.setBackground(new Color(235, 247, 241));
            totalPanel.setBorder(new EmptyBorder(10, 12, 10, 12));
            JLabel totalTitle = new JLabel("TOTAL HEAD MOVEMENT"); totalTitle.setFont(new Font("SansSerif", Font.BOLD, 11)); totalTitle.setForeground(GREEN);
            total.setFont(new Font("SansSerif", Font.BOLD, 22)); total.setForeground(GREEN);
            totalPanel.add(totalTitle, BorderLayout.WEST); totalPanel.add(total, BorderLayout.EAST);
            explanation.setEditable(false); explanation.setLineWrap(true); explanation.setWrapStyleWord(true);
            explanation.setFont(new Font("SansSerif", Font.PLAIN, 11)); explanation.setForeground(new Color(78, 94, 114));
            explanation.setBackground(Color.WHITE); explanation.setBorder(new EmptyBorder(3, 2, 0, 2));
            bottom.add(totalPanel, BorderLayout.NORTH); bottom.add(explanation, BorderLayout.CENTER);
            add(bottom, BorderLayout.SOUTH);
        }

        void showResult(ScheduleResult result, DiskInput in) {
            service.setText("Service sequence: " + in.head + (result.serviceOrder.isEmpty() ? "" : "  →  " + joinNumbers(result.serviceOrder)));
            path.setText("Head path (includes SCAN boundary): " + joinNumbers(result.path));
            total.setText(result.totalMovement + " cylinders");
            model.setRowCount(0);
            for (int i = 0; i < result.movements.size(); i++) {
                Movement m = result.movements.get(i);
                model.addRow(new Object[]{i + 1, m.from + "  →  " + m.to, m.distance});
            }
            if (result.movements.isEmpty()) model.addRow(new Object[]{"—", "No head movement", 0});
            String text;
            if (result.algorithm.equals("FCFS")) text = "FCFS serves requests in the exact order entered. Each movement is the absolute difference between consecutive head positions.";
            else if (result.algorithm.equals("SSTF")) text = "SSTF repeatedly selects the pending request nearest to the current head. Equal-distance ties are resolved by the request's original queue order.";
            else text = "SCAN moves in the selected direction, reaches the disk boundary, then reverses and services requests on the other side. The boundary travel is included in the total.";
            explanation.setText(text);
            detail.setText("Requests: " + in.requests.size() + "   |   Disk range: " + in.min + "–" + in.max);
        }
        void clear() {
            service.setText("Service sequence: —"); path.setText("Head path: —"); total.setText("0 cylinders");
            model.setRowCount(0); explanation.setText("Run a simulation to view the movement breakdown.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) { }
            new DiskSchedulingSimulator().setVisible(true);
        });
    }
}
