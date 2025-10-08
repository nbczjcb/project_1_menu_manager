package subMenu;


	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;
	import java.util.Arrays;
	import java.util.Collections;

	public class NumberDescreas extends JFrame {
	    private JTextField inputField;
	    private JButton sortButton;
	    private JTextArea resultArea;

	    public NumberDescreas() {
	        setupUI(); // Gọi phương thức để thiết lập giao diện
	    }

	    // Phương thức để thiết lập giao diện
	    private void setupUI() {
	        setTitle("Sắp xếp số giảm dần");
	        setSize(400, 250);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLayout(new BorderLayout());

	        // Panel nhập dữ liệu
	        JPanel inputPanel = new JPanel();
	        inputPanel.setLayout(new FlowLayout());

	        inputField = new JTextField(20);
	        sortButton = new JButton("Sắp xếp");
	        
	        inputPanel.add(new JLabel("Nhập dãy số (cách nhau bằng dấu phẩy):"));
	        inputPanel.add(inputField);
	        inputPanel.add(sortButton);

	        add(inputPanel, BorderLayout.NORTH);

	        // Khu vực hiển thị kết quả
	        resultArea = new JTextArea();
	        resultArea.setEditable(false);
	        add(new JScrollPane(resultArea), BorderLayout.CENTER);

	        // Xử lý sự kiện khi nhấn nút sắp xếp
	        sortButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	            	NumberDescreas();
	            }
	        });
	    }

	    private void NumberDescreas() {
	        String inputText = inputField.getText().trim();
	        
	        if (inputText.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập ít nhất một số.", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        try {
	            // Chuyển đổi chuỗi đầu vào thành mảng số nguyên
	            String[] numberStrings = inputText.split(",");
	            Integer[] numbers = new Integer[numberStrings.length];
	            
	            for (int i = 0; i < numberStrings.length; i++) {
	                numbers[i] = Integer.parseInt(numberStrings[i].trim());
	            }

	            // Sắp xếp mảng theo thứ tự giảm dần
	            Arrays.sort(numbers, Collections.reverseOrder());

	            // Hiển thị kết quả
	            resultArea.setText("Dãy số sau khi sắp xếp giảm dần:\n" + Arrays.toString(numbers));
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số, cách nhau bằng dấu phẩy.", "Lỗi", JOptionPane.ERROR_MESSAGE);
	        }
	    }

	    // Phương thức khởi chạy chương trình
	    public static void launchApp() {
	        SwingUtilities.invokeLater(() -> {
	        	NumberDescreas app = new NumberDescreas();
	            app.setVisible(true);
	        });
	    }
	
	    public static void main(String[] args) {
	        launchApp(); // Chỉ gọi một phương thức từ hàm main
	    }
	}

	