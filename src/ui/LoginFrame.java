package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginFrame() {
        setTitle("BankX - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 280);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JPanel p = new JPanel();
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        p.setLayout(new GridLayout(5,1,8,8));
        JLabel title = new JLabel("Welcome to BankX", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        p.add(title);
        userField = new JTextField();
        passField = new JPasswordField();
        p.add(labeledPanel("Username", userField));
        p.add(labeledPanel("Password", passField));
        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(this::doLogin);
        p.add(loginBtn);
        add(p, BorderLayout.CENTER);
    }

    private JPanel labeledPanel(String label, JComponent comp) {
        JPanel pan = new JPanel(new BorderLayout());
        pan.add(new JLabel(label), BorderLayout.NORTH);
        pan.add(comp, BorderLayout.CENTER);
        return pan;
    }

    private void doLogin(ActionEvent e) {
        String username = userField.getText().trim();
        String password = new String(passField.getPassword());
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id, name, role FROM users WHERE username=? AND password=?")) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    String role = rs.getString("role");
                    this.dispose();
                    SwingUtilities.invokeLater(() -> new Dashboard(name, role).setVisible(true));
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid credentials", "Login failed", JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void showUI() {
        SwingUtilities.invokeLater(() -> {
            LoginFrame f = new LoginFrame();
            f.setVisible(true);
        });
    }
}
