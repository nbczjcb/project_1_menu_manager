package login_Menu;

import javax.swing.*;
import menu.Menu_Father;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Login_Menu_father extends JFrame {
   
    private JPasswordField passwordField;
    private JTextField usernameField; // Thêm trường nhập username

    public Login_Menu_father() {
        setTitle("Login");
        setSize(300, 200); // Tăng kích thước cửa sổ để chứa thêm trường username
        setLayout(null);
        setLocationRelativeTo(null);// đặt vị trí cửa sổ chính giữa màn hình .

        // thêm màu nhưng chưa hoàn thành .
       JFrame jFrame= new JFrame();
       JPanel panel= new JPanel();
       panel.setBackground(Color.BLUE);
       jFrame.add(panel);// van khong the duoc 
       
   	JPanel titalepanel= new JPanel();
   	titalepanel.setBackground(Color.pink);
   	titalepanel.setLayout(new FlowLayout(FlowLayout.CENTER));
   	jFrame.add(titalepanel);
   	//
        // JLabel và JTextField cho Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(20, 30, 80, 25);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(100, 30, 150, 25);
        add(usernameField);

        // JLabel và JPasswordField cho Password
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(20, 70, 80, 25);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(100, 70, 150, 25);
        add(passwordField);

        // Nút Login
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 110, 80, 25);
        add(loginButton);

        // Xử lý sự kiện khi nhấn nút "Login"
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText(); // Lấy giá trị username
                String password = new String(passwordField.getPassword()); // Lấy giá trị password

                // Kiểm tra thông tin đăng nhập
                if (authenticate(username, password)) {
                    JOptionPane.showMessageDialog(Login_Menu_father.this, "Login successful!");
                    openMenu(); // Mở menu
                } else {
                    JOptionPane.showMessageDialog(Login_Menu_father.this, "Invalid username or password!");
                }
            }
        });

        setVisible(true);
    }
    // Phương thức kiểm tra thông tin đăng nhập
    private boolean authenticate(String username, String password) {
        // Kiểm tra username và password
        return "aaa".equals(username) && "321".equals(password); // Tên đăng nhập và mật khẩu mặc định
    } // mật khẩu và tên đăng nhập 

    // Phương thức mở menu
    private void openMenu() {
        new Menu_Father(); // Hiển thị màn hình menu
        dispose(); // Đóng cửa sổ đăng nhập
    }

    // Phương thức main để khởi chạy chương trình
    public static void main(String[] args) {
        new Login_Menu_father(); // Hiển thị giao diện đăng nhập
    }
}
