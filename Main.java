import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
        label.setBounds(150, 200, 300, 50);

        JButton startbutton = new JButton("Start");
        startbutton.setBounds(140, 300, 200, 50);
        startbutton.setBackground(new Color(0x063A6C));
        startbutton.setForeground(new Color(0xE7F0F6));

        JFrame mainPanel = new JFrame("BMI Calculator");
        mainPanel.setSize(500,500);
        mainPanel.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainPanel.setBackground(new Color(0xFF5F6375, true));
        mainPanel.setLayout(null);

        JPanel BMIPanel = new JPanel();
        BMIPanel.setBounds(0, 0, 500, 500);
        BMIPanel.setBackground(new Color(0xFF5F6375 ));
        BMIPanel.setLayout(null);

        JLabel label1 = new JLabel("Height (cm):");
        label1.setForeground(new Color(0xE7F0F6));
        label1.setBounds(30, 30, 300, 50);

        JTextField textField = new JTextField(15);
        textField.setBounds(30, 100, 400, 20);

        JLabel label2 = new JLabel("weight (kg):");
        label2.setForeground(new Color(0xE7F0F6));
        label2.setBounds(30, 150, 300, 50);

        JTextField textField1 = new JTextField(15);
        textField1.setBounds(30, 220, 400, 20);

        JButton calculateButton = new JButton("Calculate BMI");
        calculateButton.setForeground(new Color(0xE7F0F6));
        calculateButton.setBackground(new Color(0x063A6C));
        calculateButton.setBounds(140, 250, 200, 50);

        JButton again = new JButton("Start Again");
        again.setForeground(new Color(0xE7F0F6));
        again.setBackground(new Color(0x063A6C));
        again.setBounds(140, 330, 200, 50);

        JLabel bmi = new JLabel();
        bmi.setForeground(new Color(0xE7F0F6));
        bmi.setBounds(30, 400, 300, 50);

        startbutton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.getContentPane().removeAll();
                frame.setVisible(false);
                mainPanel.setVisible(true);
                mainPanel.add(BMIPanel);
                mainPanel.revalidate();
                mainPanel.repaint();

            }
        });

        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int height = Integer.parseInt(textField.getText());

                int weight = Integer.parseInt(textField1.getText());


                double BMI = (double) weight * 10000 / (height * height);


                if (BMI < 18.5) {

                    bmi.setText("your BMI: " + BMI + " " + "(Underweight)");
                }
                if (BMI >= 18.5 && BMI < 24.9) {
                   bmi.setText("your BMI: " + BMI + " " + "(Healthy)");

                }
                if (BMI >= 24.9 && BMI < 29.9) {
                     bmi.setText("your BMI: " + BMI + " " + "(Overweight)");


                } else {
                    bmi.setText("your BMI: " + BMI + " " + "(Obesity)");
                }
                BMIPanel.add(bmi);
                BMIPanel.add(again);
                mainPanel.revalidate();
                mainPanel.repaint();

            }
        });

    

        again.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mainPanel.getContentPane().removeAll();
                frame.setVisible(true);
                frame.add(panel);
                frame.revalidate();
                frame.repaint();

            }
        });
        BMIPanel.add(label1);
        BMIPanel.add(textField);
        BMIPanel.add(label2);
        BMIPanel.add(textField1);
        BMIPanel.add(calculateButton);
        panel.add(startbutton);
        panel.add(label);
        frame.add(panel);
        mainPanel.add(BMIPanel);
        frame.setVisible(true);

    }
}