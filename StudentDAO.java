import java.sql.*;
import java.util.*;

public class StudentDAO {

    public void addStudent(Student student) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO students(name,email,course) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());

            ps.executeUpdate();

            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getString("course")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStudent(int id, String course) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE students SET course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, course);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Student updated successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteStudent(int id) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student deleted successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}