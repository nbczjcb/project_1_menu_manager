package subMenu;
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;


		public class Cafee extends JFrame {
		   
			private static final long serialVersionUID = 1L;
			private JComboBox<String> coffeeTypeDropdown; // Menu xổ xuống để chọn loại cà phê
		    private JTextField quantityField; // Ô nhập số lượng
		    private JLabel totalLabel; // Hiển thị tổng tiền

		    public Cafee() {
		    }
		    public void Display_caffe() {
		        // Cài đặt JFrame
		        setTitle("Coffee Shop");
		        setSize(400, 200);
		        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        setLayout(new GridLayout(4, 2, 10, 10)); // Lưới 4 hàng, 2 cột
		        setLocationRelativeTo(null);// chính giữa màn hình .

		        // Danh sách loại cà phê và giá tiền tương ứng
		        String[] coffeeTypes = {"Espresso (40k)", "Cappuccino (50k)", "Latte (45k)"};
		        double[] coffeePrices = {40.0, 50.0, 45.0};

		        // Tạo các thành phần giao diện
		        JLabel coffeeTypeLabel = new JLabel("Choose Coffee:");
		        coffeeTypeDropdown = new JComboBox<>(coffeeTypes);
		        JLabel quantityLabel = new JLabel("Enter Quantity:");
		        quantityField = new JTextField();
		        JButton calculateButton = new JButton("Calculate Total");
		        totalLabel = new JLabel("Total: 0 VND", SwingConstants.CENTER);

		        // Thêm thành phần vào JFrame
		        add(coffeeTypeLabel);
		        add(coffeeTypeDropdown);
		        add(quantityLabel);
		        add(quantityField);
		        add(new JLabel()); // Dòng trống
		        add(calculateButton);
		        add(new JLabel()); // Dòng trống
		        add(totalLabel);

		        // Gắn sự kiện cho nút "Calculate Total"
		        calculateButton.addActionListener(new ActionListener() {
		            @Override
		            public void actionPerformed(ActionEvent e) {
		                try {
		                    // Lấy chỉ số loại cà phê được chọn
		                    int selectedIndex = coffeeTypeDropdown.getSelectedIndex();
		                    double selectedPrice = coffeePrices[selectedIndex];

		                    // Lấy số lượng từ ô nhập
		                    int quantity = Integer.parseInt(quantityField.getText());

		                    // Tính tổng tiền
		                    double total = selectedPrice * quantity;

		                    // Hiển thị tổng tiền
		                    totalLabel.setText(String.format("Total: %.0f VND", total));
		                } catch (NumberFormatException ex) {
		                    totalLabel.setText("Please enter a valid quantity!");
		                }
		            }
		        });
		        // Hiển thị cửa sổ
		        setVisible(true);
		    }
		}