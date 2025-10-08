package subMenu;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PhuotrinhB2 extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextField aField, bField, cField; // Các ô nhập cho hệ số a, b, c
    private JLabel resultLabel; // Hiển thị kết quả

    public PhuotrinhB2() {
    }
    public void Display05() {
        // Cài đặt JFrame
        setTitle("Quadratic Equation Solver");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(5, 2, 10, 10)); // Lưới 5 hàng, 2 cột

        // Tạo các thành phần giao diện
        JLabel aLabel = new JLabel("Enter a:");
        aField = new JTextField();
        JLabel bLabel = new JLabel("Enter b:");
        bField = new JTextField();
        JLabel cLabel = new JLabel("Enter c:");
        cField = new JTextField();
        JButton solveButton = new JButton("Solve");
        resultLabel = new JLabel("Result: ", SwingConstants.CENTER);

        // Thêm thành phần vào JFrame
        add(aLabel);
        add(aField);
        add(bLabel);
        add(bField);
        add(cLabel);
        add(cField);
        add(new JLabel()); // Dòng trống
        add(solveButton);
        add(new JLabel()); // Dòng trống
        add(resultLabel);

        // Gắn sự kiện cho nút "Solve"
        solveButton.addActionListener(new SolveActionListener());

        // Hiển thị cửa sổ
        setVisible(true);
    }

    // Lớp xử lý sự kiện cho nút "Solve"
    private class SolveActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                // Lấy giá trị từ các ô nhập
                double a = Double.parseDouble(aField.getText());
                double b = Double.parseDouble(bField.getText());
                double c = Double.parseDouble(cField.getText());

                // Kiểm tra giá trị a
                if (a == 0) {
                    resultLabel.setText("This is not a quadratic equation!");
                    return;
                }

                // Tính delta
                double delta = b * b - 4 * a * c;

                // Xét nghiệm của phương trình
                if (delta > 0) {
                    double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                    double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                    resultLabel.setText(String.format("Two solutions: x1 = %.2f, x2 = %.2f", x1, x2));
                } else if (delta == 0) {
                    double x = -b / (2 * a);
                    resultLabel.setText(String.format("One solution: x = %.2f", x));
                } else {
                    resultLabel.setText("No real solutions (Delta < 0).");
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter valid numbers!");
            }
        }
    }
}


	
	
	
	
	
	
	
	
