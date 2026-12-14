package isga.com;

import isga.com.dao.IDao;
import isga.com.dao.Student;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;

@WebService
public class ExampleWebservice {

    // The Spring context reads the XML file and creates the beans
    private static final ApplicationContext context =
            new ClassPathXmlApplicationContext("applicationContext.xml");

    // IoC: Spring creates the DAO, this class only asks for the interface
    private final IDao d = context.getBean(IDao.class);

    @WebMethod
    public String helloWorld() {
        return "Hello World";
    }

    @WebMethod
    public int add(@WebParam(name = "a") int a, @WebParam(name = "b") int b) {
        return a + b;
    }

    @WebMethod
    public List<Student> addStudent(@WebParam(name = "student") Student st) {
        d.addStudent(st);
        return d.getAllStudent();
    }

    @WebMethod
    public List<Student> getAll() {
        return d.getAllStudent();
    }

    @WebMethod
    public Student getById(@WebParam(name = "id") long id) {
        return d.getStudentById(id);
    }

    @WebMethod
    public List<Student> updateStudent(@WebParam(name = "student") Student st, @WebParam(name = "id") long id) {
        d.updateStudent(id, st);
        return d.getAllStudent();
    }

    @WebMethod
    public List<Student> deleteById(@WebParam(name = "id") long id) {
        d.deleteStudent(id);
        return d.getAllStudent();
    }
}
