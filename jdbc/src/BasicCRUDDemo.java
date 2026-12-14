import java.io.IOException;
import java.sql.*;
import java.util.Map;

public class BasicCRUDDemo {

    public void insertStudent(Connection conn, String name, String email, int marks) throws SQLException {
        String sql = "insert into students(name, email, marks) values (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, marks);

            ResultSet rs = ps.executeQuery();
        }
    }

    public void getAllStudents(Connection conn) throws SQLException {
        String sql = "select * from students";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID:" + rs.getInt("id") +
                        " | Name: " + rs.getString("name") +
                        "| Email: " + rs.getString("email") +
                        " | Marks:" + rs.getInt("marks"));
            }

        }
    }

    public int updateMarks(Connection conn, int id, int marks) throws SQLException {
        String sql = "update students set marks = ? where id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, marks);
            ps.setInt(2, id);
            return ps.executeUpdate();//return updated row's count
        }
    }

    public int deleteStudent(Connection conn, int id) throws SQLException {
        String sql = "delete from students where id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();//return deleted row's count
        }
    }

    public static void main(String[] args) {
        try {
            Map<String, String> map = LoadEnv.getKeys();
            BasicCRUDDemo demo = new BasicCRUDDemo();

            String url = map.get("DB_URL");
            String user = map.get("DB_USER");
            String password = map.get("DB_PASSWORD");
            try (Connection conn = DriverManager.getConnection(url, user, password)) {

//                demo.insertStudent(conn, "Bob", "bob@email.com", 88);
//                demo.insertStudent(conn, "Bramha", "bramha@email.com", 85);
//                demo.insertStudent(conn, "XYZ", "xyz@email.com", 65);

                System.out.println("Students inserted");

                System.out.println("\nAll students:");
                demo.getAllStudents(conn);

                int updated = demo.updateMarks(conn, 5, 90);
                System.out.println("\nUpdated rows: " + updated);
                demo.getAllStudents(conn);

                int deleted = demo.deleteStudent(conn, 6);
                System.out.println("\nDeleted rows: " + deleted);
                demo.getAllStudents(conn);
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
output:
Students inserted

All students:
ID:4 | Name: Bob| Email: bob@email.com | Marks:88
ID:5 | Name: Bramha| Email: bramha@email.com | Marks:85
ID:6 | Name: XYZ| Email: xyz@email.com | Marks:65

Updated rows: 1
ID:4 | Name: Bob| Email: bob@email.com | Marks:88
ID:6 | Name: XYZ| Email: xyz@email.com | Marks:65
ID:5 | Name: Bramha| Email: bramha@email.com | Marks:90

Deleted rows: 1
ID:4 | Name: Bob| Email: bob@email.com | Marks:88
ID:5 | Name: Bramha| Email: bramha@email.com | Marks:90
 */