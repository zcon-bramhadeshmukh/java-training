import java.io.IOException;
import java.sql.*;
import java.util.List;
import java.util.Map;

record Student(int id, String name, String email, int marks) {
}

public class ExBatchProcess {

    public static List<Student> getFiftyStudents() {
        return List.of(
                new Student(1, "Aarav Sharma", "aarav.sharma1@example.com", 92),
                new Student(2, "Diya Patel", "diya.patel2@example.com", 87),
                new Student(3, "Rohan Verma", "rohan.verma3@example.com", 76),
                new Student(4, "Ananya Iyer", "ananya.iyer4@example.com", 95),
                new Student(5, "Vikram Nair", "vikram.nair5@example.com", 68),
                new Student(6, "Meera Joshi", "meera.joshi6@example.com", 84),
                new Student(7, "Kabir Mehta", "kabir.mehta7@example.com", 79),
                new Student(8, "Sneha Kulkarni", "sneha.kulkarni8@example.com", 91),
                new Student(9, "Arjun Reddy", "arjun.reddy9@example.com", 73),
                new Student(10, "Pooja Deshmukh", "pooja.deshmukh10@example.com", 88),
                new Student(11, "Aditya Rao", "aditya.rao11@example.com", 81),
                new Student(12, "Neha Gupta", "neha.gupta12@example.com", 94),
                new Student(13, "Siddharth Menon", "siddharth.menon13@example.com", 65),
                new Student(14, "Kavya Pillai", "kavya.pillai14@example.com", 89),
                new Student(15, "Pranav Singh", "pranav.singh15@example.com", 77),
                new Student(16, "Riya Kapoor", "riya.kapoor16@example.com", 86),
                new Student(17, "Varun Malhotra", "varun.malhotra17@example.com", 72),
                new Student(18, "Ishita Chatterjee", "ishita.chatterjee18@example.com", 93),
                new Student(19, "Nikhil Bansal", "nikhil.bansal19@example.com", 80),
                new Student(20, "Tanvi Joshi", "tanvi.joshi20@example.com", 85),
                new Student(21, "Harshvardhan Kulkarni", "harshvardhan.kulkarni21@example.com", 78),
                new Student(22, "Shruti Sawant", "shruti.sawant22@example.com", 90),
                new Student(23, "Manish Tiwari", "manish.tiwari23@example.com", 64),
                new Student(24, "Nandini Hegde", "nandini.hegde24@example.com", 87),
                new Student(25, "Yashwant Chavan", "yashwant.chavan25@example.com", 75),
                new Student(26, "Simran Kaur", "simran.kaur26@example.com", 92),
                new Student(27, "Devansh Agarwal", "devansh.agarwal27@example.com", 83),
                new Student(28, "Aditi Gokhale", "aditi.gokhale28@example.com", 71),
                new Student(29, "Karan Gill", "karan.gill29@example.com", 88),
                new Student(30, "Pallavi Shetty", "pallavi.shetty30@example.com", 96),
                new Student(31, "Abhishek Pandey", "abhishek.pandey31@example.com", 69),
                new Student(32, "Trisha Mukherjee", "trisha.mukherjee32@example.com", 82),
                new Student(33, "Sameer Khan", "sameer.khan33@example.com", 74),
                new Student(34, "Bhavana Nambiar", "bhavana.nambiar34@example.com", 91),
                new Student(35, "Raghavendra Bhat", "raghavendra.bhat35@example.com", 79),
                new Student(36, "Aishwarya Pawar", "aishwarya.pawar36@example.com", 85),
                new Student(37, "Tarun Yadav", "tarun.yadav37@example.com", 67),
                new Student(38, "Malini Sundaram", "malini.sundaram38@example.com", 90),
                new Student(39, "Deepak Chauhan", "deepak.chauhan39@example.com", 76),
                new Student(40, "Sonal Bhosale", "sonal.bhosale40@example.com", 84),
                new Student(41, "Gaurav Mishra", "gaurav.mishra41@example.com", 89),
                new Student(42, "Kritika Sen", "kritika.sen42@example.com", 93),
                new Student(43, "Suresh Choudhary", "suresh.choudhary43@example.com", 62),
                new Student(44, "Farah Sheikh", "farah.sheikh44@example.com", 87),
                new Student(45, "Omkar Jadhav", "omkar.jadhav45@example.com", 78),
                new Student(46, "Divya Krishnan", "divya.krishnan46@example.com", 95),
                new Student(47, "Prateek Dubey", "prateek.dubey47@example.com", 74),
                new Student(48, "Swati Kulkarni", "swati.kulkarni48@example.com", 86),
                new Student(49, "Aman Saxena", "aman.saxena49@example.com", 81),
                new Student(50, "Janvi Shah", "janvi.shah50@example.com", 92)
        );
    }

    public static void insertStudentsBatch(Connection conn, List<Student> students) throws SQLException {
        String sql = "insert into students (name, email, marks) values (?, ?, ?)";

        conn.setAutoCommit(false);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Student s : students) {
                ps.setString(1, s.name());
                ps.setString(2, s.email());
                ps.setInt(3, s.marks());
                ps.addBatch();

            }
            ps.executeBatch();
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            System.out.println(e.getMessage());
        } finally {
            conn.rollback();
        }
    }

    public static void updateMarksBatch(Connection conn, List<Student> students) throws SQLException {
        String sql = "update students set marks = ? where email = ?";
        conn.setAutoCommit(false);

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Student s : students) {
                ps.setInt(1, s.marks());
                ps.setString(2, s.email());
                ps.addBatch();
            }
            ps.executeBatch();
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            System.out.println(e.getMessage());
        } finally {
            conn.rollback();
        }
    }

    public static void main(String[] args) {
        List<Student> list = getFiftyStudents();
        Map<String, String> envData;
        try {
            envData = LoadEnv.getKeys();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Connection conn = DriverManager.getConnection(envData.get("DB_URL"), envData.get("DB_USER"), envData.get("DB_PASSWORD"))) {
//            insertStudentsBatch(conn, list);
            updateMarksBatch(conn, list);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}
