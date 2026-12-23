USE university;

INSERT INTO students (id, name, age, group_name) VALUES
(1, 'Петручик Вадим', 21, 'ИВТ-1'),
(2, 'Иванов Алексей', 20, 'ИВТ-1'),
(3, 'Петров Андрей', 22, 'ИВТ-2'),
(4, 'Сидорова Анна', 21, 'ИВТ-2'),
(5, 'Кузнецов Сергей', 20, 'ИВТ-1');

INSERT INTO courses (id, title, credits) VALUES
(1, 'Математика', 5),
(2, 'Программирование на Java', 4),
(3, 'Базы данных', 3);

INSERT INTO enrollments (id, student_id, course_id) VALUES
(1, 1, 2),
(2, 1, 3),
(3, 2, 1),
(4, 2, 2),
(5, 3, 3),
(6, 4, 1),
(7, 5, 2),
(8, 5, 3);
