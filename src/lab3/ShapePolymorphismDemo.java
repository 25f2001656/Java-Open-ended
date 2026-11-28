package lab3;

import common.LabOutput;
import java.awt.Component;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Lab 3: Polymorphism using abstract class Shape.
 * Each subclass contains only the area() method that prints the area.
 */
abstract class Shape {
    int dim1;
    int dim2;

    abstract void area();
}

class Rectangle extends Shape {
    private final LabOutput out;

    Rectangle(int length, int breadth, LabOutput out) {
        this.dim1 = length;
        this.dim2 = breadth;
        this.out = out;
    }

    @Override
    void area() {
        int result = dim1 * dim2;
        out.println("Area of Rectangle (" + dim1 + " x " + dim2 + ") = " + result);
    }
}

class Triangle extends Shape {
    private final LabOutput out;

    Triangle(int base, int height, LabOutput out) {
        this.dim1 = base;
        this.dim2 = height;
        this.out = out;
    }

    @Override
    void area() {
        double result = 0.5 * dim1 * dim2;
        out.println(String.format("Area of Triangle (base=%d, height=%d) = %.2f", dim1, dim2, result));
    }
}

class Circle extends Shape {
    private final LabOutput out;

    Circle(int radius, LabOutput out) {
        this.dim1 = radius;
        this.dim2 = 0;
        this.out = out;
    }

    @Override
    void area() {
        double result = Math.PI * dim1 * dim1;
        out.println(String.format("Area of Circle (radius=%d) = %.2f", dim1, result));
    }
}

public class ShapePolymorphismDemo {
    public static void run(LabOutput out, Component parent) {
        out.println("=== Lab 3: Polymorphism with Abstract Class Shape ===");

        JTextField rectL = new JTextField("10");
        JTextField rectB = new JTextField("5");
        JTextField triB = new JTextField("8");
        JTextField triH = new JTextField("6");
        JTextField circR = new JTextField("7");

        JPanel panel = new JPanel(new GridLayout(5, 2, 6, 6));
        panel.add(new JLabel("Rectangle Length (int):"));
        panel.add(rectL);
        panel.add(new JLabel("Rectangle Breadth (int):"));
        panel.add(rectB);
        panel.add(new JLabel("Triangle Base (int):"));
        panel.add(triB);
        panel.add(new JLabel("Triangle Height (int):"));
        panel.add(triH);
        panel.add(new JLabel("Circle Radius (int):"));
        panel.add(circR);

        int res = JOptionPane.showConfirmDialog(
            parent, panel, "Lab 3 - Enter Shape Dimensions",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
        );
        if (res != JOptionPane.OK_OPTION) {
            out.println("Execution cancelled by user.\n");
            return;
        }

        try {
            Shape[] shapes = new Shape[] {
                new Rectangle(Integer.parseInt(rectL.getText().trim()),
                              Integer.parseInt(rectB.getText().trim()), out),
                new Triangle(Integer.parseInt(triB.getText().trim()),
                             Integer.parseInt(triH.getText().trim()), out),
                new Circle(Integer.parseInt(circR.getText().trim()), out)
            };

            for (Shape s : shapes) {
                s.area(); // Dynamic method dispatch
            }
            out.println("");
        } catch (NumberFormatException ex) {
            out.println("Error: Please enter valid integer dimensions.\n");
        }
    }
}
