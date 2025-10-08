package subMenu;
/*
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Choice_color extends JFrame {

    private JTextField colorInput;
    private JButton changeColorButton;
    private JPanel colorPanel;

    public Choice_color() {
    	display16();
    	}
    public void display16() {
    	
        setTitle("Color Changer");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel nhập màu
        JPanel inputPanel = new JPanel(new FlowLayout());
        colorInput = new JTextField(15);
        changeColorButton = new JButton("Đổi Màu");
        inputPanel.add(new JLabel("Nhập màu:"));
        inputPanel.add(colorInput);
        inputPanel.add(changeColorButton);
        add(inputPanel, BorderLayout.NORTH);

        // Panel để hiển thị màu
        colorPanel = new JPanel();
        colorPanel.setBackground(Color.WHITE); // Màu nền mặc định
        add(colorPanel, BorderLayout.CENTER);

        // Xử lý sự kiện khi nhấn nút đổi màu
        changeColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeColor();
            }
        });

        setVisible(true);
    }

    private void changeColor() {
        String colorName = colorInput.getText().trim().toLowerCase();

        // Chuyển đổi chuỗi thành màu
        Color newColor = getColorByName(colorName);

        if (newColor != null) {
            colorPanel.setBackground(newColor);
        } else {
            JOptionPane.showMessageDialog(this, "Màu không hợp lệ! Vui lòng nhập lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Color getColorByName(String colorName) {
        switch (colorName) {
            case "red":
                return Color.RED;
            case "blue":
                return Color.BLUE;
            case "green":
                return Color.GREEN;
            case "yellow":
                return Color.YELLOW;
            case "pink":
                return Color.PINK;
            case "black":
                return Color.BLACK;
            case "white":
                return Color.WHITE;
            case "gray":
                return Color.GRAY;
            case "orange":
                return Color.ORANGE;
            case "cyan":
                return Color.CYAN;
            case "magenta":
                return Color.MAGENTA;
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        	Choice_color colorChanger = new Choice_color();
            colorChanger.setVisible(true);
        });
    }
}*/



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Choice_color extends JFrame {

    private JTextField colorInput;
    private JButton changeColorButton;
    private JPanel colorPanel;

    public Choice_color() {
        display16();
    }

    public void display16() {
        setTitle("Color Changer");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel nhập màu
        JPanel inputPanel = new JPanel(new FlowLayout());
        colorInput = new JTextField(15);
        changeColorButton = new JButton("Đổi Màu");
        inputPanel.add(new JLabel("Nhập màu:"));
        inputPanel.add(colorInput);
        inputPanel.add(changeColorButton);
        add(inputPanel, BorderLayout.NORTH);

        // Panel để hiển thị màu
        colorPanel = new JPanel();
        colorPanel.setBackground(Color.WHITE); // Màu nền mặc định
        add(colorPanel, BorderLayout.CENTER);

        // Xử lý sự kiện khi nhấn nút đổi màu
        changeColorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeColor();
            }
        });

        setVisible(true);
    }

    private void changeColor() {
        String colorName = colorInput.getText().trim().toLowerCase();

        // Chuyển đổi chuỗi thành màu
        Color newColor = getColorByName(colorName);

        if (newColor != null) {
            colorPanel.setBackground(newColor);
        } else {
            JOptionPane.showMessageDialog(this, "Màu không hợp lệ! Vui lòng nhập lại.", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Color getColorByName(String colorName) {
        switch (colorName) {
            case "red":
                return Color.RED;
            case "blue":
                return Color.BLUE;
            case "green":
                return Color.GREEN;
            case "yellow":
                return Color.YELLOW;
            case "pink":
                return Color.PINK;
            case "black":
                return Color.BLACK;
            case "white":
                return Color.WHITE;
            case "gray":
                return Color.GRAY;
            case "orange":
                return Color.ORANGE;
            case "cyan":
                return Color.CYAN;
            case "magenta":
                return Color.MAGENTA;
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        runApp();
    }

    // Phương thức để khởi chạy ứng dụng
    private static void runApp() {
        new Choice_color();
    }
}

