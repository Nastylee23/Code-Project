import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ExamMarksCalculator extends JFrame {
    private JTextField studentNameField;
    private JTextField[] markFields;
    private JLabel resultLabel;

    public ExamMarksCalculator() {
        setTitle("Exam Marks Average Calculator");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel with BorderLayout
        setLayout(new BorderLayout(10, 10));

        // Top Panel for student name
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Student Name: "));
        studentNameField = new JTextField(20);
        topPanel.add(studentNameField);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel for marks
        JPanel centerPanel = new JPanel(new GridLayout(10, 2, 5, 5));
        markFields = new JTextField[10];
        for (int i = 0; i < 10; i++) {
            centerPanel.add(new JLabel("Exam " + (i + 1) + ": "));
            markFields[i] = new JTextField();
            centerPanel.add(markFields[i]);
        }
        add(centerPanel, BorderLayout.CENTER);

        // Bottom Panel for buttons and result
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton calculateBtn = new JButton("Calculate");
        JButton clearBtn = new JButton("Clear");
        buttonPanel.add(calculateBtn);
        buttonPanel.add(clearBtn);
        bottomPanel.add(buttonPanel, BorderLayout.NORTH);

        resultLabel = new JLabel("Result will be displayed here", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        bottomPanel.add(resultLabel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listener for Calculate Button
        calculateBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateAverage();
            }
        });

        // Action Listener for Clear Button
        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }

    // Method to calculate average and grade
    private void calculateAverage() {
        String studentName = studentNameField.getText().trim();
        if (studentName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter the student's name.", "Input Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double total = 0;
        for (int i = 0; i < 10; i++) {
            String text = markFields[i].getText().trim();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter all exam marks.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                double mark = Double.parseDouble(text);
                if (mark < 0 || mark > 100) {
                    JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                total += mark;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric marks.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        double average = total / 10;
        String grade = getGrade(average);

        // Display result with color
        if (average >= 50) {
            resultLabel.setForeground(Color.GREEN);
            resultLabel.setText(studentName + " - Average: " + String.format("%.2f", average) + " Grade: " + grade + " (Pass)");
        } else {
            resultLabel.setForeground(Color.RED);
            resultLabel.setText(studentName + " - Average: " + String.format("%.2f", average) + " Grade: " + grade + " (Fail)");
        }
    }

    // Method to determine grade
    private String getGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else return "F";
    }

    // Method to clear all fields
    private void clearFields() {
        studentNameField.setText("");
        for (JTextField field : markFields) {
            field.setText("");
        }
        resultLabel.setText("Result will be displayed here");
        resultLabel.setForeground(Color.BLACK);
        studentNameField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ExamMarksCalculator().setVisible(true);
        });
    }
}


