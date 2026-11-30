//connection
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/store_db", "root", "root");
//insertion
String sql = "INSERT INTO products VALUES(?,?,?,?,?)";
PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, 201);
ps.setString(2, "Laptop");
ps.setString(3, "Electronics");
ps.setDouble(4, 45000);
ps.setInt(5, 10);
ps.executeUpdate();
//display
String sql = "SELECT * FROM products";
PreparedStatement ps = con.prepareStatement(sql);
ResultSet rs = ps.executeQuery();
while(rs.next()) {
    System.out.println(rs.getInt(1) + " " +
    rs.getString(2) + " " + rs.getString(3) + " " +
    rs.getDouble(4) + " " + rs.getInt(5));
}
//update
String sql = "UPDATE products SET price=? WHERE product_id=?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setDouble(1, 50000);
ps.setInt(2, 201);
ps.executeUpdate();
//delete
String sql = "DELETE FROM products WHERE product_id=?";
PreparedStatement ps = con.prepareStatement(sql);
ps.setInt(1, 201);
ps.executeUpdate();