package menu;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.net.URL;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class TestMenu extends JFrame{
	private JLabel jLabel;
	
	public TestMenu() {
		this.setSize(300, 400);
		this.setTitle("test menu");
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setLocationRelativeTo(null);// can giua man hinh
		this.setLayout(new BorderLayout());
		
		 
		URL urlIconFace = TestMenu.class.getResource("icon_face.jpg");
		Image img= Toolkit.getDefaultToolkit().createImage(urlIconFace);
		this.setIconImage(img);
		
		// tạo controlle 
		TestMenu menutestmenu= new TestMenu();
		
		
		JMenuBar jMenuBar= new JMenuBar();// tạo chương trình menu .
		
		// tạo một thanh chứa menu 
		JMenu jmenu= new JMenu("file");
		JMenuItem jMenuItem1= new JMenuItem("choice 1 ");// tạo mục menu
		jMenuItem1.addActionListener((ActionListener) this);
		JMenuItem jMenuItem2= new JMenuItem("choice 2 ");
		jMenuItem2.addActionListener((ActionListener) this);
		JMenuItem jMenuItem3= new JMenuItem("choice 3 ");
		jMenuItem3.addActionListener((ActionListener) this);
		jmenu.add(jMenuItem1);// thêm các thanh menu vaò menu .
		jmenu.addSeparator();
		jmenu.add(jMenuItem2);
		jmenu.addSeparator();// dùng để chia mục menu bằng dòng kẻ .
		jmenu.add(jMenuItem3);
		
		
		// tạo thanh chứa menu thứ 2 
		JMenu jmenu2= new JMenu("home");
        JMenuItem jmenuItem = new JMenuItem("ăn");
        jmenuItem.addActionListener((ActionListener) this);
        JMenuItem jmenuItem2 = new JMenuItem("uống");
        jmenuItem2.addActionListener((ActionListener) this);
        JMenuItem jmenuItem3= new JMenuItem("ngủ");
        jmenuItem3.addActionListener((ActionListener) this);
        JMenuItem jmenuItem4= new JMenuItem("nghỉ");
        jmenuItem4.addActionListener((ActionListener) this);
        jmenu2.add(jmenuItem);
        jmenu2.addSeparator();
        jmenu2.add(jmenuItem2);
        jmenu2.addSeparator();
        jmenu2.add(jmenuItem3);
        jmenu2.addSeparator();
        jmenu2.add(jmenuItem4);
        
        // thêm menu vào menu cha.
      jMenuBar.add(jmenu);
      jMenuBar.add(jmenu2);
		
      // thêm thanh menu vào chương trình 
      this.setJMenuBar(jMenuBar);
	
	// tạo label hiển thị
	Font font= new Font("arial",Font.BOLD,50);
	
	  jLabel = new JLabel();// cần tạo biến toàn cục 
	 this.add(jLabel,BorderLayout.CENTER);
	
	}
	public void setTextJLabel(String s) {
		this.jLabel.setText(s);
	}
	public static void main(String[] args) {
		new TestMenu();
	}
}
