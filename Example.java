import java.awt.*; // For BorderLayout, Color, etc.
import javax.swing.*; // For JFrame, JButton, etc.

public class Example {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setLayout(new BorderLayout()); // From java.awt
        
        JButton button = new JButton("Click me");
        button.setBackground(Color.RED); // Color from java.awt
        
        frame.add(button, BorderLayout.CENTER); // BorderLayout from java.awt
        frame.setVisible(true);
    }
} 