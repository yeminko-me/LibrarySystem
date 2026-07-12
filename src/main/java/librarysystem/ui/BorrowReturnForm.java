package librarysystem.ui;

import javax.swing.JOptionPane;
import librarysystem.dao.BookManagementDAO;
import librarysystem.model.BookManagement;
import librarysystem.model.User;

public class BorrowReturnForm extends javax.swing.JFrame {

    private User loginUser;

    public BorrowReturnForm(User loginUser) {
        this.loginUser = loginUser;
        initComponents();
        setTitle("貸出・返却画面 (" + loginUser.getUserName() + ")");
        loadBookTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblBookList = new javax.swing.JLabel();
        spBooks = new javax.swing.JScrollPane();
        tblBooks = new javax.swing.JTable();
        btnBorrow = new javax.swing.JButton();
        btnReturn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLayout(null);

        lblBookList.setText("図書一覧");
        lblBookList.setBounds(20, 20, 100, 25);
        add(lblBookList);

        tblBooks.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] {"図書ID", "図書名", "作家名", "出版年月日", "貸出状況"}
        ));
        spBooks.setViewportView(tblBooks);
        spBooks.setBounds(20, 50, 540, 250);
        add(spBooks);

        btnBorrow.setText("貸出");
        btnBorrow.setBounds(150, 320, 100, 30);
        btnBorrow.addActionListener(this::btnBorrowActionPerformed);
        add(btnBorrow);

        btnReturn.setText("返却");
        btnReturn.setBounds(320, 320, 100, 30);
        btnReturn.addActionListener(this::btnReturnActionPerformed);
        add(btnReturn);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBorrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrowActionPerformed
        int selectedRow = tblBooks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "図書を選択してください");
            return;
        }

        int bookId = (int) tblBooks.getValueAt(selectedRow, 0);

        BookManagementDAO bookDAO = new BookManagementDAO();
        BookManagement book = bookDAO.findById(bookId);

        if (book.getLendingFlag() == 1) {
            JOptionPane.showMessageDialog(this, "この図書は既に貸出中です");
            return;
        }

        boolean success = bookDAO.updateLendingStatus(bookId, 1, loginUser.getUserId());

        if (success) {
            JOptionPane.showMessageDialog(this, "貸出しました");
            loadBookTable();
        } else {
            JOptionPane.showMessageDialog(this, "貸出に失敗しました");
        }
    }//GEN-LAST:event_btnBorrowActionPerformed

    private void btnReturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReturnActionPerformed
        int selectedRow = tblBooks.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "図書を選択してください");
            return;
        }

        int bookId = (int) tblBooks.getValueAt(selectedRow, 0);

        BookManagementDAO bookDAO = new BookManagementDAO();
        BookManagement book = bookDAO.findById(bookId);

        if (book.getLendingFlag() == 0) {
            JOptionPane.showMessageDialog(this, "この図書は貸出されていません");
            return;
        }

        if (book.getLendingUserId() == null || !book.getLendingUserId().equals(loginUser.getUserId())) {
            JOptionPane.showMessageDialog(this, "この図書を借りたユーザーのみ返却できます");
            return;
        }

        boolean success = bookDAO.updateLendingStatus(bookId, 0, null);

        if (success) {
            JOptionPane.showMessageDialog(this, "返却しました");
            loadBookTable();
        } else {
            JOptionPane.showMessageDialog(this, "返却に失敗しました");
        }
    }//GEN-LAST:event_btnReturnActionPerformed

    private void loadBookTable() {
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblBooks.getModel();
        model.setRowCount(0);

        BookManagementDAO bookDAO = new BookManagementDAO();
        for (BookManagement b : bookDAO.findAll()) {
            String status = (b.getLendingFlag() == 1) ? "貸出中" : "貸出可能";
            model.addRow(new Object[]{
                b.getBookId(), b.getBookName(), b.getAuthorName(),
                b.getPublishDate(), status
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBorrow;
    private javax.swing.JButton btnReturn;
    private javax.swing.JLabel lblBookList;
    private javax.swing.JScrollPane spBooks;
    private javax.swing.JTable tblBooks;
    // End of variables declaration//GEN-END:variables
}
