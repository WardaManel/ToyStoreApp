package view;

import controller.AppController;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class SearchResultPage extends JFrame {

    public SearchResultPage(String keyword) {
        setTitle("Search Results");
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

        JLabel title = new JLabel("Results for: " + keyword, SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setBounds(0, 20, 900, 40);
        background.add(title);

        ArrayList<Product> results = AppController.getInstance().searchProducts(keyword);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 2, 20, 20));
        panel.setOpaque(false);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBounds(150, 80, 600, 400);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        background.add(scroll);

        if (results.isEmpty()) {
            JLabel noFound = new JLabel("No results found 😢", SwingConstants.CENTER);
            noFound.setFont(new Font("SansSerif", Font.BOLD, 18));
            noFound.setBounds(0, 250, 900, 40);
            background.add(noFound);
        } else {
            for (Product p : results) {
                panel.add(createToyCard(p));
            }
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