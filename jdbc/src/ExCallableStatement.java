import java.io.IOException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Map;

public class ExCallableStatement {

    public static void main(String[] args) {
        Map<String, String> envData;
        try {
            envData = LoadEnv.getKeys();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        testFunction(envData);
        testProcedure(envData);
    }

    //SQL function
    static void testFunction(Map<String, String> envData) {
        String call = "{? = call fn_dept_headcount(?)}";

        try (Connection conn = DriverManager.getConnection(envData.get("DB_URL"), envData.get("DB_USER"), envData.get("DB_PASSWORD"))) {
            try (CallableStatement cs = conn.prepareCall(call)) {
                cs.registerOutParameter(1, Types.BIGINT);
                cs.setInt(2, 1);
                cs.execute();

                System.out.println("Engineering headcount = " + cs.getLong(1));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //Procedure
    static void testProcedure(Map<String, String> envData) {
        String call = "call pr_give_raise(?, ?)";
        String selectQuery = "select salary from employees where emp_id = ?";

        try (Connection conn = DriverManager.getConnection(envData.get("DB_URL"), envData.get("DB_USER"), envData.get("DB_PASSWORD"))) {
            conn.setAutoCommit(false);

            try (CallableStatement cs = conn.prepareCall(call);
                 PreparedStatement ps = conn.prepareStatement(selectQuery)) {

                ps.setInt(1, 6);
                System.out.print("salary before = ");
                ResultSet rs = ps.executeQuery();
                rs.next();
                System.out.print(rs.getBigDecimal(1));
                cs.setInt(1, 6);                          //emp_id = 6
                cs.setBigDecimal(2, new BigDecimal("10")); //10 percent raise
                cs.execute();

                System.out.print("\nsalary after  = ");
                rs = ps.executeQuery();
                rs.next();
                System.out.print(rs.getBigDecimal(1));
            } finally {
                conn.rollback();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
output:
Engineering headcount = 5
salary before = 90000.00
salary after  = 99000.00
 */