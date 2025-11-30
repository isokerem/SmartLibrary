import java.sql.*;
import java.util.ArrayList;

public class StudentRepository {

    public void add(Student student) {
        try (Connection conn = Database.connect()) {
            String sql = "INSERT INTO students(name, department) VALUES(?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.execute();
            System.out.println("Öğrenci eklendi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void update(Student student) {
        try (Connection conn = Database.connect()) {
            String sql = "UPDATE students SET name=?, department=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getId());
            ps.execute();
            System.out.println("Öğrenci güncellendi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try (Connection conn = Database.connect()) {
            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            System.out.println("Öğrenci silindi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public Student getById(int id) {
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Student> getAll() {
        ArrayList<Student> list = new ArrayList<>();
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM students";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department")));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return list;
    }
}
