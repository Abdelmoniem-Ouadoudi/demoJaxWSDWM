package isga.com.dao;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestDao {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");
        IDao dao = context.getBean(IDao.class);

        dao.addStudent(new Student(0, "Test", "Student", "2000-01-15"));
        System.out.println("After add:    " + dao.getAllStudent());

        // The student just added has the highest id
        long id = dao.getAllStudent().get(dao.getAllStudent().size() - 1).getId();

        dao.updateStudent(id, new Student(0, "Updated", "Student", "2001-02-20"));
        System.out.println("After update: " + dao.getStudentById(id));

        dao.deleteStudent(id);
        System.out.println("After delete: " + dao.getAllStudent());

        context.close();
    }
}
