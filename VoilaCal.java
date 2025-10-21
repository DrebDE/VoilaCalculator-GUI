import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VoilaCal {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Voila Calculator");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2, 10, 10));

        // Create components
        JLabel rentLabel = new JLabel("Enter rental fee:");
        JTextField rentField = new JTextField();

        JLabel daysLabel = new JLabel("Enter rental days:");
        JTextField daysField = new JTextField();

        JLabel unusedLabel = new JLabel("Enter unused days:");
        JTextField unusedField = new JTextField();

        JButton calcButton = new JButton("Calculate Credit");
        JLabel resultLabel = new JLabel("Credit: ", SwingConstants.CENTER);


        frame.add(rentLabel);
        frame.add(rentField);
        frame.add(daysLabel);
        frame.add(daysField);
        frame.add(unusedLabel);
        frame.add(unusedField);
        frame.add(new JLabel(""));
        frame.add(calcButton);
        frame.add(new JLabel(""));
        frame.add(resultLabel);


        calcButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double rent = Double.parseDouble(rentField.getText());
                    int days = Integer.parseInt(daysField.getText());
                    int unused = Integer.parseInt(unusedField.getText());

                    double rentPerDay = rent / days;
                    double credit = rentPerDay * unused;

                    resultLabel.setText("Credit: " + String.format("%.2f", credit));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers!");
                }
            }
        });


        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
