import java.sql.*;
class DBConnection {
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/college_db",
            "root",
            "root"
        );
    }
}
//insertion
public void insertStudent() throws Exception {
    Connection con = DBConnection.getConnection();
    String sql = "INSERT INTO students VALUES(?,?,?,?,?)";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, 101);
    ps.setString(2, "Ravi");
    ps.setInt(3, 20);
    ps.setString(4, "CSE");
    ps.setDouble(5, 85.5);
    ps.executeUpdate();
    System.out.println("Student Inserted Successfully");
    con.close();
}
//display
public void displayStudents() throws Exception {
    Connection con = DBConnection.getConnection();
    String sql = "SELECT * FROM students";
    PreparedStatement ps = con.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();
    while (rs.next()) {
        System.out.println(rs.getInt(1) + " " +
        rs.getString(2) + " " +
        rs.getInt(3) + " " +
        rs.getString(4) + " " +
        rs.getDouble(5));
    }
    con.close();
}
//update
public void updateStudent() throws Exception {
    Connection con = DBConnection.getConnection();
    String sql = "UPDATE students SET marks=? WHERE student_id=?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setDouble(1, 90.0);
    ps.setInt(2, 101);
    ps.executeUpdate();
    System.out.println("Student Updated Successfully");
    con.close();
}
//delete
public void deleteStudent() throws Exception {
    Connection con = DBConnection.getConnection();
    String sql = "DELETE FROM students WHERE student_id=?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, 101);
    ps.executeUpdate();
    System.out.println("Student Deleted Successfully");
    con.close();
}