package menu;

import javax.swing.JFrame;
	import javax.swing.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Menu01 extends JFrame {
	   
		private static final long serialVersionUID = 1L;

		public Menu01() {
	        // Cấu hình JFrame
	        setTitle("Menu Example");
	        setSize(500, 300);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	        // Tạo JMenuBar (Thanh menu chính)
	        JMenuBar menuBar = new JMenuBar();

	        // Tạo JMenu (Các mục menu chính)
	        JMenu fileMenu = new JMenu("File");
	        JMenu editMenu = new JMenu("Edit");
	        JMenu helpMenu = new JMenu("Help");

	        // Thêm JMenu vào JMenuBar
	        menuBar.add(fileMenu);
	        menuBar.add(editMenu);
	        menuBar.add(helpMenu);

	        // Tạo JMenuItem (Các mục con trong menu)
	        JMenuItem newItem = new JMenuItem("New");
	        JMenuItem openItem = new JMenuItem("Open");
	        JMenuItem exitItem = new JMenuItem("Exit");

	        // Thêm JMenuItem vào File Menu
	        fileMenu.add(newItem);
	        fileMenu.addSeparator(); // Thêm dòng phân cách
	        fileMenu.add(openItem);
	        fileMenu.addSeparator(); // Thêm dòng phân cách
	        fileMenu.add(exitItem);

	        // Tạo các mục con cho Edit Menu
	        JMenuItem cutItem = new JMenuItem("Cut");
	        JMenuItem copyItem = new JMenuItem("Copy");
	        JMenuItem pasteItem = new JMenuItem("Paste");
	        editMenu.add(cutItem);
	        editMenu.add(copyItem);
	        editMenu.add(pasteItem);

	        // Tạo mục con cho Help Menu
	        JMenuItem aboutItem = new JMenuItem("About");
	        helpMenu.add(aboutItem);

	        // Thêm ActionListener cho các mục menu
	        exitItem.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					System.exit(0);
					
				}
			});

	        	aboutItem.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						JOptionPane.showMessageDialog(null, "Menu Example v1.0");
						
					}
				});
	        	
	        // Đặt JMenuBar vào JFrame
	        this.setJMenuBar(menuBar);

	        // Hiển thị JFrame
	        setVisible(true);
	    }

	    public static void main(String[] args) {
	        new Menu01();
	    }
	}

