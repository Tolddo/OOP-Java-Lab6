package lab6;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDAO {
    private final Connection conn;

    public ReportDAO(Connection conn) {
        this.conn = conn;
    }

    public record Row(String student, String course) {}

    public List<Row> getReport() throws SQLException {
        List<Row> rows = new ArrayList<>();
        String sql = """
                SELECT s.name, c.title
                FROM students s
                JOIN enrollments e ON s.id = e.student_id
                JOIN courses c ON c.id = e.course_id
                ORDER BY s.id, c.id
                """;

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                rows.add(new Row(rs.getString("name"), rs.getString("title")));
            }
        }
        return rows;
    }
}
