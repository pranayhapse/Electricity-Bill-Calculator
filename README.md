# Electricity-Bill-Calculator/*
 * Course: Object-Oriented Programming (OOP) - CIE-2 Activity-6
 * Topic: Electricity Bill Calculator (Java Swing & AWT)
 * Student Name: Pranay Hapse
 * Roll Number: IT2239 | ZPRN: 125UIT1128
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ElectricityBillCalculator extends JFrame implements ActionListener {

    private JTextField txtName, txtConsumerId, txtUnits;
    private JComboBox<String> cmbType;
    private JButton btnCalculate, btnClear;
    private JTextArea txtOutput;

    public ElectricityBillCalculator() {
        setTitle("Electricity Bill Calculator");
        setSize(460, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 1. Header
        JLabel lblHeader = new JLabel("Electricity Bill Calculator", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Arial", Font.BOLD, 20));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(12, 10, 5, 10));
        add(lblHeader, BorderLayout.NORTH);

        // 2. Center Container (Form + Output)
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Consumer Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Consumer ID:"));
        txtConsumerId = new JTextField();
        formPanel.add(txtConsumerId);

        formPanel.add(new JLabel("Connection Type:"));
        String[] types = {"Domestic", "Commercial"};
        cmbType = new JComboBox<>(types);
        formPanel.add(cmbType);

        formPanel.add(new JLabel("Units Consumed (kWh):"));
        txtUnits = new JTextField();
        formPanel.add(txtUnits);

        centerPanel.add(formPanel, BorderLayout.NORTH);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtOutput.setBorder(BorderFactory.createTitledBorder("Generated Bill"));
        centerPanel.add(new JScrollPane(txtOutput), BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // 3. Bottom Panel (Buttons + Student Footer)
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        btnCalculate = new JButton("Calculate Bill");
        btnClear = new JButton("Clear");

        btnCalculate.addActionListener(this);
        btnClear.addActionListener(this);

        buttonPanel.add(btnCalculate);
        buttonPanel.add(btnClear);

        JLabel lblFooter = new JLabel("Pranay Hapse | Roll No: IT2239", SwingConstants.CENTER);
        lblFooter.setFont(new Font("Arial", Font.ITALIC, 11));
        lblFooter.setForeground(Color.GRAY);
        lblFooter.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);
        bottomPanel.add(lblFooter, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCalculate) {
            calculateBill();
        } else if (e.getSource() == btnClear) {
            txtName.setText("");
            txtConsumerId.setText("");
            txtUnits.setText("");
            cmbType.setSelectedIndex(0);
            txtOutput.setText("");
        }
    }

    private void calculateBill() {
        String name = txtName.getText().trim();
        String id = txtConsumerId.getText().trim();
        String unitsText = txtUnits.getText().trim();
        String type = (String) cmbType.getSelectedItem();

        if (name.isEmpty() || id.isEmpty() || unitsText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in all fields.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        double units;
        try {
            units = Double.parseDouble(unitsText);
            if (units < 0) {
                throw new NumberFormatException("Negative units");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid positive number for units.",
                    "Invalid Units",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        double energyCharge = computeSlabCharge(units, type);
        double fixedCharge = type.equals("Domestic") ? 100.0 : 250.0;
        double totalBill = energyCharge + fixedCharge;

        String receipt = String.format(
                "========================================\n" +
                "           ELECTRICITY BILL             \n" +
                "========================================\n" +
                " Consumer Name   : %s\n" +
                " Consumer ID     : %s\n" +
                " Connection Type : %s\n" +
                " Units Consumed  : %.2f kWh\n" +
                "----------------------------------------\n" +
                " Energy Charge   : Rs. %.2f\n" +
                " Fixed Charge    : Rs. %.2f\n" +
                "----------------------------------------\n" +
                " TOTAL PAYABLE   : Rs. %.2f\n" +
                "========================================",
                name, id, type, units, energyCharge, fixedCharge, totalBill
        );

        txtOutput.setText(receipt);
    }

    private double computeSlabCharge(double units, String type) {
        double rate1 = type.equals("Domestic") ? 3.50 : 6.00;
        double rate2 = type.equals("Domestic") ? 5.50 : 8.00;
        double rate3 = type.equals("Domestic") ? 7.50 : 10.00;

        if (units <= 100) {
            return units * rate1;
        } else if (units <= 300) {
            return (100 * rate1) + ((units - 100) * rate2);
        } else {
            return (100 * rate1) + (200 * rate2) + ((units - 300) * rate3);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ElectricityBillCalculator().setVisible(true);
        });
    }
}
