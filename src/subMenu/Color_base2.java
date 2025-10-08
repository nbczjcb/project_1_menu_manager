package subMenu;


	import java.awt.BorderLayout;
	import java.awt.Color;
	import java.awt.FlowLayout;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	import javax.swing.JButton;
	import javax.swing.JFrame;
	import javax.swing.JPanel;
	import javax.swing.SwingUtilities;

	public class Color_base2 extends JFrame {

	    // Constructor để khởi tạo giao diện
	    public Color_base2() {
	    }
	    public void Display12() {
	        // Tạo JFrame
	        setTitle("Change JFrame Background");
	        setSize(300, 200);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLayout(new FlowLayout());

	        // Tạo một JPanel để chứa các nút
	        JPanel jpanel = new JPanel();

	        // Tạo 3 JButton để thay đổi màu nền của JFrame
	        JButton jbutton1 = new JButton(" GREEN");
	        JButton jbutton2 = new JButton(" BLUE");
	        JButton jbutton3 = new JButton(" YELLOW");
	        JButton jbutton4 = new JButton(" PINK");
	        JButton jbutton5= new  JButton("RED");

	        // Thêm các JButton vào JPanel
	        jpanel.add(jbutton1);
	        jpanel.add(jbutton2);
	        jpanel.add(jbutton3);
	        jpanel.add(jbutton4);
	        jpanel.add(jbutton5);

	        // Thêm JPanel vào JFrame
	        this.add(jpanel);

	        // Gán ActionListener cho từng JButton để thay đổi màu nền JFrame
	        jbutton1.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                getContentPane().setBackground(Color.GREEN);  // Thay đổi màu nền JFrame
	            }
	        });

	        jbutton2.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                getContentPane().setBackground(Color.BLUE);  // Thay đổi màu nền JFrame
	            }
	        });

	        jbutton3.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                getContentPane().setBackground(Color.YELLOW);  // Thay đổi màu nền JFrame
	            }
	        });
	        jbutton4.addActionListener(new ActionListener() {			
				@Override
				public void actionPerformed(ActionEvent e) {
					getContentPane().setBackground(Color.pink);
				}
			});
	        jbutton5.addActionListener(new ActionListener() {			
				@Override
				public void actionPerformed(ActionEvent e) {
					getContentPane().setBackground(Color.red);
				}
			});
	    }

	    	public   void opporate() {
	    		SwingUtilities.invokeLater(() -> {
		        	Color_base2 frame = new Color_base2();
		            frame.setVisible(true);  // Hiển thị cửa sổ
		        });
	    	}
	    // Phương thức main chỉ gọi hàm khởi tạo giao diện
	    public static void main(String[] args) {
	      Color_base2 frame = new Color_base2();
	      frame.Display12();
	    }
	}


