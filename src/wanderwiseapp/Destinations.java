package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class Destinations extends JFrame {

    JLabel[] label = new JLabel[15];
    JLabel caption;

    public Destinations() {
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        this.setResizable(false);

        caption = new JLabel("Loading destinations...");
        caption.setBounds(50, 500, 1000, 70);
        caption.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        caption.setForeground(Color.WHITE);
        add(caption);

        // Add placeholders immediately
        for (int i = 0; i < 15; i++) {
            label[i] = new JLabel("Dest " + (i + 1));
            label[i].setBounds(0, 0, 800, 600);
            label[i].setHorizontalAlignment(SwingConstants.CENTER);
            label[i].setVerticalAlignment(SwingConstants.CENTER);
            label[i].setForeground(Color.WHITE);
            add(label[i]);
            label[i].setVisible(false);
        }

        // Show window immediately
        setVisible(true);

        // Start background image loading
        new Thread(this::loadImages).start();
    }

    private void loadImages() {
        for (int i = 0; i < 15; i++) {
            try {
                ImageIcon originalIcon = new ImageIcon(
                    ClassLoader.getSystemResource("icons2/dest" + (i + 1) + ".jpg")
                );
                Image scaledImage = originalIcon.getImage()
                    .getScaledInstance(800, 600, Image.SCALE_SMOOTH);

                final int idx = i;
                SwingUtilities.invokeLater(() -> {
                    label[idx].setIcon(new ImageIcon(scaledImage));
                    label[idx].setText(""); // remove placeholder text
                });
            } catch (Exception e) {
                
            }
        }

        // Once images are ready, start slideshow
        SwingUtilities.invokeLater(this::startSlideshow);
    }

    private void startSlideshow() {
        // Custom captions for each destination
        String[] destinations = {
            "China", "Japan", "Colombia", "Thailand", "Pakistan",
            "Sweden", "Venezuela", "Paris", "Georgia", "New Zealand",
            "Roma", "Turkey", "Switzerland", "Scotland", "India"
        };

        final int[] index = {0};

        Timer timer = new Timer(2700, e -> {
            if (index[0] > 0) label[index[0] - 1].setVisible(false);
            label[index[0]].setVisible(true);
            caption.setText(destinations[index[0]]);
            caption.setFont(new Font("Times New Roman", Font.PLAIN, 30));
            index[0] = (index[0] + 1) % label.length;
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Destinations::new);
    }
}
