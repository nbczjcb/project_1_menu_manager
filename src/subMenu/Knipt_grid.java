package subMenu;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Knipt_grid extends JFrame {
    
    private static final long serialVersionUID = 1L;
    private JTextField player1Input;
    private JTextField player2Input;
    private JButton resultButton;
    private JLabel resultLabel;

    public Knipt_grid() {
        initUI();
    }

    public void initUI() {
        setTitle("Kéo Búa Bao");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 2));

        player1Input = new JTextField();
        player2Input = new JTextField();
        resultButton = new JButton("Kiểm tra kết quả");
        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(new JLabel("Người chơi 1 (Kéo, Búa, Bao):", SwingConstants.CENTER));
        add(player1Input);
        add(new JLabel("Người chơi 2 (Kéo, Búa, Bao):", SwingConstants.CENTER));
        add(player2Input);
        add(resultButton);
        add(resultLabel);

        resultButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String player1Choice = player1Input.getText().trim().toLowerCase();
                String player2Choice = player2Input.getText().trim().toLowerCase();
                resultLabel.setText(getResult(player1Choice, player2Choice));
            }
        });
    }

    private String getResult(String player1, String player2) {
        if (!isValidChoice(player1) || !isValidChoice(player2)) {
            return "Lựa chọn không hợp lệ!";
        }

        if (player1.equals(player2)) {
            return "Hòa!";
        }

        switch (player1) {
            case "kéo":
                return (player2.equals("búa")) ? "Người chơi 2 thắng!" : "Người chơi 1 thắng!";
            case "búa":
                return (player2.equals("bao")) ? "Người chơi 2 thắng!" : "Người chơi 1 thắng!";
            case "bao":
                return (player2.equals("kéo")) ? "Người chơi 2 thắng!" : "Người chơi 1 thắng!";
            default:
                return "Lựa chọn không hợp lệ!";
        }
    }

    private boolean isValidChoice(String choice) {
        return choice.equals("kéo") || choice.equals("búa") || choice.equals("bao");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Knipt_grid().setVisible(true);
        });
    }
}
