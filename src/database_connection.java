import java.sql.*;
import java.sql.DriverManager;

public class database_connection {

    private static final String URL = "jdbc:mysql://localhost:3306/kailua_car_rental";
    private static final String USER = "root";
    private static final String PASSWORD = "Du_troede_nok_mit_password_stod_her_lol";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
