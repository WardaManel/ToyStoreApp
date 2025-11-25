package view;

import controller.AppController;
import model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CartPage extends JFrame {

    public CartPage() {
        setTitle("FUN LAND - Cart");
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

        JLabel title = new JLabel("Your Shopping Cart 🛒", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setBounds(0, 20, 900, 40);
        background.add(title);

        JPanel cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setOpaque(false);

        JScrollPane scroll = new JScrollPane(cartPanel);
        scroll.setBounds(150, 70, 600, 350);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        background.add(scroll);

        ArrayList<Product> cartItems = AppController.getInstance().getCart().getProducts();

        for (Product product : cartItems) {
            cartPanel.add(createCartItem(product));
        }

        double total = AppController.getInstance().getCart().getTotal();

        JLabel totalLabel = new JLabel("Total: " + total + " DA", SwingConstants.CENTER);
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        totalLabel.setBounds(0, 430, 900, 30);
        background.add(totalLabel);

        JButton checkoutBtn = new JButton("Proceed to Checkout");
        checkoutBtn.setBounds(350, 480, 200, 40);
        checkoutBtn.setBackground(new Color(255, 192, 203));
        checkoutBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        checkoutBtn.setFocusPainted(false);
        background.add(checkoutBtn);

        checkoutBtn.addActionListener(e -> {
            new CheckoutPage();
            dispose();
        });

        setVisible(true);
    }

    private JPanel createCartItem(Product product) {
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setPreferredSize(new Dimension(550, 120));
        panel.setOpaque(false);

        ImageIcon original = new ImageIcon(product.getImagePath());
        Image scaled = original.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        JLabel pic = new JLabel(new ImageIcon(scaled));
        pic.setBounds(10, 10, 90, 90);
        panel.add(pic);

        JLabel info = new JLabel("<html>" + product.getName() + "<br>" + product.getPrice() + " DA</html>");
        info.setFont(new Font("SansSerif", Font.BOLD, 14));
        info.setBounds(120, 20, 250, 60);
        panel.add(info);

        JButton removeBtn = new JButton("Remove");
        removeBtn.setBounds(400, 40, 100, 30);
        removeBtn.setBackground(new Color(255, 182, 193));
        removeBtn.setFocusPainted(false);
        panel.add(removeBtn);

        removeBtn.addActionListener(e -> {
            AppController.getInstance().getCart().removeProduct(product);
            new CartPage();
            SwingUtilities.getWindowAncestor(panel).dispose();
        });

        return panel;
    }
}