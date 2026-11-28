package lab6;

import common.LabOutput;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Lab 6: User-defined exceptions TooEarlyToApply & TooLateToApply
 * demonstrating try, catch, throw, throws, and finally.
 */
class TooEarlyToApply extends Exception {
    public TooEarlyToApply(String message) {
        super(message);
    }
}

class TooLateToApply extends Exception {
    public TooLateToApply(String message) {
        super(message);
    }
}

public class JobApplicationDemo {
    private static void validateApplication(String name, String role, int age, LabOutput out)
            throws TooEarlyToApply, TooLateToApply {
        if (age < 18) {
            throw new TooEarlyToApply("Age " + age + " is below 18. Minimum eligible age is 18.");
        }
        if (age > 40) {
            throw new TooLateToApply("Age " + age + " is above 40. Maximum eligible age is 40.");
        }
        out.println("Application ACCEPTED!");
        out.println("  Applicant Name : " + name);
        out.println("  Role Applied   : " + role);
        out.println("  Age            : " + age);
    }

    public static void run(LabOutput out, Component parent) {
        out.println("=== Lab 6: Job Application Exception Handling ===");

        JTextField nameField = new JTextField("Rohan Shetty");
        JTextField roleField = new JTextField("Software Engineer");
        JTextField ageField = new JTextField("22");

        JPanel panel = new JPanel(new GridLayout(3, 2, 6, 6));
        panel.add(new JLabel("Applicant Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Role Looking For:"));
        panel.add(roleField);
        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        int res = JOptionPane.showConfirmDialog(
            parent, panel, "Lab 6 - Job Application Details",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        if (res != JOptionPane.OK_OPTION) {
            out.println("Execution cancelled by user.\n");
            return;
        }

        try {
            String name = nameField.getText().trim();
            String role = roleField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());

            validateApplication(name, role, age, out);
        } catch (TooEarlyToApply | TooLateToApply ex) {
            out.println("Application REJECTED (" + ex.getClass().getSimpleName() + "): " + ex.getMessage());
        } catch (NumberFormatException ex) {
            out.println("Input Error: Please enter a valid integer for Age.");
        } finally {
            out.println("[finally block] Application processing completed.\n");
        }
    }
}
