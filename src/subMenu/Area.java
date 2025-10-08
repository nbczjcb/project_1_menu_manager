package subMenu;
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Area {
	    private JFrame frame;
	    private JTextField input1, input2;
	    private JLabel resultLabel;
 
	    public Area() {
	    	
	    }
	    // dung phương thức display để hiển thịc chương trình .
	    public void Display() {
	        frame = new JFrame("Area Calculator");
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setSize(400, 300);
	        frame.setLayout(new FlowLayout());
	        frame.setLocationRelativeTo(null);// chính giữa màn hình .
	        
	        // Nhập các thông số
	        frame.add(new JLabel("Enter first value:"));
	        input1 = new JTextField(10);
	        frame.add(input1);

	        frame.add(new JLabel("Enter second value (if applicable):"));
	        input2 = new JTextField(10);
	        frame.add(input2);

	        // Kết quả
	        resultLabel = new JLabel("Result: ");
	        frame.add(resultLabel);

	        // Nút tính diện tích
	        JButton calculateButton = new JButton("Calculate Area");
	        calculateButton.addActionListener(new ActionListener() {// gán phép tính với chương trình xử lý .
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                String shape = JOptionPane.showInputDialog(frame, "Enter shape (rectangle, square, triangle, trapezoid, circle):");

	                try {
	                    double area = 0;
	                    double value1 = Double.parseDouble(input1.getText());
	                    
	                    String text = input2.getText(); // Lấy chuỗi từ JTextField
	                    double value2; // Biến để lưu giá trị số

	                    if (text.isEmpty()) {
	                        value2 = 0; // Nếu chuỗi rỗng, gán giá trị mặc định là 0
	                    } else {
	                        value2 = Double.parseDouble(text); // Nếu không, chuyển chuỗi thành số thực
	                    }

	                    switch (shape.toLowerCase()) {
	                        case "rectangle":
	                            area = value1 * value2; // Diện tích hình chữ nhật
	                            break;
	                        case "square":
	                            area = value1 * value1; // Diện tích hình vuông
	                            break;
	                        case "triangle":
	                            area = 0.5 * value1 * value2; // Diện tích tam giác
	                            break;
	                        case "trapezoid":
	                            area = 0.5 * (value1 + value2) * Double.parseDouble(JOptionPane.showInputDialog(frame, "Enter height:"));
	                            break;
	                        case "circle":
	                            area = Math.PI * value1 * value1; // Diện tích hình tròn
	                            break;
	                        default:
	                            JOptionPane.showMessageDialog(frame, "Invalid shape entered.");
	                            return;
	                    }

	                    resultLabel.setText("Area: " + area);

	                } catch (NumberFormatException ex) {
	                    JOptionPane.showMessageDialog(frame, "Invalid input. Please enter valid numbers.");
	                }
	            }
	        });
	        frame.add(calculateButton);

	        // Hiển thị cửa sổ
	        frame.setVisible(true);
	    }

	    public static void main(String[] args) {
	        new Area();
	    }
	}

