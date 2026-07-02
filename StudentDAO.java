import java.sql.*;

public class StudentDAO {

    public void addStudent(int id, String name, int age, String course) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO students VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("name") + " "
                                + rs.getInt("age") + " "
                                + rs.getString("course"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateStudent(int id, int age) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE students SET age=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, age);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student Updated Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM students WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}