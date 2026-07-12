package librarysystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import librarysystem.model.User;
import librarysystem.util.DBConnection;

public class UserDAO {

    private static final String TABLE = "ユーザーマスタ";
    private static final String COL_ID = "ユーザーID";
    private static final String COL_NAME = "ユーザー名";
    private static final String COL_PASS = "パスワード";
    private static final String COL_ROLE = "ユーザー権限フラグ";

    private static final String SELECT_ALL = "SELECT * FROM " + TABLE;
    private static final String BY_ID = " WHERE " + COL_ID + " = ?";
    private static final String BY_NAME = " WHERE " + COL_NAME + " = ?";
    private static final String BY_NAME_AND_PASS = " WHERE " + COL_NAME + " = ? AND " + COL_PASS + " = ?";

    public Optional<User> findByUserName(String userName) {
        String sql = SELECT_ALL + BY_NAME;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userName);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            System.err.println("findByUserName error: " + e.getMessage());
            return Optional.empty();
        }
    }

    public Optional<User> findById(int userId) {
        String sql = SELECT_ALL + BY_ID;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            System.err.println("findById error: " + e.getMessage());
            return Optional.empty();
        }
    }

    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("findAll error: " + e.getMessage());
        }
        return list;
    }

    public User login(String userName, String password) {
        String sql = SELECT_ALL + BY_NAME_AND_PASS;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userName);
            pstmt.setString(2, password);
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

    public boolean insert(User user) {
        String sql = "INSERT INTO " + TABLE + " (" + COL_NAME + ", " + COL_PASS + ", " + COL_ROLE + ") VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getUserName());
            pstmt.setString(2, user.getPassword());
            pstmt.setInt(3, user.getRoleFlag());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("insert error: " + e.getMessage());
        }
        return false;
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getInt(COL_ID));
        user.setUserName(rs.getString(COL_NAME));
        user.setPassword(rs.getString(COL_PASS));
        user.setRoleFlag(rs.getInt(COL_ROLE));
        return user;
    }
}
