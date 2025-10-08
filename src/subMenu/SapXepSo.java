package subMenu;


import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

	public class SapXepSo extends JFrame {
	    private JTextField inputField;
	    private JButton sortButton;
	    private JLabel resultLabel;

	    public SapXepSo() {
	    	//Display13();
	    }
	    public void Display13() {
	    	JFrame jframe= new JFrame();
	        setTitle("Sort Digits Application");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(300, 150);
	        setLocation(60, 60);
	        setLayout(null);
	
	        // Input field
	        JLabel inputLabel = new JLabel("Nhập số (tối đa 6 chữ số):");
	        inputLabel.setBounds(20, 10, 200, 25);
	        add(inputLabel);

	        inputField = new JTextField();
	        inputField.setBounds(20, 40, 200, 25);
	        add(inputField);

	        // Sort button
	        sortButton = new JButton("Sắp xếp");
	        sortButton.setBounds(20, 70, 100, 25);
	        add(sortButton);

	        // Result label
	        resultLabel = new JLabel("Kết quả: ");
	        resultLabel.setBounds(20, 100, 250, 25);
	        add(resultLabel);

	        // Add action listener
	        sortButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                sortDigits();
	            }
	        });

	        setVisible(true);
	    }

	    private void sortDigits() {
	        String input = inputField.getText().trim();
	        
	        if (!input.matches("\\d{0,20}")) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập số tự nhiên từ 0 đến 9 chữ số!",
	            		"Lỗi nhập liệu", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        // Convert the input to an array of characters and sort it
	        char[] digits = input.toCharArray();
	        Arrays.sort(digits);

	        // Convert back to a string and display the result
	        resultLabel.setText("Kết quả: " + new String(digits));
	    }

	    public static void main(String[] args) {
	    	SapXepSo increate = new SapXepSo();
	    	increate.Display13();
	    }
	}


