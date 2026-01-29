package com.kodnest.HibernateEmployee;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;

public class insertemployee extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTextField name;
    private JTextField department;
    private JTextField salary;

    private JFrame parentFrame;

    public insertemployee(JFrame parentFrame) {
        this.parentFrame = parentFrame;

        setTitle("Add Employee");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(153, 102, 102));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("ADD EMPLOYEE");
        lblTitle.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTitle.setBounds(160, 22, 200, 20);
        contentPane.add(lblTitle);

        JLabel lblName = new JLabel("Enter Name:");
        lblName.setBounds(50, 90, 100, 14);
        contentPane.add(lblName);

        JLabel lblDept = new JLabel("Enter Department:");
        lblDept.setBounds(50, 120, 120, 14);
        contentPane.add(lblDept);

        JLabel lblSalary = new JLabel("Enter Salary:");
        lblSalary.setBounds(50, 150, 100, 14);
        contentPane.add(lblSalary);

        name = new JTextField();
        name.setBounds(190, 87, 150, 20);
        contentPane.add(name);

        department = new JTextField();
        department.setBounds(190, 117, 150, 20);
        contentPane.add(department);

        salary = new JTextField();
        salary.setBounds(190, 147, 150, 20);
        contentPane.add(salary);

        JButton btnInsert = new JButton("ADD EMPLOYEE");
        btnInsert.setBounds(140, 195, 170, 25);
        btnInsert.setBackground(new Color(0, 153, 51));
        btnInsert.setForeground(Color.WHITE);
        btnInsert.setOpaque(true);
        btnInsert.setBorderPainted(false);
        contentPane.add(btnInsert);

        JButton btnBack = new JButton("BACK");
        btnBack.setBounds(320, 230, 90, 20);
        contentPane.add(btnBack);

        // 🔹 INSERT LOGIC (HIBERNATE)
        btnInsert.addActionListener(e -> insertEmployee());

        // 🔹 BACK BUTTON LOGIC
        btnBack.addActionListener(e -> {
            if (parentFrame != null) {
                parentFrame.setVisible(true);
            }
            this.dispose();
        });
    }

    // ✅ HIBERNATE INSERT METHOD
    private void insertEmployee() {

        if (name.getText().trim().isEmpty() ||
            department.getText().trim().isEmpty() ||
            salary.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All fields are required",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            String empName = name.getText().trim();
            String empDept = department.getText().trim();
            double empSalary = Double.parseDouble(salary.getText().trim());

            Employee emp = new Employee(empName, empSalary, empDept);
            EmployeeDAO dao = new EmployeeDAO();
            dao.save(emp);

            JOptionPane.showMessageDialog(this,
                    "Employee added successfully!");

            name.setText("");
            department.setText("");
            salary.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Salary must be a number",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Insert failed",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
