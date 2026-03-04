import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectDB {
    public static Connection getConnection() throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/quanlysinhvien";
        String user = "root";
        String password = "";

        return DriverManager.getConnection(url,user,password);
    }
}
