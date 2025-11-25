package view;

import javax.swing.*;
import java.awt.*;

public class NavBar extends JPanel {

    public NavBar(JFrame parentFrame) {
        setLayout(new FlowLayout(FlowLayout.CENTER, 40, 10));
        setBackground(new Color(255, 192, 203)); // light pink
        setBounds(0, 520, 900, 50); // ✅ Bottom of the 600px window (600 - 80 for padding)

        // Create buttons
        JButton homeBtn = new JButton("🏠 Home");
        JButton cartBtn = new JButton("🧸 Cart");
        JButton profileBtn = new JButton("👤 Profile");
        JButton reviewBtn = new JButton("⭐ Review");

        JButton[] buttons = {homeBtn, cartBtn, profileBtn, reviewBtn};
        for (JButton b : buttons) {
            b.setFocusPainted(false);
            b.setBackground(new Color(255, 182, 193));
            b.setFont(new Font("SansSerif", Font.BOLD, 14));
            add(b);
        }

        // Navigation actions
        homeBtn.addActionListener(e -> {
            new HomePage();
            parentFrame.dispose();
        });

        cartBtn.addActionListener(e -> {
            new CartPage();
            parentFrame.dispose();
        });

        profileBtn.addActionListener(e -> {
            new ProfilePage();
            parentFrame.dispose();
        });

        reviewBtn.addActionListener(e -> {
            new ReviewPage();
            parentFrame.dispose();
        });
    }
}