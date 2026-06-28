// Wajib import SQL!
import java.sql.*;

public class DatabaseConfig {
    
    // Static method agar bisa dipanggil tanpa perlu di-new oleh DAO
    public static Connection getConnection() throws SQLException {
        
        // Sesuaikan dengan nama databasemu: db_game
        String url = "jdbc:mysql://localhost:3306/db_game";
        String user = "root";
        String pass = "";
        
        // Menciptakan kunci koneksi ke XAMPP
        return DriverManager.getConnection(url, user, pass);
    }
}