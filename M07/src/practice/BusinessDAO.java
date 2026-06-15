package practice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class BusinessDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/sf_bus";
    private static final String USER = "root";
    private static final String PASSWORD = "Besson12";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<Business> getAll() throws SQLException {
    	List<Business> list = new ArrayList<>();
        Connection conn = BusinessDAO.getConnection();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM sfbus");

        while (rs.next()) {
            Business b = new Business(
                rs.getString("id"),
                rs.getString("ownership_name"),
                rs.getString("DBA Name"),
                rs.getString("street_address"),
                rs.getString("city"),
                rs.getString("state"),
                rs.getString("zip_code")
            );
            list.add(b);
        }
        
        return list;
    }
    	
}



	


