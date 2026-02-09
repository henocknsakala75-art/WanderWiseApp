package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class CheckHotels extends JFrame {

    JLabel[] label = new JLabel[10];
    JLabel caption;

    public CheckHotels() {
        setSize(800, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK);
        this.setResizable(false);

        caption = new JLabel("Loading hotels...");
        caption.setBounds(50, 500, 1000, 70);
        caption.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        caption.setForeground(Color.WHITE);
        add(caption);

        // Add placeholders immediately
        for (int i = 0; i < 10; i++) {
            label[i] = new JLabel("Hotel " + (i + 1));
            label[i].setBounds(0, 0, 800, 600);
            label[i].setHorizontalAlignment(SwingConstants.CENTER);
            label[i].setVerticalAlignment(SwingConstants.CENTER);
            label[i].setForeground(Color.WHITE);
            add(label[i]);
            label[i].setVisible(false);
        }

        // 🚀 Show window immediately
        setVisible(true);

        // Start background image loading
        new Thread(this::loadImages).start();
    }

    private void loadImages() {
        for (int i = 0; i < 10; i++) {
            try {
                ImageIcon originalIcon = new ImageIcon(
                    ClassLoader.getSystemResource("icons2/hotel" + (i + 1) + ".jpg")
                );
                Image scaledImage = originalIcon.getImage()
                    .getScaledInstance(800, 600, Image.SCALE_SMOOTH);

                final int idx = i;
                SwingUtilities.invokeLater(() -> {
                    label[idx].setIcon(new ImageIcon(scaledImage));
                    label[idx].setText(""); // remove placeholder text
                });
            } catch (Exception e) {
                // keep placeholder text if image not found
            }
        }

        // Once images are ready, start slideshow
        SwingUtilities.invokeLater(this::startSlideshow);
    }

    private void startSlideshow() {
        String[] text = {
            "Grand Plaza Hotel, Paris",
            "Sunset Resort Hotel, Maldives",
            "Mountain Lodge Hotel, Swiss Alps",
            "Urban Loft Hotel, New York",
            "Bamboo Garden Resort Hotel, Bali",
            "Desert Oasis Hotel, Dubai UAE",
            "Historic Inn Hotel, Rome",
            "Beachfront Paradise Hotel, Miami",
            "Sakura Ryokan Hotel, Tokyo",
            "Safari Lodge Hotel, Serengeti, Tanzania"
        };

        final int[] index = {0};

        Timer timer = new Timer(2700, e -> {
            if (index[0] > 0) label[index[0] - 1].setVisible(false);
            label[index[0]].setVisible(true);
            caption.setText(text[index[0]]);
            caption.setFont(new Font("Times New Roman", Font.PLAIN, 30));
            index[0] = (index[0] + 1) % label.length;
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CheckHotels::new);
    }
}
