package isga.com.dao;

import java.util.List;

public interface IDao {
    void addStudent(Student st);

    List<Student> getAllStudent();

    Student getStudentById(long id);

    void updateStudent(long id, Student st);

    void deleteStudent(long id);
}
