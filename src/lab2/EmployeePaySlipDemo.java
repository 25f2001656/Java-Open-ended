package lab2;

import common.LabOutput;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Lab 2: Employee Pay Slip generation using Inheritance.
 */
class Employee {
    protected String empName;
    protected String empId;
    protected String address;
    protected String mailId;
    protected String mobileNo;
    protected double basicPay;

    public Employee(String empName, String empId, String address,
                    String mailId, String mobileNo, double basicPay) {
        this.empName = empName;
        this.empId = empId;
        this.address = address;
        this.mailId = mailId;
        this.mobileNo = mobileNo;
        this.basicPay = basicPay;
    }

    protected void printPaySlip(String designation, double daRate, LabOutput out) {
        double da = basicPay * daRate;
        double hra = basicPay * 0.10;
        double pf = basicPay * 0.12;
        double staffClubFund = basicPay * 0.001;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - (pf + staffClubFund);

        out.println("--------------------------------------------------");
        out.println("                EMPLOYEE PAY SLIP                 ");
        out.println("--------------------------------------------------");
        out.println("Designation     : " + designation);
        out.println("Employee Name   : " + empName);
        out.println("Employee ID     : " + empId);
        out.println("Address         : " + address);
        out.println("Mail ID         : " + mailId);
        out.println("Mobile No       : " + mobileNo);
        out.println("--------------------------------------------------");
        out.println(String.format("Basic Pay (BP)  : Rs. %.2f", basicPay));
        out.println(String.format("DA (%.0f%%)        : Rs. %.2f", daRate * 100, da));
        out.println(String.format("HRA (10%%)       : Rs. %.2f", hra));
        out.println(String.format("PF (12%%)        : Rs. %.2f", pf));
        out.println(String.format("Staff Club (0.1%%): Rs. %.2f", staffClubFund));
        out.println("--------------------------------------------------");
        out.println(String.format("Gross Salary    : Rs. %.2f", grossSalary));
        out.println(String.format("Net Salary      : Rs. %.2f", netSalary));
        out.println("--------------------------------------------------\n");
    }
}

class Professor extends Employee {
    public Professor(String empName, String empId, String address,
                     String mailId, String mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo, basicPay);
    }

    public void generatePaySlip(LabOutput out) {
        printPaySlip("Professor", 0.97, out);
    }
}

class AssociateProfessor extends Employee {
    public AssociateProfessor(String empName, String empId, String address,
                              String mailId, String mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo, basicPay);
    }

    public void generatePaySlip(LabOutput out) {
        printPaySlip("Associate Professor", 0.70, out);
    }
}

class AssistantProfessor extends Employee {
    public AssistantProfessor(String empName, String empId, String address,
                              String mailId, String mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo, basicPay);
    }

    public void generatePaySlip(LabOutput out) {
        printPaySlip("Assistant Professor", 0.60, out);
    }
}

public class EmployeePaySlipDemo {
    public static void run(LabOutput out, Component parent) {
        out.println("=== Lab 2: Employee Pay Slip Generation ===");

        String[] roles = {"Professor", "Associate Professor", "Assistant Professor"};
        JComboBox<String> roleBox = new JComboBox<>(roles);
        JTextField nameField = new JTextField("Dr. Ananya Rao");
        JTextField idField = new JTextField("EMP1042");
        JTextField addrField = new JTextField("Mangaluru, Karnataka");
        JTextField mailField = new JTextField("ananya.rao@college.edu");
        JTextField mobileField = new JTextField("9876543210");
        JTextField bpField = new JTextField("75000");

        JPanel panel = new JPanel(new GridLayout(7, 2, 6, 6));
        panel.add(new JLabel("Designation:"));
        panel.add(roleBox);
        panel.add(new JLabel("Employee Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Employee ID:"));
        panel.add(idField);
        panel.add(new JLabel("Address:"));
        panel.add(addrField);
        panel.add(new JLabel("Mail ID:"));
        panel.add(mailField);
        panel.add(new JLabel("Mobile No:"));
        panel.add(mobileField);
        panel.add(new JLabel("Basic Pay (BP):"));
        panel.add(bpField);

        int result = JOptionPane.showConfirmDialog(
            parent, panel, "Lab 2 - Enter Employee Details",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        if (result != JOptionPane.OK_OPTION) {
            out.println("Execution cancelled by user.\n");
            return;
        }

        try {
            String role = (String) roleBox.getSelectedItem();
            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String addr = addrField.getText().trim();
            String mail = mailField.getText().trim();
            String mobile = mobileField.getText().trim();
            double bp = Double.parseDouble(bpField.getText().trim());

            if ("Professor".equals(role)) {
                new Professor(name, id, addr, mail, mobile, bp).generatePaySlip(out);
            } else if ("Associate Professor".equals(role)) {
                new AssociateProfessor(name, id, addr, mail, mobile, bp).generatePaySlip(out);
            } else {
                new AssistantProfessor(name, id, addr, mail, mobile, bp).generatePaySlip(out);
            }
        } catch (NumberFormatException ex) {
            out.println("Error: Basic Pay must be a valid number.\n");
        }
    }
}
