import java.sql.*;
import java.util.ArrayList;

public class LoanRepository {

    public void borrowBook(Loan loan) {
        try (Connection conn = Database.connect()) {
            String sql = "INSERT INTO loans(bookId, studentId, dateBorrowed) VALUES(?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, loan.getBookId());
            ps.setInt(2, loan.getStudentId());
            ps.setString(3, loan.getDateBorrowed());
            ps.execute();
            System.out.println("Kitap ödünç verildi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    public void returnBook(int id, String dateReturned) {
    try (Connection conn = Database.connect()) {
        String sql = "UPDATE loans SET dateReturned=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dateReturned);
        ps.setInt(2, id);
        int count = ps.executeUpdate();

        if (count == 0) {
            System.out.println("Bu ID ile bir ödünç kaydı bulunamadı.");
        } else {
            System.out.println("Kitap iade edildi.");
        }
    } catch (Exception e) {
        System.out.println("Hata: " + e.getMessage());
    }
    }


    public ArrayList<Loan> getAll() {
        ArrayList<Loan> list = new ArrayList<>();
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM loans";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Loan(
                        rs.getInt("id"),
                        rs.getInt("bookId"),
                        rs.getInt("studentId"),
                        rs.getString("dateBorrowed"),
                        rs.getString("dateReturned")));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return list;
    }

    public Loan getById(int id) {
        try (Connection conn = Database.connect()) {
            String sql = "SELECT * FROM loans WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Loan(
                        rs.getInt("id"),
                        rs.getInt("bookId"),
                        rs.getInt("studentId"),
                        rs.getString("dateBorrowed"),
                        rs.getString("dateReturned"));
            }
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return null;
    }
    
    public boolean isBookBorrowed(int bookId) {
    try (Connection conn = Database.connect()) {
        String sql = "SELECT * FROM loans WHERE bookId=? AND dateReturned IS NULL";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, bookId);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    } catch (Exception e) {
        System.out.println("Kontrol hatası: " + e.getMessage());
        return false;
    }
    }

}
