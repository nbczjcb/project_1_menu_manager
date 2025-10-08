package subMenu;	
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Calculator extends JFrame {
	   
		private static final long serialVersionUID = 1L;
		private JTextField display; // Ô hiển thị
	    private double num1 = 0, num2 = 0; // Lưu giá trị các số
	    private String operator = ""; // Lưu phép toán hiện tại

	    public Calculator() {
	    	Display03();
	    }
	    public void Display03() {
	        // Thiết lập JFrame
	        setTitle("Calculator");
	        setSize(300, 400);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLayout(new BorderLayout());
	        setLocationRelativeTo(null);

	        // Tạo ô hiển thị
	        display = new JTextField();
	        display.setFont(new Font("Arial", Font.BOLD, 24));
	        display.setHorizontalAlignment(JTextField.RIGHT);
	        display.setEditable(false);
	        add(display, BorderLayout.NORTH);

	        // Tạo bảng các nút số và phép toán
	        JPanel buttonPanel = new JPanel();
	        buttonPanel.setLayout(new GridLayout(4, 4, 5, 5));

	        // Danh sách các nút
	        String[] buttons = {
	            "7", "8", "9", "/",
	            "4", "5", "6", "*",
	            "1", "2", "3", "-",
	            "0", "C", "=", "+"
	        };

	        // Tạo nút và gắn sự kiện
	        for (String text : buttons) {
	            JButton button = new JButton(text);
	            button.setFont(new Font("Arial", Font.BOLD, 18));
	            button.addActionListener(new ButtonClickListener());
	            buttonPanel.add(button);
	        }

	        add(buttonPanel, BorderLayout.CENTER);

	        // Hiển thị cửa sổ
	        setVisible(true);
	    }

	    // Xử lý sự kiện khi nhấn nút
	    private class ButtonClickListener implements ActionListener {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            String command = ((JButton) e.getSource()).getText();

	            if (command.matches("[0-9]")) { // Nếu là số
	                display.setText(display.getText() + command);
	            } else if (command.equals("C")) { // Xóa tất cả
	                display.setText("");
	                num1 = num2 = 0;
	                operator = "";
	            } else if (command.equals("=")) { // Thực hiện phép toán
	                if (!operator.isEmpty() && !display.getText().isEmpty()) {
	                    num2 = Double.parseDouble(display.getText());
	                    double result = 0;

	                    switch (operator) {
	                        case "+": result = num1 + num2; break;
	                        case "-": result = num1 - num2; break;
	                        case "*": result = num1 * num2; break;
	                        case "/": 
	                            if (num2 != 0) result = num1 / num2;
	                            else display.setText("Error");
	                            break;
	                    }

	                    if (!display.getText().equals("Error")) {
	                        display.setText(String.valueOf(result));
	                    }
	                    operator = ""; // Reset phép toán
	                }
	            } else { // Là phép toán (+, -, *, /)
	                if (!display.getText().isEmpty()) {
	                    num1 = Double.parseDouble(display.getText());
	                    operator = command;
	                    display.setText("");
	                }
	            }
	        }
	    }
	    public static void main(String[] args) {
		 new Calculator();	
		}
	}
	

