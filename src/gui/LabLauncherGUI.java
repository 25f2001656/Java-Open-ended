package gui;

import common.LabOutput;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import lab1.Point2DDemo;
import lab2.EmployeePaySlipDemo;
import lab3.ShapePolymorphismDemo;
import lab4.pkg2.AccessSpecifierDemo;
import lab5.ResizableDemo;
import lab6.JobApplicationDemo;
import lab7.MultiThreadDemo;
import lab8.ProducerConsumerDemo;
import lab9.ElectricityBillDemo;

/**
 * Main Java Swing GUI Launcher with 9 buttons—one for each laboratory program.
 * Executes each selected program on a worker thread and streams output to the GUI console.
 */
public class LabLauncherGUI extends JFrame {
    private final JTextArea outputArea;
    private final JLabel statusLabel;
    private volatile Thread activeWorker;

    public LabLauncherGUI() {
        super("Java Laboratory Programs Launcher (9 Labs)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 640);
        setMinimumSize(new Dimension(820, 520));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(30, 41, 59));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel titleLabel = new JLabel("Java OOP & Multithreading Lab Suite");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        JLabel subtitleLabel = new JLabel("Select any of the 9 lab programs below to execute and view output");
        subtitleLabel.setForeground(new Color(203, 213, 225));
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(subtitleLabel, BorderLayout.SOUTH);
        add(headerPanel, BorderLayout.NORTH);

        // Left Panel: 9 Lab Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(9, 1, 6, 8));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 4));
        buttonPanel.setPreferredSize(new Dimension(290, 0));

        String[] buttonLabels = {
            "1. 2D Plane Points (Overloading)",
            "2. Employee Pay Slip (Inheritance)",
            "3. Shape Area (Polymorphism)",
            "4. Access Specifiers (Packages)",
            "5. Resizable Rectangle (Interface)",
            "6. Job Application (Exceptions)",
            "7. Random / Square / Cube (3 Threads)",
            "8. Producer-Consumer (wait/notify)",
            "9. Electricity Bill (File I/O)"
        };

        for (int i = 0; i < buttonLabels.length; i++) {
            final int labNumber = i + 1;
            JButton btn = new JButton(buttonLabels[i]);
            btn.setFont(new Font("SansSerif", Font.BOLD, 13));
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(JButton.LEFT);
            btn.addActionListener(e -> executeLab(labNumber, buttonLabels[labNumber - 1]));
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.WEST);

        // Center Panel: Output Console
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setBackground(new Color(15, 23, 42));
        outputArea.setForeground(new Color(226, 232, 240));
        outputArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outputArea.setText("Ready. Click any lab button on the left to run a program.\n\n");

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Program Output"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel: Status + Controls
        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 10, 12));
        statusLabel = new JLabel("Status: Idle");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JPanel controlButtons = new JPanel();
        JButton stopBtn = new JButton("Stop Running Lab");
        stopBtn.addActionListener(e -> stopActiveWorker());
        JButton clearBtn = new JButton("Clear Output");
        clearBtn.addActionListener(e -> outputArea.setText(""));
        controlButtons.add(stopBtn);
        controlButtons.add(clearBtn);

        bottomPanel.add(statusLabel, BorderLayout.WEST);
        bottomPanel.add(controlButtons, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private LabOutput createGuiOutput() {
        return new LabOutput() {
            @Override
            public void print(String text) {
                SwingUtilities.invokeLater(() -> {
                    outputArea.append(text);
                    outputArea.setCaretPosition(outputArea.getDocument().getLength());
                });
            }

            @Override
            public void println(String text) {
                print(text + "\n");
            }
        };
    }

    private void stopActiveWorker() {
        Thread worker = activeWorker;
        if (worker != null && worker.isAlive()) {
            worker.interrupt();
            statusLabel.setText("Status: Stopping active program...");
        }
    }

    private void executeLab(int labNumber, String label) {
        if (activeWorker != null && activeWorker.isAlive()) {
            activeWorker.interrupt();
        }

        LabOutput out = createGuiOutput();
        statusLabel.setText("Status: Running " + label);

        activeWorker = new Thread(() -> {
            try {
                switch (labNumber) {
                    case 1: Point2DDemo.run(out, this); break;
                    case 2: EmployeePaySlipDemo.run(out, this); break;
                    case 3: ShapePolymorphismDemo.run(out, this); break;
                    case 4: AccessSpecifierDemo.run(out); break;
                    case 5: ResizableDemo.run(out, this); break;
                    case 6: JobApplicationDemo.run(out, this); break;
                    case 7: MultiThreadDemo.run(out); break;
                    case 8: ProducerConsumerDemo.run(out); break;
                    case 9: ElectricityBillDemo.run(out, this); break;
                    default: out.println("Unknown lab number.");
                }
            } finally {
                SwingUtilities.invokeLater(() -> statusLabel.setText("Status: Idle (Last run: " + label + ")"));
            }
        }, "LabWorker-" + labNumber);
        activeWorker.start();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new LabLauncherGUI().setVisible(true));
    }
}
