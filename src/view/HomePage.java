package view;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JFrame {

    private JButton createBackButton(JFrame currentFrame, JFrame previousPage) {
        JButton backBtn = new JButton("←");
        backBtn.setBounds(10, 10, 50, 30);
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        backBtn.setFocusPainted(false);

        backBtn.addActionListener(e -> {
            previousPage.setVisible(true);
            currentFrame.dispose();
        });

        return backBtn;
    }

    public HomePage() {
        setTitle("FUN LAND - Home");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon bgImage = new ImageIcon("src/pictures/background.png");
        JLabel background = new JLabel(bgImage);
        background.setBounds(0, 0, 900, 600);
        add(background);

        JButton backBtn = createBackButton(this, new SplashScreen());
        background.add(backBtn);

        NavBar navBar = new NavBar(this);
        background.add(navBar);

        JTextField searchField = new JTextField("Search...");
        searchField.setBounds(300, 80, 300, 30);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        background.add(searchField);

        JButton searchBtn = new JButton("🔍");
        searchBtn.setBounds(610, 80, 50, 30);
        background.add(searchBtn);

        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            new SearchResultPage(keyword);
            dispose();
        });

        searchField.addActionListener(e -> {
        String keyword = searchField.getText().trim();
        new SearchResultPage(keyword);
        dispose();
        });

        JButton babiesBtn = new JButton("BABIES");
        babiesBtn.setBounds(300, 150, 120, 50);
        babiesBtn.setBackground(new Color(135, 206, 250));
        babiesBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        background.add(babiesBtn);

        JButton kidsBtn = new JButton("KIDS");
        kidsBtn.setBounds(480, 150, 120, 50);
        kidsBtn.setBackground(new Color(255, 182, 193));
        kidsBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        background.add(kidsBtn);

        babiesBtn.addActionListener(e -> {
            new BabiesPage();
            dispose();
        });

        kidsBtn.addActionListener(e -> {
            new KidsCategoryPage();
            dispose();
        });

        setVisible(true);
    }
}