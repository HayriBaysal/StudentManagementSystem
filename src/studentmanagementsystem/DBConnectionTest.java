
package studentmanagementsystem;

import java.sql.Connection;
import java.sql.SQLException;

public class DBConnectionTest {

    public static void main(String[] args) {

        try (Connection connection = DBConnection.getConnection()) {

            System.out.println("MySQL bağlantısı başarılı!");

            System.out.println(
                "Bağlanılan veritabanı: " + connection.getCatalog()
            );

        } catch (SQLException e) {

            System.out.println("MySQL bağlantısı başarısız!");
            e.printStackTrace();

        }
    }
}
