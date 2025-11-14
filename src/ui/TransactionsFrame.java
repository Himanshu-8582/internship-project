package ui;

import db.DBConnection;
import util.CSVExporter;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.sql.*;

public class TransactionsFrame extends JFrame {
    private JTable table;
    private DefaultTableModel model;
    public TransactionsFrame() {
        setTitle("Transactions - BankX");
        setSize(800,500);
        setLocationRelativeTo(null);
        model = new DefaultTableModel(new Object[]{"ID","Account","Type","Amount","Balance After","Timestamp"},0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JButton load = new JButton("Load");
        JButton export = new JButton("Export CSV");
        load.addActionListener(e -> loadData());
        export.addActionListener(e -> exportCSV());
        JPanel p = new JPanel();
        p.add(load);
        p.add(export);
        add(p, BorderLayout.SOUTH);
    }

    private void loadData() {
        model.setRowCount(0);
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id, acc_number, type, amount, balance_after, created_at FROM transactions ORDER BY id DESC")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getBigDecimal(4),
                        rs.getBigDecimal(5),
                        rs.getTimestamp(6)
                    });
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "DB error: " + ex.getMessage());
        }
    }

    private void exportCSV() {
        JFileChooser fc = new JFileChooser();
        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement("SELECT id, acc_number, type, amount, balance_after, created_at FROM transactions ORDER BY id DESC");
                 ResultSet rs = ps.executeQuery()) {
                CSVExporter.exportResultSet(rs, f.getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Exported to " + f.getAbsolutePath());
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Export failed: " + ex.getMessage());
            }
        }
    }
}
