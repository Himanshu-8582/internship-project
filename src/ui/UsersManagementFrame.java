package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class UsersManagementFrame extends JFrame {
    private DefaultTableModel model;
    private JTable table;
    public UsersManagementFrame() {
        setTitle("Users - BankX");
        setSize(700,450);
        setLocationRelativeTo(null);
        model = new DefaultTableModel(new Object[]{"ID","Name","Username","Role"},0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel p = new JPanel();
        JButton load = new JButton("Load");
        JButton add = new JButton("Add Admin");
        load.addActionListener(e -> loadUsers());
        add.addActionListener(e -> addAdmin());
        p.add(load); p.add(add);
        add(p, BorderLayout.SOUTH);
    }

    private void loadUsers() {
        model.setRowCount(0);
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id, name, username, role FROM users ORDER BY id")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)});
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }

    private void addAdmin() {
        JTextField name = new JTextField();
        JTextField username = new JTextField();
        JTextField pass = new JTextField();
        Object[] objs = {"Name", name, "Username", username, "Password", pass};
        int r = JOptionPane.showConfirmDialog(this, objs, "Add Admin", JOptionPane.OK_CANCEL_OPTION);
        if (r == JOptionPane.OK_OPTION) {
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement("INSERT INTO users (name, username, password, role) VALUES (?,?,?,?)")) {
                ps.setString(1, name.getText().trim());
                ps.setString(2, username.getText().trim());
                ps.setString(3, pass.getText().trim());
                ps.setString(4, "admin");
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Admin added");
                loadUsers();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
            }
        }
    }
}
