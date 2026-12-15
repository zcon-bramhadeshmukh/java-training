import java.io.IOException;
import java.sql.*;
import java.util.Map;

public class JoinDemo {

    //joins
    public void printDepartmentEmployees(Connection conn) throws SQLException {
        String sql = "select e.first_name, d.dept_name from employees e join departments d on e.dept_id=d.dept_id;";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println("First name: " + rs.getString("first_name")
                            + " Department: " + rs.getString("dept_name"));
                }
            }
        }
    }

    //subquery
    public void printEmployeesByDepartment(Connection conn, String dept) throws SQLException {
        String sql = "select first_name from employees where dept_id in (select dept_id from departments where dept_name = ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dept);

            try (ResultSet rs = ps.executeQuery()) {
                System.out.print("Employees in " + dept + ":");
                while (rs.next()) {
                    System.out.print(" " + rs.getString("first_name"));
                }
            }
        }
    }

    public static void main(String[] args) {

        try {
            Map<String, String> envData = LoadEnv.getKeys();
            JoinDemo jd = new JoinDemo();

            Connection conn = DriverManager.getConnection(envData.get("DB_URL"), envData.get("DB_USER"), envData.get("DB_PASSWORD"));

            jd.printDepartmentEmployees(conn);

            jd.printEmployeesByDepartment(conn, "Engineering");

        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
