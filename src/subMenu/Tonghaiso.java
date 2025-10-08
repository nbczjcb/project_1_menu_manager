package subMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Tonghaiso extends JFrame {
    private JTextField numberField1;
    private JTextField numberField2;
    private JButton calculateButton;
    private JLabel resultLabel;

    public Tonghaiso() {
        display17();
    }

    public void display17() {
        // Cài đặt JFrame
        setTitle("Sum Calculator");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Sử dụng BorderLayout với khoảng cách giữa các thành phần

        // Panel chứa các ô nhập liệu và nhãn
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Nhập số thứ nhất:"));
        numberField1 = new JTextField();
        inputPanel.add(numberField1);
        inputPanel.add(new JLabel("Nhập số thứ hai:"));
        numberField2 = new JTextField();
        inputPanel.add(numberField2);

        // Nút tính tổng
        calculateButton = new JButton("Tính Tổng");

        // Nhãn kết quả
        resultLabel = new JLabel("Kết quả: ", SwingConstants.CENTER);

        // Thêm các thành phần vào JFrame
        add(inputPanel, BorderLayout.CENTER);
        add(calculateButton, BorderLayout.SOUTH);
        add(resultLabel, BorderLayout.NORTH);

        // Xử lý sự kiện khi nhấn nút "Tính Tổng"
        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calculateSum();
            }
        });

        // Hiển thị JFrame
        setVisible(true);
    }

    private void calculateSum() {
        try {
            // Lấy số từ các JTextField và chuyển đổi sang số nguyên
            int num1 = Integer.parseInt(numberField1.getText());
            int num2 = Integer.parseInt(numberField2.getText());

            // Tính tổng
            int sum = num1 + num2;

            // Hiển thị kết quả
            resultLabel.setText("Kết quả: " + sum);
        } catch (NumberFormatException e) {
            // Xử lý lỗi khi nhập không phải số
            JOptionPane.showMessageDialog(this, "Vui lòng nhập số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new Tonghaiso();
    }
}
