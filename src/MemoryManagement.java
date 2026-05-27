import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;

public class MemoryManagement {

    public void showMemoryManagementMenu() {
        JFrame memoryFrame = new JFrame("Memory Management");
        memoryFrame.setSize(600, 350);
        memoryFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color backgroundColor = Color.decode("#343148");
        Color buttonColor = Color.decode("#D7C49E");
        Color buttonTextColor = Color.BLACK;

        memoryFrame.getContentPane().setBackground(backgroundColor);

        JPanel panel = new JPanel();
        panel.setBackground(backgroundColor);
        panel.setLayout(new GridLayout(1, 2, 20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel headingLabel = new JLabel("Choose Page Replacement Algorithm", SwingConstants.CENTER);
        headingLabel.setForeground(buttonColor);
        headingLabel.setFont(new Font("Helvetica", Font.BOLD, 30));
        headingLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        Font font = new Font("Arial", Font.BOLD, 20);
        JButton lruButton = createButton("LRU", buttonColor, buttonTextColor);
        lruButton.setFont(font);
        JButton fifoButton = createButton("FIFO", buttonColor, buttonTextColor);
        fifoButton.setFont(font);

        panel.add(lruButton);
        panel.add(fifoButton);

        memoryFrame.add(headingLabel, BorderLayout.NORTH);
        memoryFrame.add(panel, BorderLayout.CENTER);

        // Action listeners for buttons
        lruButton.addActionListener(e -> openLRUSimulation());
        fifoButton.addActionListener(e -> openFIFOSimulation());


        memoryFrame.setLocationRelativeTo(null);
        memoryFrame.setVisible(true);
    }

    private JButton createButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        return button;
    }

    private void openLRUSimulation() {
        SwingUtilities.invokeLater(() -> {
            LRUSimulation frame = new LRUSimulation();
            frame.setLocationRelativeTo(null); // Center the frame
            frame.setVisible(true);
        });
    }

    static class LRUSimulation extends JFrame {

        private int pageSize;
        private int memorySize;
        private int numPages;
        private int pageFaults = 0;
        private LinkedList<Integer> memoryFrames = new LinkedList<>();
        private JTextField memoryInputField, pageInputField;
        private JTextArea resultArea;

        public LRUSimulation() {
            setTitle("Memory Management - Least Frequently Used (LRU)");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setSize(600, 550);
            getContentPane().setBackground(Color.decode("#D7C49E"));
            setLayout(new BorderLayout());

            JPanel inputPanel = new JPanel();
            inputPanel.setBackground(Color.decode("#D7C49E"));
            inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

            JLabel memoryLabel = createLabel("Memory Size (KB):");
            memoryInputField = createTextField();

            JLabel pageSizeLabel = createLabel("Page Size (KB):");
            pageInputField = createTextField();

            JButton startButton = createButton("Start Simulation", Color.decode("#343148"), Color.WHITE);

            inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            inputPanel.add(memoryLabel);
            inputPanel.add(memoryInputField);
            inputPanel.add(pageSizeLabel);
            inputPanel.add(pageInputField);
            inputPanel.add(new JLabel());
            inputPanel.add(startButton);

            resultArea = new JTextArea();
            resultArea.setEditable(false);
            resultArea.setBackground(Color.decode("#FFF8DC"));
            resultArea.setForeground(Color.BLACK);
            resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            JScrollPane scrollPane = new JScrollPane(resultArea);

            startButton.addActionListener(new StartSimulationListener());

            add(inputPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }

        private JLabel createLabel(String text) {
            JLabel label = new JLabel(text);
            label.setForeground(Color.decode("#343148"));
            label.setFont(new Font("Arial", Font.BOLD, 14));
            return label;
        }

        private JTextField createTextField() {
            JTextField textField = new JTextField();
            textField.setFont(new Font("Arial", Font.PLAIN, 14));
            textField.setBorder(BorderFactory.createLineBorder(Color.decode("#343148")));
            return textField;
        }

        private JButton createButton(String text, Color bgColor, Color fgColor) {
            JButton button = new JButton(text);
            button.setBackground(bgColor);
            button.setForeground(fgColor);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            return button;
        }

        private class StartSimulationListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    memorySize = Integer.parseInt(memoryInputField.getText());
                    pageSize = Integer.parseInt(pageInputField.getText());
                    numPages = memorySize / pageSize;

                    if (pageSize <= 0 || memorySize <= 0) {
                        throw new NumberFormatException();
                    }

                    resultArea.setText("Simulation Started...\n");
                    resultArea.append("Memory Size: " + memorySize + " KB\n");
                    resultArea.append("Page Size: " + pageSize + " KB\n");
                    resultArea.append("Number of Frames: " + numPages + "\n\n");

                    simulateLRU();
                } catch (NumberFormatException ex) {
                    showErrorFrame("Please enter valid positive numbers for Memory and Page size.");
                }
            }
        }

        private void simulateLRU() {
            JFrame inputFrame = new JFrame("Page Request Input");
            inputFrame.setSize(400, 250);
            inputFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            inputFrame.setLayout(null);

            Color backgroundColor = Color.decode("#343148");
            Color labelColor = Color.decode("#D7C49E");
            Color textFieldBackgroundColor = Color.decode("#D7C49E");
            Color textFieldTextColor = Color.decode("#343148");

            inputFrame.getContentPane().setBackground(backgroundColor);

            JLabel label = new JLabel("Enter Page Requests (Seperated by comma):");
            label.setForeground(labelColor);
            label.setFont(new Font("Arial", Font.BOLD, 16));
            label.setBounds(20, 40, 360, 25);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            inputFrame.add(label);

            JTextField inputField = new JTextField();
            inputField.setFont(new Font("Arial", Font.PLAIN, 14));
            inputField.setBackground(textFieldBackgroundColor);
            inputField.setForeground(textFieldTextColor);
            inputField.setBorder(BorderFactory.createLineBorder(backgroundColor));
            inputField.setBounds(50, 80, 300, 30);
            inputFrame.add(inputField);

            JButton submitButton = new JButton("Submit");
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setBackground(labelColor);
            submitButton.setForeground(textFieldTextColor);
            submitButton.setBounds(150, 130, 100, 40);
            submitButton.setFocusPainted(false);
            submitButton.setBorder(BorderFactory.createLineBorder(backgroundColor));
            inputFrame.add(submitButton);

            submitButton.addActionListener(e -> {
                String pageRequestInput = inputField.getText();

                if (pageRequestInput == null || pageRequestInput.isEmpty()) {
                    resultArea.append("No page requests entered. Simulation aborted.\n");
                    inputFrame.dispose();
                    return;
                }

                inputFrame.dispose();

                String[] pageRequests = pageRequestInput.split(",");
                pageFaults = 0;

                resultArea.append("Page Requests: ");
                for (String req : pageRequests) {
                    resultArea.append(req + " ");
                }
                resultArea.append("\n");

                for (String req : pageRequests) {
                    int page = Integer.parseInt(req.trim());
                    if (!memoryFrames.contains(page)) {
                        if (memoryFrames.size() < numPages) {
                            memoryFrames.add(page);
                        } else {
                            memoryFrames.removeFirst();
                            memoryFrames.add(page);
                        }
                        pageFaults++;
                        updateMemoryFrames(page, true);
                    } else {
                        memoryFrames.remove((Integer) page);
                        memoryFrames.add(page);
                        updateMemoryFrames(page, false);
                    }
                }

                resultArea.append("\nSimulation Complete!\n");
                resultArea.append("Total Page Faults: " + pageFaults + "\n");
                resultArea.append("Page Fault Rate: " + (pageFaults * 100.0 / pageRequests.length) + "%\n");
            });

            inputFrame.setLocationRelativeTo(null);
            inputFrame.setVisible(true);
        }

        private void updateMemoryFrames(int page, boolean isPageFault) {
            resultArea.append("\nMemory Frames: ");
            for (int frame : memoryFrames) {
                resultArea.append(frame + " ");
            }
            if (isPageFault) {
                resultArea.append(" <- Page Fault\n");
            } else {
                resultArea.append(" <- Page Hit\n");
            }
        }
        public void showErrorFrame(String message) {
            JFrame errorFrame = new JFrame("Input Error");
            errorFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            errorFrame.setLayout(new BorderLayout(10, 10));

            Color backgroundColor = Color.decode("#343148");
            Color labelColor = Color.decode("#D7C49E");

            errorFrame.getContentPane().setBackground(backgroundColor);

            JLabel errorMessageLabel = new JLabel(message);
            errorMessageLabel.setForeground(labelColor);
            errorMessageLabel.setFont(new Font("Arial", Font.BOLD, 14));
            errorMessageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            errorMessageLabel.setPreferredSize(new Dimension(Math.max(350, errorMessageLabel.getPreferredSize().width), 40));

            JButton okButton = new JButton("OK");
            okButton.setFont(new Font("Arial", Font.BOLD, 14));
            okButton.setBackground(labelColor);
            okButton.setForeground(backgroundColor);
            okButton.setFocusPainted(false);

            okButton.addActionListener(e -> errorFrame.dispose());

            JPanel panel = new JPanel();
            panel.setBackground(backgroundColor);
            panel.setLayout(new FlowLayout(FlowLayout.CENTER));
            panel.add(okButton);

            errorFrame.add(errorMessageLabel, BorderLayout.CENTER);
            errorFrame.add(panel, BorderLayout.SOUTH);

            errorFrame.pack();
            errorFrame.setLocationRelativeTo(null);
            errorFrame.setVisible(true);
        }
    }


    private void openFIFOSimulation() {
        SwingUtilities.invokeLater(() -> {
            FIFOSimulation frame = new FIFOSimulation();
            frame.setLocationRelativeTo(null); // Center the frame
            frame.setVisible(true);
        });
    }

    static class FIFOSimulation extends JFrame {

        private int pageSize;
        private int memorySize;
        private int numPages;
        private int pageFaults = 0;
        private LinkedList<Integer> memoryFrames = new LinkedList<>();
        private JTextField memoryInputField, pageInputField;
        private JTextArea resultArea;

        public FIFOSimulation() {
            setTitle("Memory Management - First In First Out (FIFO)");
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            setSize(600, 550);
            getContentPane().setBackground(Color.decode("#D7C49E"));
            setLayout(new BorderLayout());

            JPanel inputPanel = new JPanel();
            inputPanel.setBackground(Color.decode("#D7C49E"));
            inputPanel.setLayout(new GridLayout(3, 2, 10, 10));

            JLabel memoryLabel = createLabel("Memory Size (KB):");
            memoryInputField = createTextField();

            JLabel pageSizeLabel = createLabel("Page Size (KB):");
            pageInputField = createTextField();

            JButton startButton = createButton("Start Simulation", Color.decode("#343148"), Color.WHITE);

            inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            inputPanel.add(memoryLabel);
            inputPanel.add(memoryInputField);
            inputPanel.add(pageSizeLabel);
            inputPanel.add(pageInputField);
            inputPanel.add(new JLabel());
            inputPanel.add(startButton);

            resultArea = new JTextArea();
            resultArea.setEditable(false);
            resultArea.setBackground(Color.decode("#FFF8DC"));
            resultArea.setForeground(Color.BLACK);
            resultArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            JScrollPane scrollPane = new JScrollPane(resultArea);

            startButton.addActionListener(new StartSimulationListener());

            add(inputPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
        }

        private JLabel createLabel(String text) {
            JLabel label = new JLabel(text);
            label.setForeground(Color.decode("#343148"));
            label.setFont(new Font("Arial", Font.BOLD, 14));
            return label;
        }

        private JTextField createTextField() {
            JTextField textField = new JTextField();
            textField.setFont(new Font("Arial", Font.PLAIN, 14));
            textField.setBorder(BorderFactory.createLineBorder(Color.decode("#343148")));
            return textField;
        }

        private JButton createButton(String text, Color bgColor, Color fgColor) {
            JButton button = new JButton(text);
            button.setBackground(bgColor);
            button.setForeground(fgColor);
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            return button;
        }

        private class StartSimulationListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    memorySize = Integer.parseInt(memoryInputField.getText());
                    pageSize = Integer.parseInt(pageInputField.getText());
                    numPages = memorySize / pageSize;

                    if (pageSize <= 0 || memorySize <= 0) {
                        throw new NumberFormatException();
                    }

                    resultArea.setText("Simulation Started...\n");
                    resultArea.append("Memory Size: " + memorySize + " KB\n");
                    resultArea.append("Page Size: " + pageSize + " KB\n");
                    resultArea.append("Number of Frames: " + numPages + "\n\n");

                    simulateFIFO();
                } catch (NumberFormatException ex) {
                    showErrorFrame("Please enter valid positive numbers for Memory and Page size.");
                }
            }
        }

        private void simulateFIFO() {
            JFrame inputFrame = new JFrame("Page Request Input");
            inputFrame.setSize(400, 250);
            inputFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            inputFrame.setLayout(null);

            Color backgroundColor = Color.decode("#343148");
            Color labelColor = Color.decode("#D7C49E");
            Color textFieldBackgroundColor = Color.decode("#D7C49E");
            Color textFieldTextColor = Color.decode("#343148");

            inputFrame.getContentPane().setBackground(backgroundColor);

            JLabel label = new JLabel("Enter Page Requests (Separated by comma):");
            label.setForeground(labelColor);
            label.setFont(new Font("Arial", Font.BOLD, 16));
            label.setBounds(20, 40, 360, 25);
            label.setHorizontalAlignment(SwingConstants.CENTER);
            inputFrame.add(label);

            JTextField inputField = new JTextField();
            inputField.setFont(new Font("Arial", Font.PLAIN, 14));
            inputField.setBackground(textFieldBackgroundColor);
            inputField.setForeground(textFieldTextColor);
            inputField.setBorder(BorderFactory.createLineBorder(backgroundColor));
            inputField.setBounds(50, 80, 300, 30);
            inputFrame.add(inputField);

            JButton submitButton = new JButton("Submit");
            submitButton.setFont(new Font("Arial", Font.BOLD, 14));
            submitButton.setBackground(labelColor);
            submitButton.setForeground(textFieldTextColor);
            submitButton.setBounds(150, 130, 100, 40);
            submitButton.setFocusPainted(false);
            submitButton.setBorder(BorderFactory.createLineBorder(backgroundColor));
            inputFrame.add(submitButton);

            submitButton.addActionListener(e -> {
                String pageRequestInput = inputField.getText();

                if (pageRequestInput == null || pageRequestInput.isEmpty()) {
                    resultArea.append("No page requests entered. Simulation aborted.\n");
                    inputFrame.dispose();
                    return;
                }

                inputFrame.dispose();

                String[] pageRequests = pageRequestInput.split(",");
                pageFaults = 0;

                resultArea.append("Page Requests: ");
                for (String req : pageRequests) {
                    resultArea.append(req + " ");
                }
                resultArea.append("\n");

                for (String req : pageRequests) {
                    int page = Integer.parseInt(req.trim());
                    if (!memoryFrames.contains(page)) {
                        if (memoryFrames.size() < numPages) {
                            memoryFrames.add(page);
                        } else {
                            memoryFrames.removeFirst();
                            memoryFrames.add(page);
                        }
                        pageFaults++;
                        updateMemoryFrames(page, true);
                    } else {
                        updateMemoryFrames(page, false);
                    }
                }

                resultArea.append("\nSimulation Complete!\n");
                resultArea.append("Total Page Faults: " + pageFaults + "\n");
                resultArea.append("Page Fault Rate: " + (pageFaults * 100.0 / pageRequests.length) + "%\n");
            });

            inputFrame.setLocationRelativeTo(null);
            inputFrame.setVisible(true);
        }

        private void updateMemoryFrames(int page, boolean isPageFault) {
            resultArea.append("\nMemory Frames: ");
            for (int frame : memoryFrames) {
                resultArea.append(frame + " ");
            }
            if (isPageFault) {
                resultArea.append(" <- Page Fault\n");
            } else {
                resultArea.append(" <- Page Hit\n");
            }
        }

        public void showErrorFrame(String message) {
            JFrame errorFrame = new JFrame("Input Error");
            errorFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            errorFrame.setLayout(new BorderLayout(10, 10));

            Color backgroundColor = Color.decode("#343148");
            Color labelColor = Color.decode("#D7C49E");

            errorFrame.getContentPane().setBackground(backgroundColor);

            JLabel errorMessageLabel = new JLabel(message);
            errorMessageLabel.setForeground(labelColor);
            errorMessageLabel.setFont(new Font("Arial", Font.BOLD, 14));
            errorMessageLabel.setHorizontalAlignment(SwingConstants.CENTER);

            errorMessageLabel.setPreferredSize(new Dimension(Math.max(350, errorMessageLabel.getPreferredSize().width), 40));

            JButton okButton = new JButton("OK");
            okButton.setFont(new Font("Arial", Font.BOLD, 14));
            okButton.setBackground(labelColor);
            okButton.setForeground(backgroundColor);
            okButton.setFocusPainted(false);

            okButton.addActionListener(e -> errorFrame.dispose());

            JPanel panel = new JPanel();
            panel.setBackground(backgroundColor);
            panel.setLayout(new FlowLayout(FlowLayout.CENTER));
            panel.add(okButton);

            errorFrame.add(errorMessageLabel, BorderLayout.CENTER);
            errorFrame.add(panel, BorderLayout.SOUTH);

            errorFrame.pack();
            errorFrame.setLocationRelativeTo(null);
            errorFrame.setVisible(true);
        }
    }


    public static void main(String[] args) {
        MemoryManagement memoryManagement = new MemoryManagement();
        memoryManagement.showMemoryManagementMenu();
    }

}
