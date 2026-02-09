package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class ViewBookedHotel extends JFrame implements ActionListener {
    // Components
    private JButton back;
    private JLabel labelusername, labelhotel, labelpersons, labeldays, labelac, labelfood;
    private JLabel labelid, labelnumber, labelphone, labelprice;
    private String username;
    
   public ViewBookedHotel(String username) {
        this.username = username;
        
        setTitle("View Booked Hotel - WanderWise Agency");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        // Set layout
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        // Create header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 75, 125));
        headerPanel.setPreferredSize(new Dimension(1100, 80));
        headerPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("VIEW BOOKED HOTEL DETAILS");
        titleLabel.setBounds(350, 20, 500, 40);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Create main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBackground(Color.WHITE);
        
        // Left panel for hotel details
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBounds(50, 20, 450, 460);
        detailsPanel.setBackground(new Color(240, 248, 255));
        detailsPanel.setLayout(null);
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Hotel Booking Information",
            0, 0,
            new Font("Times New Roman", Font.BOLD, 18),
            new Color(25, 75, 125)
        ));
        
        // Username
        JLabel lblusername = new JLabel("Username :");
        lblusername.setBounds(30, 40, 150, 25);
        lblusername.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(200, 40, 220, 25);
        labelusername.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelusername.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelusername.setOpaque(true);
        labelusername.setBackground(Color.WHITE);
        detailsPanel.add(labelusername);
        
        // Hotel Name
        JLabel lblhotel = new JLabel("Hotel Name :");
        lblhotel.setBounds(30, 80, 150, 25);
        lblhotel.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblhotel);
        
        labelhotel = new JLabel();
        labelhotel.setBounds(200, 80, 220, 25);
        labelhotel.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelhotel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelhotel.setOpaque(true);
        labelhotel.setBackground(Color.WHITE);
        detailsPanel.add(labelhotel);
        
        // Total Persons
        JLabel lblpersons = new JLabel("Total Persons :");
        lblpersons.setBounds(30, 120, 150, 25);
        lblpersons.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblpersons);
        
        labelpersons = new JLabel();
        labelpersons.setBounds(200, 120, 220, 25);
        labelpersons.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelpersons.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelpersons.setOpaque(true);
        labelpersons.setBackground(Color.WHITE);
        detailsPanel.add(labelpersons);
        
        // Total Days
        JLabel lbldays = new JLabel("Total Days :");
        lbldays.setBounds(30, 160, 150, 25);
        lbldays.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lbldays);
        
        labeldays = new JLabel();
        labeldays.setBounds(200, 160, 220, 25);
        labeldays.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labeldays.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labeldays.setOpaque(true);
        labeldays.setBackground(Color.WHITE);
        detailsPanel.add(labeldays);
        
        // AC/Non-AC
        JLabel lblac = new JLabel("AC/Non-AC :");
        lblac.setBounds(30, 200, 150, 25);
        lblac.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblac);
        
        labelac = new JLabel();
        labelac.setBounds(200, 200, 220, 25);
        labelac.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelac.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelac.setOpaque(true);
        labelac.setBackground(Color.WHITE);
        detailsPanel.add(labelac);
        
        // Food Included
        JLabel lblfood = new JLabel("Food Included :");
        lblfood.setBounds(30, 240, 150, 25);
        lblfood.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblfood);
        
        labelfood = new JLabel();
        labelfood.setBounds(200, 240, 220, 25);
        labelfood.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelfood.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelfood.setOpaque(true);
        labelfood.setBackground(Color.WHITE);
        detailsPanel.add(labelfood);
        
        // ID
        JLabel lblid = new JLabel("ID :");
        lblid.setBounds(30, 280, 150, 25);
        lblid.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(200, 280, 220, 25);
        labelid.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelid.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelid.setOpaque(true);
        labelid.setBackground(Color.WHITE);
        detailsPanel.add(labelid);
        
        // Number
        JLabel lblnumber = new JLabel("Contact Number :");
        lblnumber.setBounds(30, 320, 150, 25);
        lblnumber.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(200, 320, 220, 25);
        labelnumber.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelnumber.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelnumber.setOpaque(true);
        labelnumber.setBackground(Color.WHITE);
        detailsPanel.add(labelnumber);
        
        // Phone
        JLabel lblphone = new JLabel("Phone :");
        lblphone.setBounds(30, 360, 150, 25);
        lblphone.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(200, 360, 220, 25);
        labelphone.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelphone.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelphone.setOpaque(true);
        labelphone.setBackground(Color.WHITE);
        detailsPanel.add(labelphone);
        
        // Total Price
        JLabel lblprice = new JLabel("Total Cost :");
        lblprice.setBounds(30, 400, 150, 25);
        lblprice.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblprice);
        
        labelprice = new JLabel();
        labelprice.setBounds(200, 400, 220, 25);
        labelprice.setFont(new Font("Times New Roman", Font.BOLD, 16));
        labelprice.setForeground(new Color(0, 100, 0));
        labelprice.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelprice.setOpaque(true);
        labelprice.setBackground(Color.WHITE);
        detailsPanel.add(labelprice);
        
        contentPanel.add(detailsPanel);
        
        // Right panel for image and hotel features
        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(550, 20, 500, 480);
        imagePanel.setBackground(new Color(240, 248, 255));
        imagePanel.setLayout(null);
        imagePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Hotel Preview & Amenities",
            0, 0,
            new Font("Times New Roman", Font.BOLD, 18),
            new Color(25, 75, 125)
        ));
        
        // Hotel image
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/bookedDetails2.jpg"));
            if (i1.getIconWidth() > 0) {
                Image i2 = i1.getImage().getScaledInstance(450, 280, Image.SCALE_SMOOTH);
                ImageIcon i3 = new ImageIcon(i2);
                JLabel image = new JLabel(i3);
                image.setBounds(25, 30, 450, 280);
                
                // Add image border
                image.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                    BorderFactory.createLineBorder(Color.WHITE, 2)
                ));
                imagePanel.add(image);
            } else {
                JLabel errorLabel = new JLabel("Hotel Image not available");
                errorLabel.setBounds(150, 150, 200, 30);
                errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
                errorLabel.setForeground(Color.RED);
                imagePanel.add(errorLabel);
            }
        } catch (Exception e) {
            JLabel errorLabel = new JLabel("Hotel Image not available");
            errorLabel.setBounds(150, 150, 200, 30);
            errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
            errorLabel.setForeground(Color.RED);
            imagePanel.add(errorLabel);
        }
        
        // Hotel amenities section
        JLabel amenitiesTitle = new JLabel("Hotel Amenities Included:");
        amenitiesTitle.setBounds(25, 320, 300, 25);
        amenitiesTitle.setFont(new Font("Times New Roman", Font.BOLD, 16));
        amenitiesTitle.setForeground(new Color(25, 75, 125));
        imagePanel.add(amenitiesTitle);
        
        JLabel amenities = new JLabel("<html><div style='text-align: left;'>" +
                                      "• Free WiFi<br>" +
                                      "• Swimming Pool<br>" +
                                      "• Gym & Spa<br>" +
                                      "• 24/7 Room Service<br>" +
                                      "• Daily Housekeeping<br>" +
                                      "• Concierge Service</div></html>");
        amenities.setBounds(40, 350, 400, 110);
        amenities.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        amenities.setForeground(new Color(60, 60, 60));
        imagePanel.add(amenities);
        
        contentPanel.add(imagePanel);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(150, 480, 400, 60);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        back = createStyledButton("Back to Dashboard", new Color(60, 130, 200));
        back.setFont(new Font("Times New Roman", Font.BOLD, 16));
        back.addActionListener(this);
        
        // Add print button
        JButton printButton = createStyledButton("Print Details", new Color(0, 150, 0));
        printButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        printButton.addActionListener(e -> printHotelDetails());
        
        // Add contact support button
        JButton supportButton = createStyledButton("Contact Support", new Color(255, 140, 0));
        supportButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        supportButton.addActionListener(e -> contactHotelSupport());
        
        buttonPanel.add(back);
        buttonPanel.add(printButton);
        buttonPanel.add(supportButton);
        
        contentPanel.add(buttonPanel);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Create footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(25, 75, 125));
        footerPanel.setPreferredSize(new Dimension(1100, 40));
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        JLabel footerLabel = new JLabel("WanderWise Travel Agency © 2024 - Hotel bookings are confirmed within 24 hours");
        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        footerPanel.add(footerLabel);
        
        add(footerPanel, BorderLayout.SOUTH);
        
        // Load hotel booking data
        loadHotelBookingData();
        
        setVisible(true);
    }
    
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Times New Roman", Font.BOLD, 16));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                Color hoverColor = new Color(
                    Math.min(color.getRed() + 20, 255),
                    Math.min(color.getGreen() + 20, 255),
                    Math.min(color.getBlue() + 20, 255)
                );
                button.setBackground(hoverColor);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void loadHotelBookingData() {
        try {
            if (username == null || username.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No user specified!", 
                    "Warning", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Conn conn = new Conn();
            String query = "SELECT * FROM bookhotel WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelhotel.setText(rs.getString("name"));
                labelnumber.setText(rs.getString("number"));
                labelpersons.setText(rs.getString("persons"));
                labelphone.setText(rs.getString("phone"));
                labelprice.setText(rs.getString("price"));
                labelac.setText(rs.getString("ac"));
                labelfood.setText(rs.getString("food"));
                labeldays.setText(rs.getString("days"));
                
                // Update window title with hotel name
                String hotelName = rs.getString("name");
                if (hotelName != null && !hotelName.isEmpty()) {
                    setTitle("View Booked Hotel: " + hotelName + " - WanderWise Agency");
                }
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(this, 
                    "<html><div style='text-align: center;'>No hotel booking found for user: " + username + 
                    "<br>Please book a hotel first.</div></html>", 
                    "No Hotel Booking Found", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
                // Set default values
                labelusername.setText(username);
                labelhotel.setText("No Hotel Booked");
                labelhotel.setForeground(Color.RED);
                
                // Clear other fields
                labelid.setText("");
                labelnumber.setText("");
                labelpersons.setText("");
                labelphone.setText("");
                labelprice.setText("");
                labelac.setText("");
                labelfood.setText("");
                labeldays.setText("");
            }
            
            rs.close();
            conn.closeConnection();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading hotel booking data: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void printHotelDetails() {
        // Check if there's any booking data
        if (labelhotel.getText().isEmpty() || labelhotel.getText().equals("No Hotel Booked")) {
            JOptionPane.showMessageDialog(this,
                "No hotel booking data to print!",
                "No Data",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create a printable summary
        String hotelSummary = 
            "==============================\n" +
            "WANDERWISE TRAVEL AGENCY\n" +
            "==============================\n" +
            "Hotel Booking Details\n" +
            "==============================\n" +
            "Username: " + labelusername.getText() + "\n" +
            "Hotel Name: " + labelhotel.getText() + "\n" +
            "Total Persons: " + labelpersons.getText() + "\n" +
            "Total Days: " + labeldays.getText() + "\n" +
            "Room Type: " + labelac.getText() + "\n" +
            "Food Included: " + labelfood.getText() + "\n" +
            "Booking ID: " + labelid.getText() + "\n" +
            "Contact Number: " + labelnumber.getText() + "\n" +
            "Phone: " + labelphone.getText() + "\n" +
            "Total Cost: " + labelprice.getText() + "\n" +
            "==============================\n" +
            "Amenities Included:\n" +
            "• Free WiFi\n" +
            "• Swimming Pool\n" +
            "• Gym & Spa\n" +
            "• 24/7 Room Service\n" +
            "• Daily Housekeeping\n" +
            "• Concierge Service\n" +
            "==============================\n" +
            "Thank you for choosing WanderWise!\n" +
            "For hotel support: hotels@wanderwise.com\n" +
            "Phone: 1-800-WANDERWISE\n" +
            "==============================\n";
        
        // Show in dialog
        JTextArea textArea = new JTextArea(hotelSummary, 25, 40);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        int option = JOptionPane.showConfirmDialog(this,
            scrollPane,
            "Print Hotel Booking Details",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.INFORMATION_MESSAGE);
        
        if (option == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(this,
                "Hotel booking details ready for printing.\nYou can copy the text above or take a screenshot.",
                "Print Ready",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void contactHotelSupport() {
        String message = "<html><div style='text-align: center;'>" +
                        "<h3>Hotel Booking Support</h3>" +
                        "<p>For any questions about your hotel booking:</p>" +
                        "<p><b>Email:</b> hotelsupport@wanderwise.com</p>" +
                        "<p><b>Phone:</b> 1-800-HOTEL-WISE (1-800-468-3594)</p>" +
                        "<p><b>Hours:</b> 24/7 Support Available</p>" +
                        "<p>Please have your booking ID ready: <b>" + labelid.getText() + "</b></p>" +
                        "</div></html>";
        
        JOptionPane.showMessageDialog(this,
            message,
            "Contact Hotel Support",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            this.dispose();

        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewBookedHotel("");
        });
    }
}