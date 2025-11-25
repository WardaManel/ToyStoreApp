package view;

import javax.swing.*;
import java.awt.*;

public class KidsCategoryPage extends JFrame {

    private JButton createBackButton(JFrame currentFrame, JFrame previousPage) {
        JButton backBtn = new JButton("<-");
        backBtn.setBounds(10, 10, 50, 30);  
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        backBtn.setFocusPainted(false);

        backBtn.addActionListener(e -> {
            previousPage.setVisible(true);
            currentFrame.dispose();
        });

        return backBtn;
    }

    public KidsCategoryPage() {
        setTitle("FUN LAND - Kids Category");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon bgImage = new ImageIcon("src/pictures/background.png");
        JLabel background = new JLabel(bgImage);
        background.setBounds(0, 0, 900, 600);
        add(background);

        JButton backBtn = createBackButton(this, new HomePage());
        background.add(backBtn);

        NavBar navBar = new NavBar(this);
        background.add(navBar);

        JLabel title = new JLabel("Choose a Category 👧👦", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setBounds(0, 100, 900, 40);
        background.add(title);

        JButton girlsBtn = new JButton("GIRLS");
        girlsBtn.setBounds(300, 200, 120, 50);
        girlsBtn.setBackground(new Color(255, 182, 193));
        girlsBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        background.add(girlsBtn);

        JButton boysBtn = new JButton("BOYS");
        boysBtn.setBounds(480, 200, 120, 50);
        boysBtn.setBackground(new Color(135, 206, 250));
        boysBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        background.add(boysBtn);

        girlsBtn.addActionListener(e -> {
            new GirlsPage();
            dispose();
        });

        boysBtn.addActionListener(e -> {
            new BoysPage();
            dispose();
        });

        setVisible(true);
    }
}