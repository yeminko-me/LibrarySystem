package librarysystem.ui;

import java.time.LocalDate;
import javax.swing.JOptionPane;
import librarysystem.dao.UserDAO;
import librarysystem.dao.BookManagementDAO;
import librarysystem.model.User;
import librarysystem.model.BookManagement;

public class AdminForm extends javax.swing.JFrame {

    public AdminForm() {
        initComponents();
        loadUserTable();
        loadBookTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblUserList = new javax.swing.JLabel();
        spUsers = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        lblUserName = new javax.swing.JLabel();
        txtNewUserName = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JTextField();
        lblRole = new javax.swing.JLabel();
        cmbRole = new javax.swing.JComboBox<>();
        btnRegisterUser = new javax.swing.JButton();
        lblBookList = new javax.swing.JLabel();
        spBooks = new javax.swing.JScrollPane();
        tblBooks = new javax.swing.JTable();
        lblBookName = new javax.swing.JLabel();
        txtNewBookName = new javax.swing.JTextField();
        lblAuthor = new javax.swing.JLabel();
        txtNewAuthorName = new javax.swing.JTextField();
        lblPublishDate = new javax.swing.JLabel();
        txtNewPublishDate = new javax.swing.JTextField();
        btnRegisterBook = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("管理者画面");

        lblUserList.setText("ユーザー一覧");

        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] {"ユーザーID", "ユーザー名", "パスワード", "権限"}
        ));
        spUsers.setViewportView(tblUsers);

        lblUserName.setText("ユーザー名");

        lblPassword.setText("パスワード");

        lblRole.setText("権限");

        cmbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "管理者", "一般ユーザー" }));

        btnRegisterUser.setText("ユーザー登録");
        btnRegisterUser.addActionListener(this::btnRegisterUserActionPerformed);

        lblBookList.setText("図書一覧");

        tblBooks.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] {"図書ID", "図書名", "作家名", "出版年月日", "貸出中"}
        ));
        spBooks.setViewportView(tblBooks);

        lblBookName.setText("図書名");

        lblAuthor.setText("作家名");

        lblPublishDate.setText("出版年月日");

        btnRegisterBook.setText("図書登録");
        btnRegisterBook.addActionListener(this::btnRegisterBookActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(layout.createParallelGroup()
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblUserList)
                    .addComponent(spUsers, 400, 400, 400)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup()
                            .addComponent(lblUserName)
                            .addComponent(lblPassword)
                            .addComponent(lblRole))
                        .addGroup(layout.createParallelGroup()
                            .addComponent(txtNewUserName)
                            .addComponent(txtNewPassword)
                            .addComponent(cmbRole)))
                    .addComponent(btnRegisterUser))
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblBookList)
                    .addComponent(spBooks, 400, 400, 400)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup()
                            .addComponent(lblBookName)
                            .addComponent(lblAuthor)
                            .addComponent(lblPublishDate))
                        .addGroup(layout.createParallelGroup()
                            .addComponent(txtNewBookName)
                            .addComponent(txtNewAuthorName)
                            .addComponent(txtNewPublishDate)))
                    .addComponent(btnRegisterBook)))
        );

        layout.setVerticalGroup(layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblUserList)
                    .addComponent(spUsers, 200, 200, 200)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblUserName)
                        .addComponent(txtNewUserName))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPassword)
                        .addComponent(txtNewPassword))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblRole)
                        .addComponent(cmbRole))
                    .addComponent(btnRegisterUser))
                .addGroup(layout.createSequentialGroup()
                    .addComponent(lblBookList)
                    .addComponent(spBooks, 200, 200, 200)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblBookName)
                        .addComponent(txtNewBookName))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblAuthor)
                        .addComponent(txtNewAuthorName))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPublishDate)
                        .addComponent(txtNewPublishDate))
                    .addComponent(btnRegisterBook)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterUserActionPerformed
        String userName = txtNewUserName.getText().trim();
        String password = txtNewPassword.getText().trim();
        int roleFlag = cmbRole.getSelectedIndex();

        if (userName.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "すべての項目を入力してください");
            return;
        }

        User newUser = new User();
        newUser.setUserName(userName);
        newUser.setPassword(password);
        newUser.setRoleFlag(roleFlag);

        UserDAO userDAO = new UserDAO();
        boolean success = userDAO.insert(newUser);

        if (success) {
            JOptionPane.showMessageDialog(this, "ユーザーを登録しました");
            txtNewUserName.setText("");
            txtNewPassword.setText("");
            cmbRole.setSelectedIndex(0);
            loadUserTable();
        } else {
            JOptionPane.showMessageDialog(this, "ユーザー登録に失敗しました");
        }
    }//GEN-LAST:event_btnRegisterUserActionPerformed

    private void btnRegisterBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterBookActionPerformed
        String bookName = txtNewBookName.getText().trim();
        String authorName = txtNewAuthorName.getText().trim();
        String publishDateStr = txtNewPublishDate.getText().trim();

        if (bookName.isEmpty() || authorName.isEmpty() || publishDateStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "すべての項目を入力してください");
            return;
        }

        LocalDate publishDate;
        try {
            publishDate = LocalDate.parse(publishDateStr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "出版年月日は yyyy-MM-dd 形式で入力してください");
            return;
        }

        BookManagement newBook = new BookManagement();
        newBook.setBookName(bookName);
        newBook.setAuthorName(authorName);
        newBook.setPublishDate(publishDate);
        newBook.setLendingFlag(0);
        newBook.setLendingUserId(null);

        BookManagementDAO bookDAO = new BookManagementDAO();
        boolean success = bookDAO.insert(newBook);

        if (success) {
            JOptionPane.showMessageDialog(this, "図書を登録しました");
            txtNewBookName.setText("");
            txtNewAuthorName.setText("");
            txtNewPublishDate.setText("");
            loadBookTable();
        } else {
            JOptionPane.showMessageDialog(this, "図書登録に失敗しました");
        }
    }//GEN-LAST:event_btnRegisterBookActionPerformed

    private void loadUserTable() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblUsers.getModel();
        model.setRowCount(0);

        UserDAO userDAO = new UserDAO();
        for (User u : userDAO.findAll()) {
            String role = (u.getRoleFlag() == 0) ? "管理者" : "ユーザー";
            model.addRow(new Object[]{u.getUserId(), u.getUserName(), u.getPassword(), role});
        }
    }

    private void loadBookTable() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBooks.getModel();
        model.setRowCount(0);

        BookManagementDAO bookDAO = new BookManagementDAO();
        for (BookManagement b : bookDAO.findAll()) {
            String status = (b.getLendingFlag() == 1) ? "貸出中" : "貸出可能";
            model.addRow(new Object[]{b.getBookId(), b.getBookName(), b.getAuthorName(), b.getPublishDate(), status});
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegisterBook;
    private javax.swing.JButton btnRegisterUser;
    private javax.swing.JComboBox<String> cmbRole;
    private javax.swing.JLabel lblAuthor;
    private javax.swing.JLabel lblBookList;
    private javax.swing.JLabel lblBookName;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblPublishDate;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblUserList;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JScrollPane spBooks;
    private javax.swing.JScrollPane spUsers;
    private javax.swing.JTable tblBooks;
    private javax.swing.JTable tblUsers;
    private javax.swing.JTextField txtNewAuthorName;
    private javax.swing.JTextField txtNewBookName;
    private javax.swing.JTextField txtNewPassword;
    private javax.swing.JTextField txtNewPublishDate;
    private javax.swing.JTextField txtNewUserName;
    // End of variables declaration//GEN-END:variables
}
