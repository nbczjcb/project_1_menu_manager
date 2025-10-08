package menu;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

import login_Menu.Login_Menu_father;
import subMenu.Area;// tạo gói subMenu+tên lớp .
import subMenu.Cafee;
import subMenu.Calculator;
import subMenu.Calender;
import subMenu.Knipt_grid;
import subMenu.NumberBig;
import subMenu.PhuotrinhB2;
import subMenu.SapXepSo;
import subMenu.Color_base2;
import subMenu.Tonghaiso;

public class Menu_Father {
	
	public Menu_Father() {
	
	JFrame jfFrame = new JFrame();
        // Cấu hình JFrame
	jfFrame.setTitle("Menu ");
	jfFrame.setSize(500, 300);
	jfFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    jfFrame.setLocationRelativeTo(null);// cửa sổ chính giữa màn hình.
    
//    URL urlIconFace =Menu_Father.class.getResource("icon_cinema.jpg");
//    Image img= Toolkit.getDefaultToolkit().createImage(urlIconFace);
//    jfFrame.setIconImage(img);
// => tại vì nguồn ảnh đã bị xóa trong file lưu trữ thư mục .
 
	// trang trí cho menu màu nền 
	jfFrame.getContentPane().setBackground(Color.pink);

	JPanel titalepanel= new JPanel();
	titalepanel.setBackground(Color.pink);
	titalepanel.setLayout(new FlowLayout(FlowLayout.CENTER));
	
	  // Tạo JLabel cho tiêu đề và đặt nó vào panel
    JLabel titleLabel = new JLabel("WELLCOM");
    titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    titleLabel.setForeground(Color.BLACK);
    titalepanel.add(titleLabel,BorderLayout.CENTER);
    jfFrame.add(titalepanel);
	
        // Tạo JMenuBar (Thanh menu chính)
        JMenuBar menuBar = new JMenuBar();
        jfFrame.setJMenuBar(menuBar);// thêm  menu vào chương trình .
        
        JMenu Menu =new JMenu("file"); // tạo thanh menu.
        menuBar.add(Menu);// thêm thanh menu vào menu  . 
        
        JMenu Menu2= new JMenu("... ");// tạo thanh home 
           
            JMenuItem jMenuItem_a= new JMenuItem("the moi ");
            JMenuItem jMenuItem_b= new JMenuItem("cua so moi  ");
            JMenuItem jMenuItem_c= new JMenuItem("tcong cụ mới  ");
            
            Menu2.add(jMenuItem_a);// thêm mục menu vào thanh menu .
            Menu2.add(jMenuItem_b);
            Menu2.add(jMenuItem_c);
            
       menuBar.add(Menu2);// thêm thanh menu vào menu.
       
        // tao thanh menu tinh dien tich
         JMenuItem jMenuItem_area= new JMenuItem("area caculator");// tạo mục menu .
        Menu.add(jMenuItem_area);// thêm Mục vào thanh menu.
        // tạo hành đông với lớp .
        jMenuItem_area.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Area area= new Area();
				area.Display();
			}
		});
        
        // tao thanh menu quan ly caffe
        JMenuItem jMenuItem_Caffe= new JMenuItem("Caffe Caculator ");
        Menu.add(jMenuItem_Caffe);
        jMenuItem_Caffe.addActionListener( new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Cafee caffe= new Cafee();
				caffe.Display_caffe();
			}
		});
        // tao thanh calcullator
        JMenuItem jMenuItem_caculator = new JMenuItem("caculator program ");
        Menu.add(jMenuItem_caculator);
        jMenuItem_caculator.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Calculator caculator= new Calculator();
				caculator.Display03();
			}
		});
        
        // tao thanh menu calender 
        JMenuItem jMenuItem_calender = new JMenuItem(" calender");
        Menu.add(jMenuItem_calender);
        jMenuItem_calender.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Calender calender = new Calender();
				calender.Display04();
			}
		});
        
        // tao thanh menu tinh phueong trinh bac hai 
        JMenuItem jMenuItem_phtrinhB2= new JMenuItem(" phuon trinh b2");
        Menu.add(jMenuItem_phtrinhB2);
        jMenuItem_phtrinhB2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				PhuotrinhB2 phtrinhB2= new PhuotrinhB2();
				phtrinhB2.Display05();
			}
		});
        
        // tạo thanh menu trò chơi kéo búa bao .
        JMenuItem jMenuItem_Knipt_grid= new JMenuItem("keo bua bao");
        Menu.add(jMenuItem_Knipt_grid);
        jMenuItem_Knipt_grid.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Knipt_grid knipt_grid= new Knipt_grid();
				knipt_grid.initUI();
				
			}
		});
        
        //tao thanh menu so sanh so lon nhat 
        JMenuItem jMenuItem_NumberBig=new JMenuItem("comparesion number greater");
        Menu.add(jMenuItem_NumberBig);
        jMenuItem_NumberBig.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				NumberBig numberbig= new NumberBig();
				numberbig.Display11();
			}
		});
        // tạo thanh menu đổi màu 
        JMenuItem jMenuItem_color=new JMenuItem("alternative color");
        Menu.add(jMenuItem_color);
        jMenuItem_color.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				Color_base2 color_base2= new Color_base2();
				color_base2.Display12();
			}
		});
        
        // tạo thanh menu sapxepso tang dan .
        JMenuItem jMenuItem_sapxepso=new JMenuItem("sắp xếp số tăng dần ");
        Menu.add(jMenuItem_sapxepso);
        jMenuItem_sapxepso.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				SapXepSo sapxepso= new SapXepSo();
				sapxepso.Display13();
			}
		});
        // tong hai so 
        JMenuItem jMenuItem_tonghaiso= new JMenuItem(" tong hai so  ");
        Menu.add(jMenuItem_tonghaiso);
        jMenuItem_tonghaiso.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				Tonghaiso tonghaiso= new Tonghaiso();
				tonghaiso.display17();
			}
		});
       
        JFrame jFrame= new JFrame();
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(150, 100, 100, 25);
        jFrame.add(logoutButton);

        // Sự kiện khi nhấn nút "Logout"
        logoutButton.addActionListener(e -> {
            new Login_Menu_father(); // Quay lại màn hình đăng nhập từ gói "login"
            jFrame.dispose();              // Đóng cửa sổ menu
        });
       jfFrame.setVisible(true);
		}

	public static void main(String[] args) {
		new Menu_Father();
		}
	}
