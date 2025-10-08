package subMenu;


	import javax.swing.*;
	import java.awt.*;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;

	public class Cake_store extends JFrame  {

	   private  JCheckBox burgerCheck, pizzaCheck, hotdogCheck, sandwichCheck, friesCheck;
	    private JTextField burgerQty, pizzaQty, hotdogQty, sandwichQty, friesQty;
	    private JButton placeOrderButton;
	    private JLabel totalLabel;

	  public Cake_store() {
		  
	  }
    public void Display14() {
	        setTitle("Food Ordering System");
	        setSize(400, 300);
	        setLayout(new GridLayout(6, 3));
	        setLocationRelativeTo(null);// chính giữa màn hình 

	        // Tạo các JCheckBox và JTextField cho từng món ăn
	        burgerCheck = new JCheckBox("Burger");
	        pizzaCheck = new JCheckBox("Pizza");
	        hotdogCheck = new JCheckBox("Hotdog");
	        sandwichCheck = new JCheckBox("Sandwich");
	        friesCheck = new JCheckBox("Fries");

	        burgerQty = new JTextField("0");
	        pizzaQty = new JTextField("0");
	        hotdogQty = new JTextField("0");
	        sandwichQty = new JTextField("0");
	        friesQty = new JTextField("0");

	        placeOrderButton = new JButton("Place Order");
	        totalLabel = new JLabel("Total: $0");

	        // Thêm các thành phần vào JFrame
	        add(burgerCheck);
	        add(new JLabel("$5"));
	        add(burgerQty);

	        add(pizzaCheck);
	        add(new JLabel("$8"));
	        add(pizzaQty);

	        add(hotdogCheck);
	        add(new JLabel("$4"));
	        add(hotdogQty);

	        add(sandwichCheck);
	        add(new JLabel("$6"));
	        add(sandwichQty);

	        add(friesCheck);
	        add(new JLabel("$3"));
	        add(friesQty);

	        add(placeOrderButton);
	        add(totalLabel);

	        // Thêm sự kiện cho nút Place Order
	        placeOrderButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                calculateTotal();
	            }
	        });

	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setVisible(true);
	    }

	    private void calculateTotal() {
	        int total = 0;

	        if (burgerCheck.isSelected()) {
	            total += Integer.parseInt(burgerQty.getText()) * 5;
	        }
	        if (pizzaCheck.isSelected()) {
	            total += Integer.parseInt(pizzaQty.getText()) * 8;
	        }
	        if (hotdogCheck.isSelected()) {
	            total += Integer.parseInt(hotdogQty.getText()) * 4;
	        }
	        if (sandwichCheck.isSelected()) {
	            total += Integer.parseInt(sandwichQty.getText()) * 6;
	        }
	        if (friesCheck.isSelected()) {
	            total += Integer.parseInt(friesQty.getText()) * 3;
	        }

	        totalLabel.setText("Total: $" + total);
	    }

	    public static void main(String[] args) {
	    	Cake_store store = new Cake_store();
	        store.Display14(); // Gọi phương thức để hiển thị giao diện
	       
	    }

	}
