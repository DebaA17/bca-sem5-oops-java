import javax.swing.*;

public class WelcomeWindow {
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Welcome to BCA Semester 5");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        JLabel label = new JLabel("Hello, this is a simple Swing window!", SwingConstants.CENTER);
        label.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));

        frame.add(label);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}