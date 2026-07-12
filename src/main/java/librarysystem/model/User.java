package librarysystem.model;

import java.time.LocalDate;

public class User {
    private int userId;
    private String userName;
    private String password;
    private int roleFlag;

    public User() {}

    public User(int userId, String userName, String password, int roleFlag) {
        this.userId = userId;
        this.userName = userName;
        this.password = password;
        this.roleFlag = roleFlag;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getRoleFlag() { return roleFlag; }
    public void setRoleFlag(int roleFlag) { this.roleFlag = roleFlag; }
}
