import javax.swing.*;
import java.awt.*;
public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BMI App");
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 500, 500);
        panel.setBackground(new Color(0xFF5F6375, true));
        panel.setLayout(null);
        JLabel label = new JLabel("Welcome to the BMI Calculator");
        label.setForeground(new Color(0xE7F0F6));
        label.setBounds(150,200,300,50);
        JButton button = new JButton("Start");
        button.setBounds(140,300,200,50);
        button.setBackground(new Color(0x063A6C));
        button.setForeground(new Color(0xE7F0F6));

        panel.add(button);
        panel.add(label);
        frame.add(panel);
        frame.setVisible(true);

    }
}