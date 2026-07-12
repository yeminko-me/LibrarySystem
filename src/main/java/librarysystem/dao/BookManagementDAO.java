package librarysystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import librarysystem.model.BookManagement;
import librarysystem.util.DBConnection;

public class BookManagementDAO {

    public BookManagement findById(int bookId) {
        String sql = "SELECT * FROM 図書管理 WHERE 図書ID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<BookManagement> findAll() {
        List<BookManagement> list = new ArrayList<>();
        String sql = "SELECT * FROM 図書管理";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<BookManagement> findByLendingUserId(int lendingUserId) {
        List<BookManagement> list = new ArrayList<>();
        String sql = "SELECT * FROM 図書管理 WHERE 貸出ユーザーID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, lendingUserId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<BookManagement> findByLendingFlag(int lendingFlag) {
        List<BookManagement> list = new ArrayList<>();
        String sql = "SELECT * FROM 図書管理 WHERE 貸出フラグ = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, lendingFlag);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(BookManagement book) {
        String sql = "INSERT INTO 図書管理 (図書名, 作家名, 出版年月日, 貸出フラグ, 貸出ユーザーID) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, book.getBookName());
            pstmt.setString(2, book.getAuthorName());
            pstmt.setDate(3, java.sql.Date.valueOf(book.getPublishDate()));
            pstmt.setInt(4, book.getLendingFlag());
            if (book.getLendingUserId() == null) {
                pstmt.setNull(5, java.sql.Types.INTEGER);
            } else {
                pstmt.setInt(5, book.getLendingUserId());
            }
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateLendingStatus(int bookId, int lendingFlag, Integer lendingUserId) {
        String sql = "UPDATE 図書管理 SET 貸出フラグ = ?, 貸出ユーザーID = ? WHERE 図書ID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, lendingFlag);
            if (lendingUserId == null) {
                pstmt.setNull(2, java.sql.Types.INTEGER);
            } else {
                pstmt.setInt(2, lendingUserId);
            }
            pstmt.setInt(3, bookId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int bookId) {
        String sql = "DELETE FROM 図書管理 WHERE 図書ID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, bookId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private BookManagement mapRow(ResultSet rs) throws SQLException {
        BookManagement book = new BookManagement();
        book.setBookId(rs.getInt("図書ID"));
        book.setBookName(rs.getString("図書名"));
        book.setAuthorName(rs.getString("作家名"));
        book.setPublishDate(rs.getObject("出版年月日", LocalDate.class));
        book.setLendingFlag(rs.getInt("貸出フラグ"));
        int id = rs.getInt("貸出ユーザーID");
        if (rs.wasNull()) {
            book.setLendingUserId(null);
        } else {
            book.setLendingUserId(id);
        }
        return book;
    }
}
