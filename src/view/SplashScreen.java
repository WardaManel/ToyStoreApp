package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SplashScreen extends JFrame {

    public SplashScreen() {
        setTitle("FUN LAND - Welcome");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null); 

        
        ImageIcon bgImage = new ImageIcon("src/pictures/logo.png");
        JLabel background = new JLabel(bgImage);
        background.setBounds(0, 0, 900, 600);
        add(background);

        
        JButton nextButton = new JButton("NEXT");
        nextButton.setBounds(400, 480, 100, 40);
        nextButton.setFocusPainted(false);
        nextButton.setBackground(new Color(255, 105, 180));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFont(new Font("SansSerif", Font.BOLD, 16));

        
        background.add(nextButton);

       
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new HomePage();  
                dispose();       
            }
        });

        setVisible(true);
    }
}