package view;

import javax.swing.*;
import java.awt.*;

public class ProfilePage extends JFrame {
    public ProfilePage() {
        setTitle("FUN LAND - Profile");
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
       

        JLabel label = new JLabel("User Profile 👤", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setBounds(0, 100, 900, 40);
        background.add(label);

        setVisible(true);
    }
}