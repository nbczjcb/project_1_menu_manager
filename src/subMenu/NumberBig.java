package subMenu;
/*
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberBig extends JFrame {

    private JTextField textField1;  // TextField nhập số thứ nhất
    private JTextField textField2;  // TextField nhập số thứ hai
    private JLabel resultLabel;     // Label hiển thị kết quả

    public NumberBig() {
        Display11();
    }

    public void Display11() {
        // Cài đặt cửa sổ
        setTitle("So Sánh Số Lớn");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Bố cục BorderLayout với khoảng cách 10px

        // Panel chứa các TextField và Label nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Nhập số thứ nhất:", JLabel.CENTER));
        textField1 = new JTextField();
        inputPanel.add(textField1);
        inputPanel.add(new JLabel("Nhập số thứ hai:", JLabel.CENTER));
        textField2 = new JTextField();
        inputPanel.add(textField2);
        add(inputPanel, BorderLayout.CENTER);

        // Nút so sánh
        JButton soSanh = new JButton("So Sánh Số Lớn");
        add(soSanh, BorderLayout.SOUTH);

        // Label hiển thị kết quả
        resultLabel = new JLabel("Kết quả sẽ hiển thị ở đây", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel, BorderLayout.NORTH);

        // Xử lý sự kiện khi nhấn nút
        soSanh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Lấy giá trị từ textField
                    double number1 = Double.parseDouble(textField1.getText());
                    double number2 = Double.parseDouble(textField2.getText());

                    // So sánh và hiển thị kết quả
                    if (number1 > number2) {
                        resultLabel.setText("Số lớn nhất là: " + number1);
                    } else if (number1 < number2) {
                        resultLabel.setText("Số lớn nhất là: " + number2);
                    } else {
                        resultLabel.setText("Hai số bằng nhau.");
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Không hợp lệ! Vui lòng nhập số.");
                }
            }
        });

        setLocationRelativeTo(null); // Căn giữa cửa sổ
        setVisible(true);
    }

    public static void main(String[] args) {
        new NumberBig();
    }
}
*/



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NumberBig extends JFrame {

    private JTextField textField1;  // TextField nhập số thứ nhất
    private JTextField textField2;  // TextField nhập số thứ hai
    private JLabel resultLabel;     // Label hiển thị kết quả

    public NumberBig() {
        Display11();
    }

    public void Display11() {
        // Cài đặt cửa sổ
        setTitle("So Sánh Số Lớn");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // Bố cục BorderLayout với khoảng cách 10px

        // Panel chứa các TextField và Label nhập liệu
        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        inputPanel.add(new JLabel("Nhập số thứ nhất:", JLabel.CENTER));
        textField1 = new JTextField();
        inputPanel.add(textField1);
        inputPanel.add(new JLabel("Nhập số thứ hai:", JLabel.CENTER));
        textField2 = new JTextField();
        inputPanel.add(textField2);
        add(inputPanel, BorderLayout.CENTER);

        // Nút so sánh
        JButton soSanh = new JButton("So Sánh Số Lớn");
        add(soSanh, BorderLayout.SOUTH);

        // Label hiển thị kết quả
       resultLabel = new JLabel("Kết quả là ", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel, BorderLayout.NORTH);

        // Xử lý sự kiện khi nhấn nút
        soSanh.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Lấy giá trị từ textField
                    double number1 = Double.parseDouble(textField1.getText());
                    double number2 = Double.parseDouble(textField2.getText());

                    // So sánh và hiển thị kết quả
                    if (number1 > number2) {
                        resultLabel.setText("Số lớn nhất là: " + number1);
                    } else if (number1 < number2) {
                        resultLabel.setText("Số lớn nhất là: " + number2);
                    } else {
                        resultLabel.setText("Hai số bằng nhau.");
                    }
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Không hợp lệ! Vui lòng nhập số.");
                }
            }
        });

        setLocationRelativeTo(null); // Căn giữa cửa sổ
        setVisible(true);
    }

    public static void main(String[] args) {
        new NumberBig();
    }
}
