package lab6;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.1.31:3306/university";

        try (Connection conn = DriverManager.getConnection(url, "root", "")) {
            ReportDAO dao = new ReportDAO(conn);
            List<ReportDAO.Row> rows = dao.getReport();
            SwingUtilities.invokeLater(() -> showReport(rows));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    static JTable createTable(List<ReportDAO.Row> rows) {
        String[] columns = {"Имя студента", "Курс"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (ReportDAO.Row row : rows) {
            model.addRow(new Object[]{row.student(), row.course()});
        }

        JTable table = new JTable(model);
        table.setDefaultEditor(Object.class, null);
        table.setRowHeight(23);
        return table;
    }

    static void showReport(List<ReportDAO.Row> rows) {
        JFrame frame = new JFrame("Студенты и курсы");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new JScrollPane(createTable(rows)));
        frame.setSize(480, 265);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
