package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class AttendanceManagement extends JFrame {

    public JTextField empIdField;
    public JComboBox<String> statusComboBox;
    public Connection connection;

    public AttendanceManagement() {
        // Set up the frame
        setTitle("Attendance Management");

        // Set up the labels and fields
        JLabel heading = new JLabel("Attendance Management");
        heading.setFont(new Font("Raleway", Font.BOLD, 25));
        heading.setBounds(320, 50, 300, 40);
        add(heading);

        JLabel empIdLabel = new JLabel("Employee ID:");
        empIdLabel.setBounds(100, 150, 100, 30);
        add(empIdLabel);

        empIdField = new JTextField();
        empIdField.setBounds(200, 150, 150, 30);
        add(empIdField);

        JLabel statusLabel = new JLabel("Status:");
        statusLabel.setBounds(100, 200, 100, 30);
        add(statusLabel);

        statusComboBox = new JComboBox<>(new String[]{"Present", "Absent"});
        statusComboBox.setBounds(200, 200, 150, 30);
        add(statusComboBox);

        // Mark attendance button
        JButton markButton = new JButton("Mark Attendance");
        markButton.setBounds(150, 300, 150, 40);
        markButton.setBackground(Color.BLACK);
        markButton.setForeground(Color.WHITE);
        markButton.addActionListener(e -> markAttendance());
        add(markButton);

        // View attendance button
        JButton viewButton = new JButton("View Attendance");
        viewButton.setBounds(320, 300, 150, 40);
        viewButton.setBackground(Color.BLACK);
        viewButton.setForeground(Color.WHITE);
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {

            }

            public void actionPerformed(ActionEvent e) {
                attence();
            }
        });
        add(viewButton);

        // Set up layout
        setLayout(null);
        setSize(700, 500);
        setLocation(250, 100);
        setVisible(true);

        // Establish connection to MySQL
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management", "mallika", "password");
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error connecting to the database.");
        }
    }

    public void attence() {
    }

    // Mark attendance for an employee
    public void markAttendance() {
        String empId = empIdField.getText();
        String status = (String) statusComboBox.getSelectedItem();
        Date currentDate = new Date();
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(currentDate);

        if (empId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Employee ID.");
            return;
        }

        try {
            String query = "INSERT INTO attendance (emp_id, status, date) VALUES (?, ?, ?) ON DUPLICATE KEY UPDATE status = ?";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, empId);
            statement.setString(2, status);
            statement.setString(3, date);
            statement.setString(4, status);
            int result = statement.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Attendance marked successfully.");
            } else {
                JOptionPane.showMessageDialog(this, "Error marking attendance.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error marking attendance.");
        }
    }



    public static void main(String[] args) {
        new AttendanceManagement();
    }
}

