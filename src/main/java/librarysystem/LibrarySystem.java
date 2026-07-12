package librarysystem;

import java.awt.Font;
import java.awt.EventQueue;
import javax.swing.UIManager;
import librarysystem.ui.LoginForm;

public class LibrarySystem {
    public static void main(String[] args) {
        Font f = new Font("Yu Gothic UI", Font.PLAIN, 14);
        UIManager.put("Label.font", f);
        UIManager.put("Button.font", f);
        UIManager.put("TextField.font", f);
        UIManager.put("PasswordField.font", f);
        UIManager.put("Table.font", f);
        UIManager.put("TableHeader.font", f);
        UIManager.put("ComboBox.font", f);

        EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
