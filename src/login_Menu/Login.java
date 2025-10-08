package login_Menu;

	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Login {
	   public Login() {
	        // Tạo JFrame (Cửa sổ chính)
	        JFrame frame = new JFrame("Login");
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setSize(400, 200);
	        frame.setLayout(null); // Sử dụng layout tự do
	        frame.setLocationRelativeTo(null);// ưindown chính giữa màn hình .

	        // Tạo các thành phần giao diện
	        JLabel userLabel = new JLabel("Username:");
	        userLabel.setBounds(50, 30, 80, 25); // Đặt vị trí
	        frame.add(userLabel);// thêm Uername .

	        JTextField userText = new JTextField();
	        userText.setBounds(150, 30, 150, 25);
	        frame.add(userText);

	        JLabel passLabel = new JLabel("Password:");
	        passLabel.setBounds(50, 70, 80, 25);
	        frame.add(passLabel);

	        JPasswordField passText = new JPasswordField();// tạo cửa sổ để nhập passwar
	        passText.setBounds(150, 70, 150, 25);
	        frame.add(passText);

	        JButton loginButton = new JButton("Login");// tạo nút đăng nhập 
	        loginButton.setBounds(150, 110, 80, 25);
	        frame.add(loginButton);

	        JLabel messageLabel = new JLabel(""); // Label để hiển thị thông báo
	        messageLabel.setBounds(50, 140, 300, 25);
	        messageLabel.setForeground(Color.RED);
	        frame.add(messageLabel);

	        // Xử lý sự kiện khi bấm nút "Login"
//	        loginButton.addActionListener(new ActionListener() {
//	            @Override
//	            public void actionPerformed(ActionEvent e) {
//	                String username = userText.getText();
	        loginButton.addActionListener(e -> {
	                    char[] passwordChars = passText.getPassword(); // Lấy mảng ký tự từ JPasswordField
	                    try {
	                        // Xử lý mật khẩu, ví dụ in ra màn hình (trong thực tế, không nên in mật khẩu!)
	                        System.out.println("Password entered: " + String.valueOf(passwordChars));
	                    } finally {
	                        // Xóa nội dung mảng để tăng bảo mật
	                        java.util.Arrays.fill(passwordChars, '\0');
	                    }
	                });

	                Object username = null;
					// Kiểm tra tài khoản
	                if (username.equals("lamlam") && loginButton.equals("12345")) {
	                    messageLabel.setText("Login successful!");
	                    messageLabel.setForeground(Color.GREEN);
	                } else {
	                    messageLabel.setText("Invalid username or password!");
	                }
	                // Hiển thị JFrame
	        frame.setVisible(true);
	            }
	       
	        
	   public static void main(String[] args) {
		new Login();
	}
	}
	
	
	
