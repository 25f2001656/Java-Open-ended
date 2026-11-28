package lab9;

import common.LabOutput;
import java.awt.Component;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Lab 9: Accept N consumer details, write to a text file, read back from the file,
 * calculate Electricity Bill based on Domestic/Commercial tariff slabs, and display.
 */
public class ElectricityBillDemo {
    private static final String DATA_FILE = "eb_consumers.txt";

    private static double calculateBill(int units, String type) {
        double amount = 0.0;
        if ("Domestic".equalsIgnoreCase(type)) {
            if (units <= 100) {
                amount = units * 1.0;
            } else if (units <= 200) {
                amount = 100 * 1.0 + (units - 100) * 2.50;
            } else if (units <= 500) {
                amount = 100 * 1.0 + 100 * 2.50 + (units - 200) * 4.0;
            } else {
                amount = 100 * 1.0 + 100 * 2.50 + 300 * 4.0 + (units - 500) * 6.0;
            }
        } else { // Commercial
            if (units <= 100) {
                amount = units * 2.0;
            } else if (units <= 200) {
                amount = 100 * 2.0 + (units - 100) * 4.50;
            } else if (units <= 500) {
                amount = 100 * 2.0 + 100 * 4.50 + (units - 200) * 6.0;
            } else {
                amount = 100 * 2.0 + 100 * 4.50 + 300 * 6.0 + (units - 500) * 7.0;
            }
        }
        return amount;
    }

    public static void run(LabOutput out, Component parent) {
        out.println("=== Lab 9: Electricity Bill Calculation (File I/O) ===");

        String countInput = JOptionPane.showInputDialog(
            parent, "Enter number of consumers (N):", "2"
        );
        if (countInput == null) {
            out.println("Execution cancelled by user.\n");
            return;
        }

        int n;
        try {
            n = Integer.parseInt(countInput.trim());
            if (n <= 0) {
                out.println("Error: Number of consumers must be positive.\n");
                return;
            }
        } catch (NumberFormatException ex) {
            out.println("Error: Invalid number of consumers.\n");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (int i = 1; i <= n; i++) {
                JTextField cNoField = new JTextField("EB100" + i);
                JTextField cNameField = new JTextField("Consumer " + i);
                JTextField prevField = new JTextField("1200");
                JTextField currField = new JTextField(i % 2 == 1 ? "1450" : "1580");
                JComboBox<String> typeBox = new JComboBox<>(new String[]{"Domestic", "Commercial"});
                if (i % 2 == 0) typeBox.setSelectedIndex(1);

                JPanel panel = new JPanel(new GridLayout(5, 2, 6, 6));
                panel.add(new JLabel("Consumer Number:"));
                panel.add(cNoField);
                panel.add(new JLabel("Consumer Name:"));
                panel.add(cNameField);
                panel.add(new JLabel("Previous Month Reading:"));
                panel.add(prevField);
                panel.add(new JLabel("Current Month Reading:"));
                panel.add(currField);
                panel.add(new JLabel("Connection Type:"));
                panel.add(typeBox);

                int res = JOptionPane.showConfirmDialog(
                    parent, panel, "Lab 9 - Consumer " + i + " of " + n,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
                );
                if (res != JOptionPane.OK_OPTION) {
                    out.println("Execution cancelled by user.\n");
                    return;
                }

                String cNo = cNoField.getText().trim().replace("|", "");
                String cName = cNameField.getText().trim().replace("|", "");
                int prev = Integer.parseInt(prevField.getText().trim());
                int curr = Integer.parseInt(currField.getText().trim());
                String type = (String) typeBox.getSelectedItem();

                if (curr < prev) {
                    out.println("Error for Consumer " + cNo + ": Current reading cannot be less than previous reading.\n");
                    return;
                }

                writer.write(cNo + "|" + cName + "|" + prev + "|" + curr + "|" + type);
                writer.newLine();
            }
        } catch (NumberFormatException ex) {
            out.println("Error: Readings must be valid integers.\n");
            return;
        } catch (IOException ex) {
            out.println("File Write Error: " + ex.getMessage() + "\n");
            return;
        }

        out.println("Saved " + n + " consumer record(s) to '" + DATA_FILE + "'.");
        out.println("Reading from '" + DATA_FILE + "' and computing bills...\n");
        out.println(String.format("%-10s %-18s %-8s %-8s %-8s %-12s %-10s",
                "Cons.No", "Name", "Prev", "Curr", "Units", "Type", "Bill (Rs.)"));
        out.println("-------------------------------------------------------------------------------");

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String cNo = parts[0];
                    String cName = parts[1];
                    int prev = Integer.parseInt(parts[2]);
                    int curr = Integer.parseInt(parts[3]);
                    String type = parts[4];
                    int units = curr - prev;
                    double bill = calculateBill(units, type);

                    out.println(String.format("%-10s %-18s %-8d %-8d %-8d %-12s Rs. %.2f",
                            cNo, cName, prev, curr, units, type, bill));
                }
            }
            out.println("");
        } catch (IOException ex) {
            out.println("File Read Error: " + ex.getMessage() + "\n");
        }
    }
}
