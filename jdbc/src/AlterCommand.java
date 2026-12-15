import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Map;

public class AlterCommand {
    public static void main(String[] args) {
        Map<String, String> envData;
        try {
            envData = LoadEnv.getKeys();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        String alterQuery = "alter table employees add column email varchar(50)";

        try (Connection conn = DriverManager.getConnection(envData.get("DB_URL"), envData.get("DB_USER"), envData.get("DB_PASSWORD"));
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(alterQuery);
            System.out.println("Table altered successfully.");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
