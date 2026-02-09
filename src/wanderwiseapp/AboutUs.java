package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class AboutUs extends JFrame {

    public AboutUs() {
        setTitle("About Us - WanderWise Agency");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(30, 144, 255)); // DodgerBlue
        JLabel headerLabel = new JLabel("✨ Welcome to WanderWise Agency ✨");
        headerLabel.setFont(new Font("Serif", Font.BOLD, 26));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        add(headerPanel, BorderLayout.NORTH);

        // Information panel with styled text
        JEditorPane infoPane = new JEditorPane();
        infoPane.setContentType("text/html");
        infoPane.setEditable(false);
        infoPane.setText(
                "<html><body style='font-family:Times New Roman; font-size:14px; color:#333; padding:15px;'>"
                + "<h2>Who We Are</h2>"
                + "<p>We specialize in <b>travel planning</b> to help you explore the world. "
                + "Our dedicated team works tirelessly to build personalized itineraries that suit your preferences.</p>"
                + "<h3>🌍 Services We Offer</h3>"
                + "<ul>"
                + "<li>Custom Travel Itineraries</li>"
                + "<li>Hotel Bookings</li>"
                + "<li>Other Reservations</li>"
                + "<li>Local Tours and Activities</li>"
                + "<li>Travel Insurance</li>"
                + "</ul>"
                + "<h3>💡 Why Choose Us?</h3>"
                + "<ol>"
                + "<li>Experienced Travel Experts</li>"
                + "<li>24/7 Customer Support</li>"
                + "<li>Special Discounts and Offers</li>"
                + "<li>User-Friendly Booking System</li>"
                + "</ol>"
                + "<h3>💬 Testimonials</h3>"
                + "<blockquote>\"We had an amazing honeymoon thanks to WanderWise! Everything was perfectly planned.\" – Sarah & John</blockquote>"
                + "<blockquote>\"The team at WanderWise went above and beyond! Truly a remarkable experience.\" – Alice</blockquote>"
                + "<blockquote>\"Our family trip to Japan was unforgettable. The itinerary balanced culture, fun, and relaxation perfectly.\" – The Martinez Family</blockquote>"
                + "<blockquote>\"Booking with WanderWise saved us so much time and stress. Highly recommend their services!\" – David</blockquote>"
                + "<blockquote>\"From start to finish, everything was seamless. We’ll definitely book again.\" – Priya & Arjun</blockquote>"
                + "<blockquote>\"The local tours arranged by WanderWise gave us authentic experiences we couldn’t have found ourselves.\" – Marco</blockquote>"
                + "<h3>📢 Connect with Us</h3>"
                + "<p>Follow us on social media for the latest updates.<br>"
                + "Join our newsletter for exclusive offers and destination highlights!</p>"
                + "<p><b>Contact us:</b> support@wanderwise.com</p>"
                + "<p style='text-align:center; font-style:italic;'>Thank you for choosing WanderWise!</p>"
                + "</body></html>"
            );


        JScrollPane scrollPane = new JScrollPane(infoPane);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        // Footer with close button
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        JButton closeButton = new JButton("Close");
        closeButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        closeButton.setBackground(new Color(220, 20, 60)); // Crimson
        closeButton.setForeground(Color.WHITE);
        closeButton.setFocusPainted(false);
        closeButton.setPreferredSize(new Dimension(100, 35));
        closeButton.addActionListener(e -> setVisible(false));
        footerPanel.add(closeButton);
        add(footerPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AboutUs::new);
    }
}
