package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Dashboard extends JFrame {
    private String username;
    private String role;

    public Dashboard(String username, String role) {
        this.username = username;
        this.role = role;
        setTitle("BankX - Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 640);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(200, getHeight()));
        sidebar.setLayout(new GridLayout(8,1,6,6));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JButton dashBtn = new JButton("Dashboard");
        JButton acctBtn = new JButton("Create Account");
        JButton depWdBtn = new JButton("Deposit/Withdraw");
        JButton txnBtn = new JButton("Transactions");
        JButton usersBtn = new JButton("User Management");
        JButton exportBtn = new JButton("Export Transactions CSV");
        JButton logoutBtn = new JButton("Logout");

        acctBtn.addActionListener(e -> new ui.CreateAccountFrame().setVisible(true));
        depWdBtn.addActionListener(e -> new ui.DepositWithdrawFrame().setVisible(true));
        txnBtn.addActionListener(e -> new ui.TransactionsFrame().setVisible(true));
        usersBtn.addActionListener(e -> new ui.UsersManagementFrame().setVisible(true));
        logoutBtn.addActionListener(this::doLogout);

        sidebar.add(new JLabel("BankX", SwingConstants.CENTER));
        sidebar.add(dashBtn);
        sidebar.add(acctBtn);
        sidebar.add(depWdBtn);
        sidebar.add(txnBtn);
        sidebar.add(usersBtn);
        sidebar.add(exportBtn);
        sidebar.add(logoutBtn);

        // Main area
        JPanel main = new JPanel(new BorderLayout());
        main.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        JLabel welcome = new JLabel("Welcome, " + username + " — Role: " + role);
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 16));
        main.add(welcome, BorderLayout.NORTH);

        // Dashboard cards (simple)
        JPanel cards = new JPanel(new GridLayout(1,3,12,12));
        cards.add(cardPanel("Total Accounts", "--"));
        cards.add(cardPanel("Total Deposits", "--"));
        cards.add(cardPanel("Total Withdrawals", "--"));
        main.add(cards, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);
    }

    private JPanel cardPanel(String title, String value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), BorderFactory.createEmptyBorder(10,10,10,10)));
        p.add(new JLabel(title), BorderLayout.NORTH);
        JLabel v = new JLabel(value, SwingConstants.CENTER);
        v.setFont(new Font("SansSerif", Font.BOLD, 20));
        p.add(v, BorderLayout.CENTER);
        return p;
    }

    private void doLogout(java.awt.event.ActionEvent e) {
        this.dispose();
        LoginFrame.showUI();
    }
}
