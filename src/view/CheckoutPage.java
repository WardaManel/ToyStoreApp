package view;

import javax.swing.*;
import java.awt.*;

public class CheckoutPage extends JFrame {
    public CheckoutPage() {
        setTitle("FUN LAND - Checkout");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon bgImage = new ImageIcon("src/pictures/background.png");
        JLabel background = new JLabel(bgImage);
        background.setBounds(0, 0, 900, 600);
        add(background);

        NavBar navBar = new NavBar(this);
        background.add(navBar);
        navBar.setOpaque(true);
        navBar.setVisible(true);
        navBar.setLocation(0, 0);

        JLabel label = new JLabel("Checkout Form 🧾", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setBounds(0, 100, 900, 40);
        background.add(label);

        setVisible(true);
    }
}