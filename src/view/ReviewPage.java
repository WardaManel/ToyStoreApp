 package view;

import controller.AppController;
import model.Review;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ReviewPage extends JFrame {

    public ReviewPage() {
        setTitle("FUN LAND - Review");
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

        JLabel title = new JLabel("Leave a Review ⭐", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 22));
        title.setBounds(0, 20, 900, 40);
        background.add(title);

        // ⭐ Review Input Panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(null);
        inputPanel.setBounds(200, 80, 500, 170);
        inputPanel.setOpaque(false);
        background.add(inputPanel);

        JLabel reviewLabel = new JLabel("Your Opinion:");
        reviewLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        reviewLabel.setBounds(10, 10, 200, 30);
        inputPanel.add(reviewLabel);

        JTextArea reviewText = new JTextArea();
        reviewText.setLineWrap(true);
        reviewText.setWrapStyleWord(true);
        JScrollPane reviewScroll = new JScrollPane(reviewText);
        reviewScroll.setBounds(10, 50, 480, 50);
        inputPanel.add(reviewScroll);

        JLabel ratingLabel = new JLabel("Your Rating:");
        ratingLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        ratingLabel.setBounds(10, 110, 200, 30);
        inputPanel.add(ratingLabel);

        String[] stars = {"1", "2", "3", "4", "5"};
        JComboBox<String> ratingBox = new JComboBox<>(stars);
        ratingBox.setBounds(120, 110, 60, 30);
        inputPanel.add(ratingBox);

        JButton submitBtn = new JButton("Submit Review");
        submitBtn.setBounds(320, 110, 150, 30);
        submitBtn.setBackground(new Color(255, 192, 203));
        submitBtn.setFocusPainted(false);
        inputPanel.add(submitBtn);

        // ⭐ Reviews List
        JPanel reviewsPanel = new JPanel();
        reviewsPanel.setLayout(new BoxLayout(reviewsPanel, BoxLayout.Y_AXIS));
        reviewsPanel.setOpaque(false);

        JScrollPane scroll = new JScrollPane(reviewsPanel);
        scroll.setBounds(150, 270, 600, 230);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        background.add(scroll);

        // Load previous reviews
        loadReviews(reviewsPanel);

        submitBtn.addActionListener(e -> {
            String text = reviewText.getText().trim();
            int rating = Integer.parseInt((String) ratingBox.getSelectedItem());

            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please write something.");
                return;
            }

            AppController.getInstance().addReview(new Review(text, rating));

            reviewText.setText("");

            reviewsPanel.removeAll();
            loadReviews(reviewsPanel);
            reviewsPanel.revalidate();
            reviewsPanel.repaint();

            JOptionPane.showMessageDialog(null, "Thank you for your review! 💗");
        });

        setVisible(true);
    }

    private void loadReviews(JPanel container) {
        ArrayList<Review> list = AppController.getInstance().getReviews();

        for (Review r : list) {
            JPanel card = new JPanel();
            card.setLayout(null);
            card.setPreferredSize(new Dimension(560, 100));
            card.setOpaque(false);

            JLabel text = new JLabel("<html>" + r.getOpinion() + "</html>");
            text.setFont(new Font("SansSerif", Font.PLAIN, 14));
            text.setBounds(10, 10, 450, 60);
            card.add(text);
            JLabel stars = new JLabel("⭐".repeat(r.getRating()));
            stars.setFont(new Font("SansSerif", Font.BOLD, 16));
            stars.setBounds(470, 10, 100, 30);
            card.add(stars);

            container.add(card);
        }
    }
}