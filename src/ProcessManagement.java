import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.Font;
import java.util.List;

public class ProcessManagement {
    private int MAX = 1000000;
    private static Map<Integer, ProcessControlBlock> processTable = new HashMap<>();
    private static int processCounter = 0;
    private int[] at = new int[MAX];
    private int[] bt = new int[MAX];
    private int[] prior = new int[MAX];

    public void start() {
        new StartupScreen(this::showMainMenu);
    }

    private void showMainMenu() {
        JFrame mainFrame = new JFrame("H&A Core");
        mainFrame.setSize(600, 550);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Color backgroundColor = Color.decode("#D7C49E");
        Color buttonColor = Color.decode("#343148");
        Color buttonTextColor = Color.WHITE;
        Font buttonFont = new Font("Arial", Font.BOLD, 22);

        mainFrame.getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel();
        panel.setBackground(backgroundColor);
        panel.setLayout(new GridLayout(2, 1, 20, 20)); // Changed back to 2 rows

        JButton processManagementButton = createButton("Process Management", buttonColor, buttonTextColor);
        JButton memoryManagementButton = createButton("Memory Management", buttonColor, buttonTextColor);

        processManagementButton.setFont(buttonFont);
        memoryManagementButton.setFont(buttonFont);

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(processManagementButton);
        panel.add(memoryManagementButton);

        mainFrame.add(panel);

        processManagementButton.addActionListener(e -> openProcessManagementMenu());
        memoryManagementButton.addActionListener(e -> openMemoryManagementMenu());

        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }

    private void openProcessManagementMenu() {
        JFrame processFrame = new JFrame("Process Management");
        processFrame.setSize(600, 550);
        processFrame.getContentPane().setBackground(Color.decode("#D7C49E"));
        processFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#D7C49E"));
        panel.setLayout(new GridLayout(7, 2, 20, 20));

        JButton createProcessButton = createButton("Create Process", Color.decode("#343148"), Color.WHITE);
        JButton destroyProcessButton = createButton("Destroy Process", Color.decode("#343148"), Color.WHITE);
        JButton suspendProcessButton = createButton("Suspend Process", Color.decode("#343148"), Color.WHITE);
        JButton resumeProcessButton = createButton("Resume Process", Color.decode("#343148"), Color.WHITE);
        JButton blockProcessButton = createButton("Block Process", Color.decode("#343148"), Color.WHITE);
        JButton wakeupProcessButton = createButton("Wakeup Process", Color.decode("#343148"), Color.WHITE);
        JButton dispatchProcessButton = createButton("Dispatch Process", Color.decode("#343148"), Color.WHITE);
        JButton changePriorityButton = createButton("Change Priority", Color.decode("#343148"), Color.WHITE);
        JButton executeProcessButton = createButton("Execute Process", Color.decode("#343148"), Color.WHITE);
        JButton forkProcessButton = createButton("Fork Process", Color.decode("#343148"), Color.WHITE);
        JButton backButton = createButton("Back", Color.RED, Color.WHITE);

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(createProcessButton);
        panel.add(destroyProcessButton);
        panel.add(suspendProcessButton);
        panel.add(resumeProcessButton);
        panel.add(blockProcessButton);
        panel.add(wakeupProcessButton);
        panel.add(dispatchProcessButton);
        panel.add(changePriorityButton);
        panel.add(executeProcessButton);
        panel.add(forkProcessButton);
        panel.add(backButton);

        processFrame.add(panel);

        createProcessButton.addActionListener(e -> createProcess(processFrame));
        destroyProcessButton.addActionListener(e -> destroyProcess(processFrame));
        suspendProcessButton.addActionListener(e -> changeProcessState(processFrame, "Suspended"));
        resumeProcessButton.addActionListener(e -> changeProcessState(processFrame, "Running"));
        blockProcessButton.addActionListener(e -> changeProcessState(processFrame, "Blocked"));
        wakeupProcessButton.addActionListener(e -> changeProcessState(processFrame, "Ready"));
        dispatchProcessButton.addActionListener(e -> changeProcessState(processFrame, "Running"));
        changePriorityButton.addActionListener(e -> changeProcessPriority(processFrame));
        executeProcessButton.addActionListener(e -> executeProcess(processFrame));
        forkProcessButton.addActionListener(e -> forkProcess(processFrame));
        backButton.addActionListener(e -> {
            processFrame.dispose();
        });

        processFrame.setLocationRelativeTo(null);
        processFrame.setVisible(true);
    }

    private void forkProcess(JFrame parentFrame) {
        JFrame forkProcessFrame = new JFrame("Fork Process");
        forkProcessFrame.setSize(400, 300);
        forkProcessFrame.getContentPane().setBackground(new Color(52, 49, 72));
        forkProcessFrame.setLayout(null);

        JLabel headingLabel = new JLabel("Fork Process");
        headingLabel.setForeground(new Color(215, 196, 158));
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        headingLabel.setBounds(110, 20, 200, 30);
        forkProcessFrame.add(headingLabel);

        JLabel label = new JLabel("Enter Process ID to fork:");
        label.setForeground(new Color(215, 196, 158));
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setBounds(50, 70, 300, 25);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        forkProcessFrame.add(label);

        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setBounds(50, 120, 300, 30);
        inputField.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        forkProcessFrame.add(inputField);

        JButton forkButton = new JButton("Fork");
        forkButton.setFont(new Font("Arial", Font.BOLD, 14));
        forkButton.setBackground(new Color(215, 196, 158));
        forkButton.setForeground(Color.BLACK);
        forkButton.setBounds(150, 180, 100, 40);
        forkButton.setFocusPainted(false);
        forkButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        forkButton.addActionListener(e -> {
            JFrame resultFrame = new JFrame("Fork Result");
            resultFrame.setSize(400, 300);
            resultFrame.getContentPane().setBackground(new Color(52, 49, 72));
            resultFrame.setLayout(null);

            JLabel headingLabel1 = new JLabel("Fork Result");
            headingLabel1.setForeground(new Color(215, 196, 158));
            headingLabel1.setFont(new Font("Helvetica", Font.BOLD, 24));
            headingLabel1.setBounds(120, 20, 200, 30);
            resultFrame.add(headingLabel1);

            JLabel messageLabel = new JLabel();
            messageLabel.setFont(new Font("Arial", Font.BOLD, 16));
            messageLabel.setForeground(new Color(215, 196, 158));
            messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            messageLabel.setBounds(50, 80, 300, 100);
            resultFrame.add(messageLabel);

            JButton okButton = new JButton("OK");
            okButton.setFont(new Font("Arial", Font.BOLD, 14));
            okButton.setBackground(new Color(215, 196, 158));
            okButton.setForeground(Color.BLACK);
            okButton.setBounds(150, 200, 100, 40);
            okButton.setFocusPainted(false);
            okButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
            okButton.addActionListener(e1 -> resultFrame.dispose());
            resultFrame.add(okButton);

            try {
                int processId = Integer.parseInt(inputField.getText());
                ProcessControlBlock parentPcb = processTable.get(processId);
                if (parentPcb != null) {
                    Random random = new Random();
                    int arrivalTime = at[processCounter - 1] + random.nextInt(10) + 10;
                    int burstTime = random.nextInt(90) + 10;
                    int priority = random.nextInt(10) + 1;

                    ProcessControlBlock childPcb = new ProcessControlBlock(processCounter++);
                    childPcb.setPriority(priority);
                    childPcb.setCurrentState(parentPcb.getCurrentState());
                    childPcb.setParentId(parentPcb.getProcessId());
                    processTable.put(childPcb.getProcessId(), childPcb);

                    at[processCounter - 1] = arrivalTime;
                    bt[processCounter - 1] = burstTime;
                    prior[processCounter - 1] = priority;

                    messageLabel.setText("<html>Process " + processId + " forked successfully.<br>"
                            + "Child Process ID: " + childPcb.getProcessId() + "<br>"
                            + "Arrival Time: " + arrivalTime + "<br>"
                            + "Burst Time: " + burstTime + "<br>"
                            + "Priority: " + priority + "</html>");
                } else {
                    messageLabel.setText("Process not found.");
                }
            } catch (NumberFormatException ex) {
                messageLabel.setText("Invalid Process ID.");
            }

            resultFrame.setLocationRelativeTo(parentFrame);
            resultFrame.setVisible(true);
        });

        forkProcessFrame.add(forkButton);

        forkProcessFrame.setLocationRelativeTo(parentFrame);
        forkProcessFrame.setVisible(true);
    }

    private void createProcess(JFrame parentFrame) {
        ProcessControlBlock pcb = new ProcessControlBlock(processCounter++);
        processTable.put(pcb.getProcessId(), pcb);

        Random random = new Random();

        int arrivalTime = (processCounter == 1) ? random.nextInt(10) + 10 : at[processCounter - 2] + random.nextInt(10) + 10;
        int burstTime = random.nextInt(90) + 10;
        int priority = random.nextInt(10) + 1;

        at[processCounter - 1] = arrivalTime;
        bt[processCounter - 1] = burstTime;
        prior[processCounter - 1] = priority;

        pcb.setPriority(priority);

        JFrame createProcessFrame = new JFrame("Create Process");
        createProcessFrame.setSize(400, 300);
        createProcessFrame.getContentPane().setBackground(new Color(52, 49, 72));
        createProcessFrame.setLayout(null);

        JLabel headingLabel = new JLabel("Process Created");
        headingLabel.setForeground(new Color(215, 196, 158));
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        headingLabel.setBounds(110, 20, 200, 30);
        createProcessFrame.add(headingLabel);

        JLabel processIdLabel = new JLabel("Process ID: " + pcb.getProcessId());
        processIdLabel.setForeground(new Color(215, 196, 158));
        processIdLabel.setFont(new Font("Arial", Font.BOLD, 16));
        processIdLabel.setBounds(50, 70, 300, 25);
        processIdLabel.setHorizontalAlignment(SwingConstants.CENTER);
        createProcessFrame.add(processIdLabel);

        JLabel arrivalTimeLabel = new JLabel("Arrival Time: " + arrivalTime);
        arrivalTimeLabel.setForeground(new Color(215, 196, 158));
        arrivalTimeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        arrivalTimeLabel.setBounds(50, 100, 300, 25);
        arrivalTimeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        createProcessFrame.add(arrivalTimeLabel);

        JLabel burstTimeLabel = new JLabel("Burst Time: " + burstTime);
        burstTimeLabel.setForeground(new Color(215, 196, 158));
        burstTimeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        burstTimeLabel.setBounds(50, 130, 300, 25);
        burstTimeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        createProcessFrame.add(burstTimeLabel);

        JLabel priorityLabel = new JLabel("Priority: " + priority);
        priorityLabel.setForeground(new Color(215, 196, 158));
        priorityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priorityLabel.setBounds(50, 160, 300, 25);
        priorityLabel.setHorizontalAlignment(SwingConstants.CENTER);
        createProcessFrame.add(priorityLabel);

        JButton okButton = new JButton("OK");
        okButton.setFont(new Font("Arial", Font.BOLD, 14));
        okButton.setBackground(new Color(215, 196, 158));
        okButton.setForeground(Color.BLACK);
        okButton.setBounds(150, 210, 100, 40);
        okButton.setFocusPainted(false);
        okButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        okButton.addActionListener(e -> createProcessFrame.dispose());
        createProcessFrame.add(okButton);

        createProcessFrame.setLocationRelativeTo(parentFrame);
        createProcessFrame.setVisible(true);
    }

    private void destroyProcess(JFrame frame) {
        JFrame destroyProcessFrame = new JFrame("Destroy Process");
        destroyProcessFrame.setSize(400, 260);
        destroyProcessFrame.getContentPane().setBackground(new Color(52, 49, 72));
        destroyProcessFrame.setLayout(null);

        JLabel headingLabel = new JLabel("Destroy Process");
        headingLabel.setForeground(new Color(215, 196, 158));
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        headingLabel.setBounds(110, 20, 200, 30);
        destroyProcessFrame.add(headingLabel);

        JLabel label = new JLabel("Enter Process ID to destroy:");
        label.setForeground(new Color(215, 196, 158));
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setBounds(50, 70, 300, 25);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        destroyProcessFrame.add(label);

        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setBounds(50, 120, 300, 30);
        inputField.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        destroyProcessFrame.add(inputField);

        JButton destroyButton = new JButton("Destroy");
        destroyButton.setFont(new Font("Arial", Font.BOLD, 14));
        destroyButton.setBackground(new Color(215, 196, 158));
        destroyButton.setForeground(Color.BLACK);
        destroyButton.setBounds(150, 160, 100, 40);
        destroyButton.setFocusPainted(false);
        destroyButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        destroyButton.addActionListener(e -> {
            try {
                int processId = Integer.parseInt(inputField.getText());
                if (processTable.containsKey(processId)) {
                    processTable.remove(processId);
                    removeProcessFromArrays(processId);
                    JOptionPane.showMessageDialog(frame, "Process " + processId + " destroyed.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Process not found.");
                }
                destroyProcessFrame.dispose();
            } catch (NumberFormatException e1) {
                JOptionPane.showMessageDialog(frame, "Invalid Process ID.");
            }
        });
        destroyProcessFrame.add(destroyButton);

        destroyProcessFrame.setLocationRelativeTo(frame);
        destroyProcessFrame.setVisible(true);
    }

    private void removeProcessFromArrays(int processId) {
        int index = processId - 1;
        int n = processCounter;

        if (index >= 0 && index < n) {
            for (int i = index; i < n - 1; i++) {
                at[i] = at[i + 1];
                bt[i] = bt[i + 1];
                prior[i] = prior[i + 1];
            }
            at[n - 1] = 0;
            bt[n - 1] = 0;
            prior[n - 1] = 0;
            processCounter--;
        }
    }

    private void changeProcessState(JFrame frame, String newState) {
        JFrame changeStateFrame = new JFrame("Change Process State");
        changeStateFrame.setSize(400, 260);
        changeStateFrame.getContentPane().setBackground(new Color(52, 49, 72));
        changeStateFrame.setLayout(null);

        JLabel headingLabel = new JLabel("Change State");
        headingLabel.setForeground(new Color(52, 49, 72));
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        headingLabel.setBounds(110, 20, 200, 30);
        changeStateFrame.add(headingLabel);

        JLabel label = new JLabel("Enter Process ID:");
        label.setForeground(new Color(215, 196, 158));
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setBounds(50, 70, 300, 25);
        label.setHorizontalAlignment(SwingConstants.CENTER);
        changeStateFrame.add(label);

        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setBounds(50, 120, 300, 30);
        inputField.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        changeStateFrame.add(inputField);

        JButton changeStateButton = new JButton("Change State");
        changeStateButton.setFont(new Font("Arial", Font.BOLD, 14));
        changeStateButton.setBackground(new Color(215, 196, 158));
        changeStateButton.setForeground(Color.BLACK);
        changeStateButton.setBounds(150, 160, 100, 40);
        changeStateButton.setFocusPainted(false);
        changeStateButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        changeStateButton.addActionListener(e -> {
            try {
                int processId = Integer.parseInt(inputField.getText());
                ProcessControlBlock pcb = processTable.get(processId);
                if (pcb != null) {
                    pcb.setCurrentState(newState);
                    JOptionPane.showMessageDialog(frame, "Process " + processId + " state changed to " + newState + ".");
                } else {
                    JOptionPane.showMessageDialog(frame, "Process not found.");
                }
                changeStateFrame.dispose();
            } catch (NumberFormatException e1) {
                JOptionPane.showMessageDialog(frame, "Invalid Process ID.");
            }
        });
        changeStateFrame.add(changeStateButton);

        changeStateFrame.setLocationRelativeTo(frame);
        changeStateFrame.setVisible(true);
    }

    private void changeProcessPriority(JFrame frame) {
        JFrame changePriorityFrame = new JFrame("Change Process Priority");
        changePriorityFrame.setSize(400, 350);
        changePriorityFrame.getContentPane().setBackground(new Color(52, 49, 72));
        changePriorityFrame.setLayout(null);

        JLabel headingLabel = new JLabel("Change Priority");
        headingLabel.setForeground(new Color(52, 49, 72));
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 24));
        headingLabel.setBounds(110, 20, 200, 30);
        changePriorityFrame.add(headingLabel);

        JLabel idLabel = new JLabel("Process ID:");
        idLabel.setForeground(new Color(215, 196, 158));
        idLabel.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel.setBounds(50, 60, 300, 25);
        idLabel.setHorizontalAlignment(SwingConstants.CENTER);
        changePriorityFrame.add(idLabel);

        JTextField idField = new JTextField();
        idField.setFont(new Font("Arial", Font.PLAIN, 14));
        idField.setBounds(50, 100, 300, 30);
        idField.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        changePriorityFrame.add(idField);

        JLabel priorityLabel = new JLabel("New Priority:");
        priorityLabel.setForeground(new Color(215, 196, 158));
        priorityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priorityLabel.setBounds(50, 150, 300, 25);
        priorityLabel.setHorizontalAlignment(SwingConstants.CENTER);
        changePriorityFrame.add(priorityLabel);

        JTextField priorityField = new JTextField();
        priorityField.setFont(new Font("Arial", Font.PLAIN, 14));
        priorityField.setBounds(50, 190, 300, 30);
        priorityField.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        changePriorityFrame.add(priorityField);

        JButton changePriorityButton = new JButton("Change Priority");
        changePriorityButton.setFont(new Font("Arial", Font.BOLD, 14));
        changePriorityButton.setBackground(new Color(215, 196, 158));
        changePriorityButton.setForeground(Color.BLACK);
        changePriorityButton.setBounds(130, 240, 140, 40);
        changePriorityButton.setFocusPainted(false);
        changePriorityButton.setBorder(BorderFactory.createLineBorder(new Color(52, 49, 72), 1));
        changePriorityButton.addActionListener(e -> {
            try {
                int processId = Integer.parseInt(idField.getText());
                int priority = Integer.parseInt(priorityField.getText());
                ProcessControlBlock pcb = processTable.get(processId);
                if (pcb != null) {
                    pcb.setPriority(priority);
                    JOptionPane.showMessageDialog(frame, "Process " + processId + " priority changed to " + priority + ".");
                } else {
                    JOptionPane.showMessageDialog(frame, "Process not found.");
                }
                changePriorityFrame.dispose();
            } catch (NumberFormatException e1) {
                JOptionPane.showMessageDialog(frame, "Invalid input.");
            }
        });
        changePriorityFrame.add(changePriorityButton);

        changePriorityFrame.setLocationRelativeTo(frame);
        changePriorityFrame.setVisible(true);
    }

    private void executeProcess(JFrame frame) {
        JFrame executeProcessFrame = new JFrame("Execute Process");
        executeProcessFrame.setSize(600, 350);
        executeProcessFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color backgroundColor = Color.decode("#343148");
        Color buttonColor = Color.decode("#D7C49E");
        Color buttonTextColor = Color.BLACK;

        executeProcessFrame.getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel();
        panel.setBackground(backgroundColor);
        panel.setLayout(new GridLayout(1, 2, 20, 20));

        JLabel headingLabel = new JLabel("Choose Execution Type", SwingConstants.CENTER);
        headingLabel.setForeground(buttonColor);
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 30));
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        JButton preEmptionButton = createButton("Pre-emption", buttonColor, buttonTextColor);
        preEmptionButton.setFont(new Font("Helvetica", Font.BOLD, 20));
        JButton nonPreEmptionButton = createButton("Non Pre-emption", buttonColor, buttonTextColor);
        nonPreEmptionButton.setFont(new Font("Helvetica", Font.BOLD, 20));

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.add(preEmptionButton);
        panel.add(nonPreEmptionButton);

        executeProcessFrame.add(headingLabel, BorderLayout.NORTH);
        executeProcessFrame.add(panel, BorderLayout.CENTER);

        preEmptionButton.addActionListener(e -> {
            executeProcessFrame.dispose();
            preemptionFrame(executeProcessFrame);
        });

        nonPreEmptionButton.addActionListener(e -> {
            executeProcessFrame.dispose();
            nonPreemptionFrame(executeProcessFrame);
        });

        executeProcessFrame.setLocationRelativeTo(frame);
        executeProcessFrame.setVisible(true);
    }

    public void nonPreemptionFrame(JFrame parentFrame) {
        JFrame nonPreemptionFrame = new JFrame("Non Pre-emption");
        nonPreemptionFrame.setSize(600, 350);
        nonPreemptionFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color backgroundColor = Color.decode("#343148");
        Color buttonColor = Color.decode("#D7C49E");
        Color buttonTextColor = Color.BLACK;

        nonPreemptionFrame.getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel();
        panel.setBackground(backgroundColor);
        panel.setLayout(new GridLayout(1, 2, 20, 20));

        JLabel headingLabel = new JLabel("Choose Scheduling Type", SwingConstants.CENTER);
        headingLabel.setForeground(buttonColor);
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 30));
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        Font font = new Font("Arial", Font.BOLD, 20);
        JButton sjfButton = createButton("SJF", buttonColor, buttonTextColor);
        sjfButton.setFont(font);
        JButton priorityButton = createButton("Priority", buttonColor, buttonTextColor);
        priorityButton.setFont(font);

        panel.add(sjfButton);
        panel.add(priorityButton);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nonPreemptionFrame.add(headingLabel, BorderLayout.NORTH);
        nonPreemptionFrame.add(panel, BorderLayout.CENTER);

        sjfButton.addActionListener(e -> {
            showSJFTableNP(nonPreemptionFrame);
        });

        priorityButton.addActionListener(e -> {
            showPTableNP(nonPreemptionFrame);
        });

        nonPreemptionFrame.setLocationRelativeTo(parentFrame);
        nonPreemptionFrame.setVisible(true);
    }

    private void showSJFTableNP(JFrame parentFrame) {
        int n = processCounter;
        int[] completionTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        int[] responseTime = new int[n];
        boolean[] isCompleted = new boolean[n];

        List<String> ganttChart = new ArrayList<>();

        int currentTime = 0;
        int completed = 0;

        while (completed < n) {
            int shortestJob = -1;
            int minBurstTime = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && at[i] <= currentTime && bt[i] < minBurstTime) {
                    shortestJob = i;
                    minBurstTime = bt[i];
                }
            }

            if (shortestJob == -1) {
                int nextArrival = Integer.MAX_VALUE;
                for (int i = 0; i < n; i++) {
                    if (!isCompleted[i]) {
                        nextArrival = Math.min(nextArrival, at[i]);
                    }
                }
                currentTime = Math.max(currentTime, nextArrival);
                ganttChart.add("Idle");
            } else {
                ganttChart.add("P" + shortestJob);
                currentTime += bt[shortestJob];
                completionTime[shortestJob] = currentTime;
                turnaroundTime[shortestJob] = completionTime[shortestJob] - at[shortestJob];
                waitingTime[shortestJob] = turnaroundTime[shortestJob] - bt[shortestJob];
                responseTime[shortestJob] = waitingTime[shortestJob];
                isCompleted[shortestJob] = true;
                completed++;
            }
        }

        Object[][] tableData = new Object[n][7];
        for (int i = 0; i < n; i++) {
            tableData[i][0] = i;
            tableData[i][1] = at[i];
            tableData[i][2] = bt[i];
            tableData[i][3] = completionTime[i];
            tableData[i][4] = turnaroundTime[i];
            tableData[i][5] = waitingTime[i];
            tableData[i][6] = responseTime[i];
        }

        String[] columnNames = {"Process ID", "Arrival Time", "Burst Time", "Completion Time",
                "Turnaround Time", "Waiting Time", "Response Time"};

        JTable table = new JTable(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel ganttPanel = new JPanel();
        ganttPanel.setLayout(new FlowLayout());
        ganttPanel.setBackground(Color.decode("#D7C49E"));

        for (String label : ganttChart) {
            JLabel processLabel = new JLabel(label);
            processLabel.setOpaque(true);
            processLabel.setBackground(Color.decode("#343148"));
            processLabel.setForeground(Color.WHITE);
            processLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            processLabel.setPreferredSize(new Dimension(50, 30));
            processLabel.setHorizontalAlignment(SwingConstants.CENTER);
            ganttPanel.add(processLabel);
        }

        JFrame sjfFrame = new JFrame("SJF Scheduling Table and Gantt Chart");
        sjfFrame.setSize(600, 600);
        sjfFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        sjfFrame.setLayout(new BorderLayout());
        sjfFrame.setLocationRelativeTo(null);

        sjfFrame.add(scrollPane, BorderLayout.NORTH);
        sjfFrame.add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        sjfFrame.getContentPane().setBackground(Color.decode("#D7C49E"));
        sjfFrame.setLocationRelativeTo(parentFrame);
        sjfFrame.setVisible(true);
    }

    private void showPTableNP(JFrame parentFrame) {
        int n = processCounter;
        int[] completionTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        int[] responseTime = new int[n];
        boolean[] isCompleted = new boolean[n];

        List<String> ganttChart = new ArrayList<>();

        int currentTime = 0;
        int completed = 0;

        while (completed < n) {
            int highestPriorityProcess = -1;
            int highestPriority = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && at[i] <= currentTime && prior[i] < highestPriority) {
                    highestPriorityProcess = i;
                    highestPriority = prior[i];
                }
            }

            if (highestPriorityProcess == -1) {
                ganttChart.add("Idle");
                currentTime++;
            } else {
                ganttChart.add("P" + highestPriorityProcess);
                currentTime += bt[highestPriorityProcess];
                completionTime[highestPriorityProcess] = currentTime;
                turnaroundTime[highestPriorityProcess] = completionTime[highestPriorityProcess] - at[highestPriorityProcess];
                waitingTime[highestPriorityProcess] = turnaroundTime[highestPriorityProcess] - bt[highestPriorityProcess];
                responseTime[highestPriorityProcess] = waitingTime[highestPriorityProcess];
                isCompleted[highestPriorityProcess] = true;
                completed++;
            }
        }

        Object[][] tableData = new Object[n][8];
        for (int i = 0; i < n; i++) {
            tableData[i][0] = i;
            tableData[i][1] = at[i];
            tableData[i][2] = bt[i];
            tableData[i][3] = prior[i];
            tableData[i][4] = completionTime[i];
            tableData[i][5] = turnaroundTime[i];
            tableData[i][6] = waitingTime[i];
            tableData[i][7] = responseTime[i];
        }

        String[] columnNames = {
                "Process ID", "Arrival Time", "Burst Time", "Priority",
                "Completion Time", "Turnaround Time", "Waiting Time", "Response Time"
        };

        JTable table = new JTable(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel ganttPanel = new JPanel();
        ganttPanel.setLayout(new FlowLayout());
        ganttPanel.setBackground(Color.decode("#D7C49E"));

        for (String label : ganttChart) {
            JLabel processLabel = new JLabel(label);
            processLabel.setOpaque(true);
            processLabel.setBackground(Color.decode("#343148"));
            processLabel.setForeground(Color.WHITE);
            processLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            processLabel.setPreferredSize(new Dimension(50, 30));
            processLabel.setHorizontalAlignment(SwingConstants.CENTER);
            ganttPanel.add(processLabel);
        }

        JFrame priorityFrame = new JFrame("Priority Scheduling Table and Gantt Chart");
        priorityFrame.setSize(600, 600);
        priorityFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        priorityFrame.setLayout(new BorderLayout());

        priorityFrame.add(scrollPane, BorderLayout.NORTH);
        priorityFrame.add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        priorityFrame.getContentPane().setBackground(Color.decode("#D7C49E"));
        priorityFrame.setLocationRelativeTo(parentFrame);
        priorityFrame.setVisible(true);
    }

    public void preemptionFrame(JFrame parentFrame) {
        JFrame preemptionFrame = new JFrame("Pre-emption");
        preemptionFrame.setSize(600, 350);
        preemptionFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color backgroundColor = Color.decode("#343148");
        Color buttonColor = Color.decode("#D7C49E");
        Color buttonTextColor = Color.BLACK;

        preemptionFrame.getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel();
        panel.setBackground(backgroundColor);
        panel.setLayout(new GridLayout(1, 2, 20, 20));

        JLabel headingLabel = new JLabel("Choose Scheduling Type", SwingConstants.CENTER);
        headingLabel.setForeground(buttonColor);
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 30));
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        Font font = new Font("Arial", Font.BOLD, 20);
        JButton roundRobinButton = createButton("Round Robin", buttonColor, buttonTextColor);
        roundRobinButton.setFont(font);
        JButton sjfButton = createButton("SJF", buttonColor, buttonTextColor);
        sjfButton.setFont(font);

        panel.add(roundRobinButton);
        panel.add(sjfButton);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        preemptionFrame.add(headingLabel, BorderLayout.NORTH);
        preemptionFrame.add(panel, BorderLayout.CENTER);

        sjfButton.addActionListener(e -> {
            JFrame inputFrame = new JFrame("SJF Preemptive Time Quantum");
            inputFrame.setSize(400, 250);
            inputFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            inputFrame.setLayout(null);

            Color backgroundColorSJF = Color.decode("#343148");
            Color buttonColorSJF = Color.decode("#D7C49E");
            Color buttonTextColorSJF = Color.BLACK;

            inputFrame.getContentPane().setBackground(backgroundColorSJF);

            JLabel label = new JLabel("Enter Time Quantum:");
            label.setForeground(buttonColorSJF);
            label.setFont(new Font("Arial", Font.BOLD, 16));
            label.setBounds(50, 40, 300, 25);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            inputFrame.add(label);

            JTextField inputField = new JTextField();
            inputField.setFont(new Font("Arial", Font.PLAIN, 14));
            inputField.setBounds(50, 80, 300, 30);
            inputField.setBorder(BorderFactory.createLineBorder(backgroundColorSJF, 1));
            inputFrame.add(inputField);

            JButton submitButton = new JButton("Submit");
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setBackground(buttonColorSJF);
            submitButton.setForeground(buttonTextColorSJF);
            submitButton.setBounds(150, 130, 100, 40);
            submitButton.setFocusPainted(false);
            submitButton.setBorder(BorderFactory.createLineBorder(backgroundColorSJF, 1));
            inputFrame.add(submitButton);

            submitButton.addActionListener(event -> {
                String timeQuantumStr = inputField.getText();
                if (timeQuantumStr != null && !timeQuantumStr.trim().isEmpty()) {
                    try {
                        int timeQuantum = Integer.parseInt(timeQuantumStr);
                        inputFrame.dispose();
                        showSJFTableP(preemptionFrame, timeQuantum);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(inputFrame, "Invalid input. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(inputFrame, "Time Quantum cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            inputFrame.setLocationRelativeTo(preemptionFrame);
            inputFrame.setVisible(true);
        });

        roundRobinButton.addActionListener(e -> {
            JFrame inputFrame = new JFrame("Round Robin Time Quantum");
            inputFrame.setSize(400, 250);
            inputFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            inputFrame.setLayout(null);

            Color backgroundColorRR = Color.decode("#343148");
            Color buttonColorRR = Color.decode("#D7C49E");
            Color buttonTextColorRR = Color.BLACK;

            inputFrame.getContentPane().setBackground(backgroundColorRR);

            JLabel label = new JLabel("Enter Time Quantum:");
            label.setForeground(buttonColorRR);
            label.setFont(new Font("Arial", Font.BOLD, 16));
            label.setBounds(50, 40, 300, 25);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            inputFrame.add(label);

            JTextField inputField = new JTextField();
            inputField.setFont(new Font("Arial", Font.PLAIN, 14));
            inputField.setBounds(50, 80, 300, 30);
            inputField.setBorder(BorderFactory.createLineBorder(backgroundColorRR, 1));
            inputFrame.add(inputField);

            JButton submitButton = new JButton("Submit");
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setBackground(buttonColorRR);
            submitButton.setForeground(buttonTextColorRR);
            submitButton.setBounds(150, 130, 100, 40);
            submitButton.setFocusPainted(false);
            submitButton.setBorder(BorderFactory.createLineBorder(backgroundColorRR, 1));
            inputFrame.add(submitButton);

            submitButton.addActionListener(event -> {
                String timeQuantumStr = inputField.getText();
                if (timeQuantumStr != null && !timeQuantumStr.trim().isEmpty()) {
                    try {
                        int timeQuantum = Integer.parseInt(timeQuantumStr);
                        inputFrame.dispose();
                        showRRTableP(preemptionFrame, timeQuantum);
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(inputFrame, "Invalid input. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(inputFrame, "Time Quantum cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            inputFrame.setLocationRelativeTo(preemptionFrame);
            inputFrame.setVisible(true);
        });

        preemptionFrame.setLocationRelativeTo(parentFrame);
        preemptionFrame.setVisible(true);
    }

    public void showSJFTableP(JFrame parentFrame, int timeQuantum) {
        int n = processCounter;
        int[] remainingBurstTime = bt.clone();
        int[] completionTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] waitingTime = new int[n];
        int[] responseTime = new int[n];
        boolean[] isCompleted = new boolean[n];
        boolean[] isFirstResponse = new boolean[n];

        List<String> ganttChart = new ArrayList<>();
        int currentTime = 0, completed = 0;

        while (completed < n) {
            int shortestJob = -1;
            int minBurstTime = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!isCompleted[i] && at[i] <= currentTime && remainingBurstTime[i] < minBurstTime) {
                    minBurstTime = remainingBurstTime[i];
                    shortestJob = i;
                }
            }

            if (shortestJob == -1) {
                ganttChart.add("Idle");
                currentTime++;
                continue;
            }

            if (!isFirstResponse[shortestJob]) {
                responseTime[shortestJob] = currentTime - at[shortestJob];
                isFirstResponse[shortestJob] = true;
            }

            int executedTime = Math.min(timeQuantum, remainingBurstTime[shortestJob]);
            for (int i = 0; i < executedTime; i++) {
                ganttChart.add("P" + shortestJob);
            }

            currentTime += executedTime;
            remainingBurstTime[shortestJob] -= executedTime;

            if (remainingBurstTime[shortestJob] == 0) {
                isCompleted[shortestJob] = true;
                completionTime[shortestJob] = currentTime;
                turnaroundTime[shortestJob] = completionTime[shortestJob] - at[shortestJob];
                waitingTime[shortestJob] = turnaroundTime[shortestJob] - bt[shortestJob];
                completed++;
            }
        }

        Object[][] tableData = new Object[n][7];
        for (int i = 0; i < n; i++) {
            tableData[i][0] = i;
            tableData[i][1] = at[i];
            tableData[i][2] = bt[i];
            tableData[i][3] = completionTime[i];
            tableData[i][4] = turnaroundTime[i];
            tableData[i][5] = waitingTime[i];
            tableData[i][6] = responseTime[i];
        }

        String[] columnNames = {
                "Process ID", "Arrival Time", "Burst Time", "Completion Time",
                "Turnaround Time", "Waiting Time", "Response Time"
        };

        JTable table = new JTable(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel ganttPanel = new JPanel();
        ganttPanel.setLayout(new FlowLayout());
        ganttPanel.setBackground(Color.decode("#D7C49E"));

        for (String label : ganttChart) {
            JLabel processLabel = new JLabel(label);
            processLabel.setOpaque(true);
            processLabel.setBackground(Color.decode("#343148"));
            processLabel.setForeground(Color.WHITE);
            processLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            processLabel.setPreferredSize(new Dimension(50, 30));
            processLabel.setHorizontalAlignment(SwingConstants.CENTER);
            ganttPanel.add(processLabel);
        }

        JFrame sjfFrame = new JFrame("Preemptive SJF Scheduling Table and Gantt Chart");
        sjfFrame.setSize(600, 600);
        sjfFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        sjfFrame.setLayout(new BorderLayout());
        sjfFrame.getContentPane().setBackground(Color.decode("#D7C49E"));

        sjfFrame.add(scrollPane, BorderLayout.NORTH);
        sjfFrame.add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        sjfFrame.setLocationRelativeTo(parentFrame);
        sjfFrame.setVisible(true);
    }

    public void showRRTableP(JFrame parentFrame, int timeQuantum) {
        int n = processCounter;
        int[] remainingBurstTime = bt.clone();
        int[] waitingTime = new int[n];
        int[] turnaroundTime = new int[n];
        int[] responseTime = new int[n];
        int[] completionTime = new int[n];
        boolean[] isFirstResponse = new boolean[n];
        int currentTime = 0;
        int completed = 0;

        Queue<Integer> queue = new LinkedList<>();
        List<String> ganttChart = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (at[i] == 0) {
                queue.add(i);
                isFirstResponse[i] = true;
                responseTime[i] = 0;
            }
        }

        while (completed < n) {
            if (queue.isEmpty()) {
                ganttChart.add("Idle");
                currentTime++;
                for (int i = 0; i < n; i++) {
                    if (at[i] <= currentTime && remainingBurstTime[i] > 0 && !queue.contains(i)) {
                        queue.add(i);
                    }
                }
                continue;
            }

            int process = queue.poll();

            if (isFirstResponse[process]) {
                responseTime[process] = currentTime - at[process];
                isFirstResponse[process] = false;
            }

            int executedTime = Math.min(timeQuantum, remainingBurstTime[process]);
            for (int i = 0; i < executedTime; i++) {
                ganttChart.add("P" + process);
            }

            currentTime += executedTime;
            remainingBurstTime[process] -= executedTime;

            for (int i = 0; i < n; i++) {
                if (at[i] <= currentTime && remainingBurstTime[i] > 0 && !queue.contains(i) && i != process) {
                    queue.add(i);
                }
            }

            if (remainingBurstTime[process] > 0) {
                queue.add(process);
            } else {
                completionTime[process] = currentTime;
                turnaroundTime[process] = completionTime[process] - at[process];
                waitingTime[process] = turnaroundTime[process] - bt[process];
                completed++;
            }
        }

        Object[][] tableData = new Object[n][7];
        for (int i = 0; i < n; i++) {
            tableData[i][0] = i;
            tableData[i][1] = at[i];
            tableData[i][2] = bt[i];
            tableData[i][3] = completionTime[i];
            tableData[i][4] = turnaroundTime[i];
            tableData[i][5] = waitingTime[i];
            tableData[i][6] = responseTime[i];
        }

        String[] columnNames = {"Process ID", "Arrival Time", "Burst Time", "Completion Time",
                "Turnaround Time", "Waiting Time", "Response Time"};

        JTable table = new JTable(tableData, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel ganttPanel = new JPanel();
        ganttPanel.setLayout(new FlowLayout());
        ganttPanel.setBackground(Color.decode("#D7C49E"));

        for (String label : ganttChart) {
            JLabel processLabel = new JLabel(label);
            processLabel.setOpaque(true);
            processLabel.setBackground(Color.decode("#343148"));
            processLabel.setForeground(Color.WHITE);
            processLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            processLabel.setPreferredSize(new Dimension(50, 30));
            processLabel.setHorizontalAlignment(SwingConstants.CENTER);
            ganttPanel.add(processLabel);
        }

        JFrame rrFrame = new JFrame("Round Robin Scheduling Table and Gantt Chart");
        rrFrame.setSize(600, 600);
        rrFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        rrFrame.setLayout(new BorderLayout());
        rrFrame.getContentPane().setBackground(Color.decode("#D7C49E"));

        rrFrame.add(scrollPane, BorderLayout.NORTH);
        rrFrame.add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        rrFrame.setLocationRelativeTo(parentFrame);
        rrFrame.setVisible(true);
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton button = new JButton(text);
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        return button;
    }

    private void openMemoryManagementMenu() {
        MemoryManagement memoryManagement = new MemoryManagement();
        memoryManagement.showMemoryManagementMenu();
    }

}

class ProcessControlBlock {
    private int processId;
    private String currentState;
    private String owner;
    private int priority;
    private int arrivalTime;
    private int burstTime;
    private int completionTime;
    private int turnAroundTime;
    private int waitingTime;
    private int responseTime;

    public ProcessControlBlock(int processId) {
        this.processId = processId;
        this.currentState = "New";
        this.owner = "System";
        this.priority = 0;
    }

    public int getProcessId() {
        return processId;
    }

    public String getCurrentState() {
        return currentState;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setBurstTime(int burstTime) {
        this.burstTime = burstTime;
    }

    public int getBurstTime() {
        return burstTime;
    }

    public void setCompletionTime(int completionTime) {
        this.completionTime = completionTime;
    }

    public int getCompletionTime() {
        return completionTime;
    }

    public void setTurnAroundTime(int turnAroundTime) {
        this.turnAroundTime = turnAroundTime;
    }

    public int getTurnAroundTime() {
        return turnAroundTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setResponseTime(int responseTime) {
        this.responseTime = responseTime;
    }

    public int getResponseTime() {
        return responseTime;
    }

    public void setParentId(int processId) {
    }
}

class StartupScreen {
    public StartupScreen(Runnable mainMenuAction) {
        JFrame startupFrame = new JFrame("Welcome to H&A Core");
        startupFrame.setSize(600, 550);
        startupFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        startupFrame.setUndecorated(true);
        startupFrame.getContentPane().setBackground(Color.decode("#D7C49E"));
        startupFrame.setLayout(new BorderLayout());

        JLabel imageLabel = new JLabel(new ImageIcon("H&A.png"));
        JLabel loadingLabel = new JLabel("Loading...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("Arial", Font.BOLD, 18));
        loadingLabel.setForeground(Color.decode("#343148"));

        startupFrame.add(imageLabel, BorderLayout.NORTH);
        startupFrame.add(loadingLabel, BorderLayout.CENTER);

        startupFrame.setLocationRelativeTo(null);
        startupFrame.setVisible(true);

        new Thread(() -> {
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                SwingUtilities.invokeLater(() -> {
                    startupFrame.dispose();
                    mainMenuAction.run();
                });
            }
        }).start();
    }

    public static void main(String[] args) {
        new ProcessManagement().start();
    }

}