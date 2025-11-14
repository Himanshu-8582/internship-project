package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.*;

public class DepositWithdrawFrame extends JFrame {
    private JTextField accField;
    private JTextField amtField;
    private JComboBox<String> typeBox;

    public DepositWithdrawFrame() {
        setTitle("Deposit / Withdraw - BankX");
        setSize(460, 260);
        setLocationRelativeTo(null);
        JPanel p = new JPanel(new GridLayout(5,1,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        accField = new JTextField();
        amtField = new JTextField();
        typeBox = new JComboBox<>(new String[]{"Deposit","Withdraw"});
        p.add(labeled("Account Number", accField));
        p.add(labeled("Amount", amtField));
        p.add(labeled("Type", typeBox));
        JButton go = new JButton("Execute");
        go.addActionListener(e -> executeTx());
        p.add(go);
        add(p);
    }

    private JPanel labeled(String label, JComponent c) {
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JLabel(label), BorderLayout.NORTH);
        p.add(c, BorderLayout.CENTER);
        return p;
    }

    private void executeTx() {
        String acc = accField.getText().trim();
        String amtStr = amtField.getText().trim();
        String type = (String) typeBox.getSelectedItem();
        if (acc.isEmpty() || amtStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Provide account and amount", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            BigDecimal amt = new BigDecimal(amtStr);
            try (Connection c = DBConnection.getConnection()) {
                c.setAutoCommit(false);
                try (PreparedStatement ps1 = c.prepareStatement("SELECT balance FROM accounts WHERE acc_number=? FOR UPDATE")) {
                    ps1.setString(1, acc);
                    try (ResultSet rs = ps1.executeQuery()) {
                        if (!rs.next()) {
                            JOptionPane.showMessageDialog(this, "Account not found", "Error", JOptionPane.ERROR_MESSAGE);
                            c.rollback();
                            return;
                        }
                        BigDecimal bal = rs.getBigDecimal(1);
                        BigDecimal newBal = type.equals("Deposit") ? bal.add(amt) : bal.subtract(amt);
                        if (newBal.compareTo(BigDecimal.ZERO) < 0) {
                            JOptionPane.showMessageDialog(this, "Insufficient funds", "Error", JOptionPane.ERROR_MESSAGE);
                            c.rollback();
                            return;
                        }
                        try (PreparedStatement upd = c.prepareStatement("UPDATE accounts SET balance=? WHERE acc_number=?")) {
                            upd.setBigDecimal(1, newBal);
                            upd.setString(2, acc);
                            upd.executeUpdate();
                        }
                        try (PreparedStatement ins = c.prepareStatement("INSERT INTO transactions (acc_number, type, amount, balance_after) VALUES (?,?,?,?)")) {
                            ins.setString(1, acc);
                            ins.setString(2, type);
                            ins.setBigDecimal(3, amt);
                            ins.setBigDecimal(4, newBal);
                            ins.executeUpdate();
                        }
                        c.commit();
                        JOptionPane.showMessageDialog(this, type + " successful. New balance: " + newBal);
                        this.dispose();
                    }
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
