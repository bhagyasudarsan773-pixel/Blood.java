import java.sql.*;
public class TestSql {
    public static void main(String[] args) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:sqlite:bloodbank.db");
        conn.setAutoCommit(false);
        PreparedStatement psH = conn.prepareStatement("INSERT INTO Hospitals(name, contact_number, address) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS);
        psH.setString(1, "Test");
        psH.setString(2, "123");
        psH.setString(3, "abc");
        psH.executeUpdate();
        ResultSet rsH = psH.getGeneratedKeys();
        int hId = 0;
        if (rsH.next()) hId = rsH.getInt(1);
        rsH.close(); psH.close();
        System.out.println("hId=" + hId);
        
        PreparedStatement psU = conn.prepareStatement("INSERT INTO Users(username, password_hash, role, donor_id, requester_id, hospital_id) VALUES(?,?,?,?,?,?)");
        psU.setString(1, "testuser" + System.currentTimeMillis());
        psU.setString(2, "pass");
        psU.setString(3, "Hospital");
        psU.setNull(4, java.sql.Types.INTEGER);
        psU.setNull(5, java.sql.Types.INTEGER);
        psU.setInt(6, hId);
        psU.executeUpdate();
        psU.close();
        conn.commit();
        System.out.println("Success");
    }
}
