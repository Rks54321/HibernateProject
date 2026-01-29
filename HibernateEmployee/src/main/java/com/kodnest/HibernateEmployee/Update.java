package com.kodnest.HibernateEmployee;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;

public class Update extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField idField;
    private JTextField nameField;
    private JTextField departmentField;
    private JTextField salaryField;

    // 🔹 REQUIRED for BACK navigation
    private JFrame parentFrame;

    // ❌ Do NOT run directly in real app
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new Update(null).setVisible(true);
        });
    }

    // 🔹 CONSTRUCTOR WITH PARENT FRAME
    public Update(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Update Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(204, 102, 102));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUpdateEmployee = new JLabel("UPDATE EMPLOYEE");
        lblUpdateEmployee.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblUpdateEmployee.setBounds(140, 24, 200, 25);
        contentPane.add(lblUpdateEmployee);

        JLabel lblId = new JLabel("Enter ID:");
        lblId.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblId.setBounds(119, 70, 86, 20);
        contentPane.add(lblId);

        idField = new JTextField();
        idField.setBounds(215, 71, 96, 20);
        contentPane.add(idField);

        JLabel lblName = new JLabel("Enter Updated Name:");
        lblName.setBounds(84, 100, 150, 20);
        contentPane.add(lblName);

        nameField = new JTextField();
        nameField.setBounds(240, 101, 125, 20);
        contentPane.add(nameField);

        JLabel lblDept = new JLabel("Enter Updated Department:");
        lblDept.setBounds(84, 130, 170, 20);
        contentPane.add(lblDept);

        departmentField = new JTextField();
        departmentField.setBounds(240, 131, 125, 20);
        contentPane.add(departmentField);

        JLabel lblSalary = new JLabel("Enter Updated Salary:");
        lblSalary.setBounds(84, 160, 150, 20);
        contentPane.add(lblSalary);

        salaryField = new JTextField();
        salaryField.setBounds(240, 161, 125, 20);
        contentPane.add(salaryField);

        JButton btnUpdateEmployee = new JButton("UPDATE EMPLOYEE");
        btnUpdateEmployee.setFont(new Font("Tahoma", Font.BOLD, 12));
        btnUpdateEmployee.setBackground(new Color(0, 153, 51));
        btnUpdateEmployee.setForeground(Color.WHITE);
        btnUpdateEmployee.setOpaque(true);
        btnUpdateEmployee.setBorderPainted(false);
        btnUpdateEmployee.setBounds(111, 204, 200, 25);
        contentPane.add(btnUpdateEmployee);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(342, 233, 84, 20);
        contentPane.add(btnBack);

        // 🔥 BACK BUTTON
        btnBack.addActionListener(e -> {
            if (parentFrame != null) {
                parentFrame.setVisible(true);
            }
            this.dispose();
        });

        // 🔥 UPDATE BUTTON (HIBERNATE)
        btnUpdateEmployee.addActionListener(e -> updateEmployee());
    }

    // ✅ HIBERNATE UPDATE METHOD
    private void updateEmployee() {

        if (idField.getText().trim().isEmpty() ||
            nameField.getText().trim().isEmpty() ||
            departmentField.getText().trim().isEmpty() ||
            salaryField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All fields are required",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int id = Integer.parseInt(idField.getText().trim());
            double salary = Double.parseDouble(salaryField.getText().trim());

            Employee emp = new Employee();
            emp.setId(id);
            emp.setName(nameField.getText().trim());
            emp.setDepartment(departmentField.getText().trim());
            emp.setSalary(salary);

            EmployeeDAO dao = new EmployeeDAO();
            dao.update(emp);

            JOptionPane.showMessageDialog(this,
                    "Employee updated successfully");

            idField.setText("");
            nameField.setText("");
            departmentField.setText("");
            salaryField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "ID and Salary must be numbers",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Update failed",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
