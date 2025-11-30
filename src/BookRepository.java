import java.sql.*;
import java.util.ArrayList;

public class BookRepository {

    public void add(Book book) {
        try (Connection conn = Database.connect()) {
            String sql = "INSERT INTO books(title, author, year) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getYear());
            ps.execute();
            System.out.println("Kitap eklendi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void update(Book book) {
        try (Connection conn = Database.connect()) {
            String sql = "UPDATE books SET title=?, author=?, year=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getYear());
            ps.setInt(4, book.getId());
            ps.execute();
            System.out.println("Kitap güncellendi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try (Connection conn = Database.connect()) {
            String sql = "DELETE FROM books WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.execute();
            System.out.println("Kitap silindi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public Book getById(int id) {
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM books WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return null;
    }

    public ArrayList<Book> getAll() {
        ArrayList<Book> list = new ArrayList<>();
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM books";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year")));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return list;
    }
}
