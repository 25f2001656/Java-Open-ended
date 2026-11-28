package lab5;

import common.LabOutput;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Lab 5: Resizable interface and Rectangle implementation.
 */
interface Resizable {
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void resizeWidth(int width) {
        this.width = width;
    }

    @Override
    public void resizeHeight(int height) {
        this.height = height;
    }

    public void display(String label, LabOutput out) {
        out.println(label + " -> Width: " + width + ", Height: " + height
                    + ", Area: " + (width * height));
    }
}

public class ResizableDemo {
    public static void run(LabOutput out, Component parent) {
        out.println("=== Lab 5: Resizable Interface ===");

        JTextField initW = new JTextField("10");
        JTextField initH = new JTextField("20");
        JTextField newW = new JTextField("35");
        JTextField newH = new JTextField("50");

        JPanel panel = new JPanel(new GridLayout(4, 2, 6, 6));
        panel.add(new JLabel("Initial Width:"));
        panel.add(initW);
        panel.add(new JLabel("Initial Height:"));
        panel.add(initH);
        panel.add(new JLabel("New Width:"));
        panel.add(newW);
        panel.add(new JLabel("New Height:"));
        panel.add(newH);

        int res = JOptionPane.showConfirmDialog(
            parent, panel, "Lab 5 - Enter Rectangle Dimensions",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        if (res != JOptionPane.OK_OPTION) {
            out.println("Execution cancelled by user.\n");
            return;
        }

        try {
            int w1 = Integer.parseInt(initW.getText().trim());
            int h1 = Integer.parseInt(initH.getText().trim());
            int w2 = Integer.parseInt(newW.getText().trim());
            int h2 = Integer.parseInt(newH.getText().trim());

            Rectangle rect = new Rectangle(w1, h1);
            rect.display("Before Resize", out);

            rect.resizeWidth(w2);
            rect.resizeHeight(h2);
            rect.display("After Resize ", out);
            out.println("");
        } catch (NumberFormatException ex) {
            out.println("Error: Please enter valid integer dimensions.\n");
        }
    }
}
