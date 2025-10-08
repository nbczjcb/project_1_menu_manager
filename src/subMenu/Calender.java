package subMenu;
	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;
	import java.util.Calendar;

		public class Calender {
		    
			public Calender() {
				Display04();// thêm Display04 vào PHƯƠNG thức chính để khi chạy hàm main thì nó gói luoon cả phương thức Display04
			}
			public void Display04() {
		        // Tạo cửa sổ ứng dụng
		        JFrame frame = new JFrame("Lịch Tháng");
		        frame.setSize(450, 350);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        frame.setLayout(new BorderLayout());
		        frame.setLocationRelativeTo(null);// chính giữa màn hình .

		        // Panel cho các lựa chọn tháng và năm
		        JPanel panelInput = new JPanel();
		        panelInput.setLayout(new FlowLayout());

		        // Label và combobox chọn tháng
		        JLabel labelMonth = new JLabel("Chọn tháng:");
		        panelInput.add(labelMonth);

		        String[] months = {
		            "Tháng 1", "Tháng 2", "Tháng 3", "Tháng 4", "Tháng 5", "Tháng 6", 
		            "Tháng 7", "Tháng 8", "Tháng 9", "Tháng 10", "Tháng 11", "Tháng 12"
		        };
		        JComboBox<String> comboMonth = new JComboBox<>(months);
		        panelInput.add(comboMonth);

		        // Label và combobox chọn năm
		        JLabel labelYear = new JLabel("Chọn năm:");
		        panelInput.add(labelYear);

		        JComboBox<Integer> comboYear = new JComboBox<>();
		        for (int i = 2020; i <= 2030; i++) {
		            comboYear.addItem(i);
		        }
		        panelInput.add(comboYear);

		        // Nút để hiển thị lịch
		        JButton buttonShow = new JButton("Hiển Thị Lịch");
		        panelInput.add(buttonShow);

		        // Thêm panelInput vào cửa sổ
		        frame.add(panelInput, BorderLayout.NORTH);

		        // Panel để hiển thị lịch
		        JTextArea textAreaCalendar = new JTextArea(10, 30);
		        textAreaCalendar.setEditable(false);
		        frame.add(new JScrollPane(textAreaCalendar), BorderLayout.CENTER);

		        // Xử lý sự kiện khi nhấn nút "Hiển Thị Lịch"
		        buttonShow.addActionListener(new ActionListener() {
		            @Override
		            public void actionPerformed(ActionEvent e) {
		                int month = comboMonth.getSelectedIndex(); // Lấy tháng đã chọn
		                int year = (int) comboYear.getSelectedItem(); // Lấy năm đã chọn

		                // Tạo lịch
		                String calendar = getCalendar(month, year);
		                textAreaCalendar.setText(calendar);
		            }
		        });

		        // Hiển thị cửa sổ
		        frame.setVisible(true);
		    }

		    // Phương thức tạo lịch cho một tháng và năm
		    public static String getCalendar(int month, int year) {
		        StringBuilder calendar = new StringBuilder();
		        
		        // Thiết lập ngày đầu tháng
		        Calendar cal = Calendar.getInstance();
		        cal.set(year, month, 1);

		        // Lấy tên tháng
		        String[] monthNames = {
		            "Tháng 1", "Tháng 2", "Tháng 3", "Tháng 4", "Tháng 5", "Tháng 6", 
		            "Tháng 7", "Tháng 8", "Tháng 9", "Tháng 10", "Tháng 11", "Tháng 12"
		        };
		        calendar.append(monthNames[month]).append(" ").append(year).append("\n");

		        // In ra các ngày trong tuần
		        calendar.append("Chủ Nhật\tThứ Hai\tThứ Ba\tThứ Tư\tThứ Năm\tThứ Sáu\tThứ Bảy\n");

		        // Xác định ngày trong tuần đầu tháng
		        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
		        int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);

		        // In ra các ô trống trước ngày đầu tháng
		        for (int i = 1; i < firstDayOfWeek; i++) {
		            calendar.append("\t");
		        }

		        // In ra các ngày trong tháng
		        for (int day = 1; day <= daysInMonth; day++) {
		            calendar.append(day);
		            if ((firstDayOfWeek - 1 + day) % 7 == 0) {
		                calendar.append("\n");
		            } else {
		                calendar.append("\t");
		            }
		        }

		        return calendar.toString();
		    }
		   /* bỏ tính kiêu ngại tự cho  mình là giỏi đi| hãy nhớ bản 
				thân đang sống vì điều gì và muốn trở thành một người như thế nào - Nguyễn xuân Lâm 
				hãy sống là chính mình đi - cuộc đời này ngắn lắm , đau sống đẻe hơn thua .*/
			
		}
		