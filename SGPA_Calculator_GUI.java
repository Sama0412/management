import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SGPA_Calculator_GUI {

    private JFrame frame;
    private JTextField creditField, gradeField;
    private JTextArea resultArea;
    private JButton addButton, calculateButton;
    private int totalCredits = 0;
    private double totalGradePoints = 0;

    public SGPA_Calculator_GUI() {
        // Create JFrame
        frame = new JFrame("SGPA Calculator");
        frame.setSize(400, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create labels and text fields
        JLabel creditLabel = new JLabel("Credit Points:");
        creditLabel.setBounds(30, 30, 100, 30);
        frame.add(creditLabel);

        creditField = new JTextField();
        creditField.setBounds(150, 30, 150, 30);
        frame.add(creditField);

        JLabel gradeLabel = new JLabel("Grade Points:");
        gradeLabel.setBounds(30, 80, 100, 30);
        frame.add(gradeLabel);

        gradeField = new JTextField();
        gradeField.setBounds(150, 80, 150, 30);
        frame.add(gradeField);

        // Add Subject Button
        addButton = new JButton("Add Subject");
        addButton.setBounds(30, 130, 120, 30);
        frame.add(addButton);

        // Calculate SGPA Button
        calculateButton = new JButton("Calculate SGPA");
        calculateButton.setBounds(160, 130, 150, 30);
        frame.add(calculateButton);

        // Result Area
        resultArea = new JTextArea();
        resultArea.setBounds(30, 180, 300, 120);
        resultArea.setEditable(false);
        frame.add(resultArea);

        // Add Button Action Listener
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addSubjectData();
            }
        });

        // Calculate Button Action Listener
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateSGPA();
            }
        });

        frame.setVisible(true);
    }

    private void addSubjectData() {
        try {
            int credits = Integer.parseInt(creditField.getText());
            double gradePoints = Double.parseDouble(gradeField.getText());

            totalCredits += credits;
            totalGradePoints += credits * gradePoints;

            resultArea.append("Subject Added: Credits = " + credits + ", Grade Points = " + gradePoints + "\n");

            // Clear input fields
            creditField.setText("");
            gradeField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numbers for credits and grade points!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void calculateSGPA() {
        if (totalCredits == 0) {
            JOptionPane.showMessageDialog(frame, "No subjects added!", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        double sgpa = totalGradePoints / totalCredits;
        resultArea.append("\nYour SGPA is: " + String.format("%.2f", sgpa) + "\n");
    }

    public static void main(String[] args) {
        new SGPA_Calculator_GUI();
    }
}
