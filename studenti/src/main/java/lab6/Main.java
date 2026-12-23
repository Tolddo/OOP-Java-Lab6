package lab6;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.1.31:3306/university";

        try (Connection conn = DriverManager.getConnection(url, "root", "")) {
            StudentDAO dao = new StudentDAO(conn);
            List<Student> students = dao.getAll();
            System.out.println("Студенты до очистки:");
            printStudents(students);

            if (students.isEmpty()) {
                return;
            }

            System.out.print("Чтобы удалить все записи из students, введите 1: ");
            Scanner input = new Scanner(System.in);
            if (!input.hasNextLine() || !input.nextLine().trim().equals("1")) {
                System.out.println("Очистка отменена.");
                return;
            }

            int count = dao.clearAll();
            System.out.println("Удалено записей: " + count);
            System.out.println("Студенты после очистки:");
            printStudents(dao.getAll());
        } catch (SQLException e) {
            System.out.println("Ошибка при работе с базой данных: " + e.getMessage());
        }
    }

    private static void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("Таблица пуста.");
            return;
        }

        for (Student s : students) {
            System.out.println(s.id() + ". " + s.name() + ", возраст: " + s.age()
                    + ", группа: " + s.group());
        }
    }
}
