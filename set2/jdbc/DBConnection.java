import java.sql.*;

class DBConnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db",
            "root",
            "root"
        );
    }
}
//insertion
String sql = "INSERT INTO employees VALUES(?,?,?,?,?)";
PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, 101);
ps.setString(2, "Ravi");
ps.setString(3, "Developer");
ps.setString(4, "CSE");
ps.setDouble(5, 35000);
ps.executeUpdate();
//display
String sql = "SELECT * FROM employees";
PreparedStatement ps = con.prepareStatement(sql);
ResultSet rs = ps.executeQuery();

while(rs.next()) {
    System.out.println(rs.getInt(1) + " " +
    rs.getString(2) + " " + rs.getString(3) + " " +
    rs.getString(4) + " " + rs.getDouble(5));
}
//delete
String sql = "DELETE FROM employees WHERE employee_id=?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, 101);
ps.executeUpdate();
//update
String sql = "UPDATE employees SET salary=? WHERE employee_id=?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setDouble(1, 40000);
ps.setInt(2, 101);
ps.executeUpdate();