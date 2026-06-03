import java.sql.*;

public class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/college";
    String user = "root";
    String password = "Nhars@235gn";

    public void insertStudent(int id, String name, int age) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            url,
                            user,
                            password);

            String query =
                    "INSERT INTO students VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);

            ps.executeUpdate();

            System.out.println("Student inserted successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateStudent(int id,
                              String newName,
                              int newAge) {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            url,
                            user,
                            password);

            String query =
                    "UPDATE students SET name=?, age=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, newName);
            ps.setInt(2, newAge);
            ps.setInt(3, id);

            ps.executeUpdate();

            System.out.println("Student updated successfully");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}