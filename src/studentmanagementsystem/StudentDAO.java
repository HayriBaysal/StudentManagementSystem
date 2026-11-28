package studentmanagementsystem;

import java.sql.SQLException;
import java.util.List;

public interface StudentDAO {

    int insert(Student student) throws SQLException;

    List<Student> findAll() throws SQLException;

    boolean update(Student student) throws SQLException;

    boolean delete(int id) throws SQLException;
}
