import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

    private static final String URL = 
        "jdbc:mysql://localhost:3306/uc11";
    private static final String USER = "root";
    private static final String PASS = "40444784@Niu";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

