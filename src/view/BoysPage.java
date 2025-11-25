package view;

import javax.swing.*;

import controller.AppController;
import model.Product;

import java.awt.*;
import java.util.ArrayList;

public class BoysPage extends JFrame {
    private JButton createBackButton(JFrame currentFrame, JFrame previousPage) {
        JButton backBtn = new JButton("←");
        backBtn.setBounds(10, 10, 50, 30);  // position at the top-left
        backBtn.setFont(new Font("SansSerif", Font.BOLD, 20));
        backBtn.setFocusPainted(false);

        backBtn.addActionListener(e -> {
            previousPage.setVisible(true);
            currentFrame.dispose();
        });

        return backBtn;
    }

    public BoysPage() {
        setTitle("FUN LAND - Boys Toys");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        ImageIcon bgImage = new ImageIcon("src/pictures/background.png");
        JLabel background = new JLabel(bgImage);
        background.setBounds(0, 0, 900, 600);
        add(background);

        JButton backBtn = createBackButton(this, new KidsCategoryPage());
        background.add(backBtn);

        NavBar navBar = new NavBar(this);
        background.add(navBar);

        JLabel label = new JLabel("Boys' Toys 💙", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 20));
        label.setBounds(0, 100, 900, 40);
        background.add(label);

        setVisible(true);

        JPanel toysPanel = new JPanel();
        toysPanel.setLayout(new GridLayout(3, 2, 20, 20));
        toysPanel.setOpaque(false);
        JScrollPane scroll = new JScrollPane(toysPanel);
        scroll.setBounds(150, 80, 600, 400);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        background.add(scroll);

        ArrayList<Product> boysToys = new ArrayList<>();
        for (Product p : AppController.getInstance().getProducts()) {
            if (p.getCategory().equals("Boys")) {
                boysToys.add(p);
            }
        }

        for (Product product : boysToys) {
            toysPanel.add(createToyCard(product));
        }

        setVisible(true);
    }

    private JPanel createToyCard(Product product) {
    JPanel card = new JPanel();
    card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
    card.setOpaque(false);
    card.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    ImageIcon original = new ImageIcon(product.getImagePath());
    Image scaled = original.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
    ImageIcon img = new ImageIcon(scaled);

    JLabel imageLabel = new JLabel(img);
    imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    imageLabel.setBorder(BorderFactory.createLineBorder(new Color(255, 182, 193), 3, true));

    JLabel info = new JLabel(
            "<html><center>" + product.getName() + "<br>" + product.getPrice() + " DA</center></html>",
            SwingConstants.CENTER
    );
    info.setFont(new Font("SansSerif", Font.BOLD, 14));
    info.setAlignmentX(Component.CENTER_ALIGNMENT);

    JButton addBtn = new JButton("Add to Cart");
    addBtn.setBackground(new Color(255, 192, 203));
    addBtn.setFocusPainted(false);
    addBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
    addBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

    addBtn.addActionListener(e -> {
        AppController.getInstance().getCart().addProduct(product);
        JOptionPane.showMessageDialog(null, product.getName() + " added to cart!");
    });

    card.add(imageLabel);
    card.add(Box.createRigidArea(new Dimension(0, 10)));
    card.add(info);
    card.add(Box.createRigidArea(new Dimension(0, 10)));
    card.add(addBtn);

    return card;
    }
}