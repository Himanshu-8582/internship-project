package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.UUID;

public class CreateAccountFrame extends JFrame {
    private JTextField nameField;
    private JTextField initialField;

    public CreateAccountFrame() {
        setTitle("Create Account - BankX");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JPanel p = new JPanel(new GridLayout(4,1,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        nameField = new JTextField();
        initialField = new JTextField();
        p.add(labeled("Holder Name", nameField));
        p.add(labeled("Initial Deposit", initialField));
        JButton createBtn = new JButton("Create");
        createBtn.addActionListener(e -> createAccount());
        p.add(createBtn);
        add(p);
    }

    private JPanel labeled(String label, JComponent c) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JLabel(label), BorderLayout.NORTH);
        p.add(c, BorderLayout.CENTER);
        return p;
    }

    private void createAccount() {
        String name = nameField.getText().trim();
        String depStr = initialField.getText().trim();
        if (name.isEmpty() || depStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Provide name and initial deposit", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            BigDecimal amount = new BigDecimal(depStr);
            String accNo = "BX" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement("INSERT INTO accounts (acc_number, holder_name, balance) VALUES (?,?,?)")) {
                ps.setString(1, accNo);
                ps.setString(2, name);
                ps.setBigDecimal(3, amount);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Account created: " + accNo, "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
