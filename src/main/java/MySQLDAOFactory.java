import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLDAOFactory {
    public static final String DRIVER="com.mysql.cj.jdbc.Driver";
    public static final String URL="jdbc:mysql://localhost:3306/";
    public static final String USER="root";
    public static Connection createConnection(){
        try{
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, "");
        }catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public ClienteDAO getClienteDAO(){
        return new MySQLClienteDAO;
    }

}
