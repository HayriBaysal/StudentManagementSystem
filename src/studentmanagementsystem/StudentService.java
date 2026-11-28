package studentmanagementsystem;

import java.sql.SQLException;
import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public int addStudent(String firstName, String lastName,String sex, String phone, String address)
        throws SQLException {

        firstName = normalize(firstName);
        lastName = normalize(lastName);
        sex = normalize(sex);
        phone = normalize(phone);
        address = normalize(address);

        validateStudentData(
               firstName, lastName, sex, phone, address
        );

        Student student = new Student(
                0, firstName, lastName, sex, phone, address
        );

        return studentDAO.insert(student);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.findAll();
    }

    public boolean updateStudent(int id, String firstName,String lastName, String sex,String phone, String address)
        throws SQLException {

        firstName = normalize(firstName);
        lastName = normalize(lastName);
        sex = normalize(sex);
        phone = normalize(phone);
        address = normalize(address);

        validateStudentData(
                firstName, lastName, sex, phone, address
        );

        Student student = new Student(
                id, firstName, lastName, sex, phone, address
        );

        return studentDAO.update(student);
    }

    public boolean removeStudent(int id) throws SQLException {
        return studentDAO.delete(id);
    }
 
    private String normalize(String value) {
        return value == null ? "" : value.trim();
    }
    
    private void validateStudentData(
            String firstName,
            String lastName,
            String sex,
            String phone,
            String address) {

        if (firstName.isEmpty()) {
            throw new IllegalArgumentException(
                    "First name cannot be empty.");
        }

        if (lastName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Last name cannot be empty.");
        }

        if (firstName.length() > 50) {
            throw new IllegalArgumentException(
                    "First name cannot exceed 50 characters.");
        }

        if (lastName.length() > 50) {
            throw new IllegalArgumentException(
                    "Last name cannot exceed 50 characters.");
        }

        if (sex.length() > 10) {
            throw new IllegalArgumentException(
                    "Sex field cannot exceed 10 characters.");
        }

        if (phone.length() > 20) {
            throw new IllegalArgumentException(
                    "Phone cannot exceed 20 characters.");
        }
        
        if (address.length() > 255) {
            throw new IllegalArgumentException(
                    "Address cannot exceed 255 characters.");
        }
    }
    
}