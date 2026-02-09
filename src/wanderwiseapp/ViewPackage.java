package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;

public class ViewPackage extends JFrame implements ActionListener {
    // Components
    private JButton back;
    private JLabel labelusername, labelpackage, labelpersons, labelid, labelnumber, labelphone, labelprice;
    private JLabel labelstatus; // Added for booking status
    private String username;
    
    public ViewPackage(String username) {
        this.username = username;
        
        setTitle("View Package Details - WanderWise Agency");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        
        // Set layout
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);
        
        // Create header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 75, 125));
        headerPanel.setPreferredSize(new Dimension(1000, 80));
        headerPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("VIEW PACKAGE DETAILS");
        titleLabel.setBounds(350, 20, 500, 40);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Create main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBackground(Color.WHITE);
        
        // Left panel for details
        JPanel detailsPanel = new JPanel();
        detailsPanel.setBounds(50, 20, 400, 380);
        detailsPanel.setBackground(new Color(240, 248, 255));
        detailsPanel.setLayout(null);
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Booking Information",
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
        labelusername.setBounds(200, 40, 170, 25);
        labelusername.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelusername.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelusername.setOpaque(true);
        labelusername.setBackground(Color.WHITE);
        detailsPanel.add(labelusername);
        
        // Package
        JLabel lblpackage = new JLabel("Package :");
        lblpackage.setBounds(30, 80, 150, 25);
        lblpackage.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblpackage);
        
        labelpackage = new JLabel();
        labelpackage.setBounds(200, 80, 170, 25);
        labelpackage.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelpackage.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelpackage.setOpaque(true);
        labelpackage.setBackground(Color.WHITE);
        detailsPanel.add(labelpackage);
        
        // Persons
        JLabel lblpersons = new JLabel("Total Persons :");
        lblpersons.setBounds(30, 120, 150, 25);
        lblpersons.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblpersons);
        
        labelpersons = new JLabel();
        labelpersons.setBounds(200, 120, 170, 25);
        labelpersons.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelpersons.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelpersons.setOpaque(true);
        labelpersons.setBackground(Color.WHITE);
        detailsPanel.add(labelpersons);
        
        // ID
        JLabel lblid = new JLabel("ID :");
        lblid.setBounds(30, 160, 150, 25);
        lblid.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(200, 160, 170, 25);
        labelid.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelid.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelid.setOpaque(true);
        labelid.setBackground(Color.WHITE);
        detailsPanel.add(labelid);
        
        // Number
        JLabel lblnumber = new JLabel("Number :");
        lblnumber.setBounds(30, 200, 150, 25);
        lblnumber.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(200, 200, 170, 25);
        labelnumber.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelnumber.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelnumber.setOpaque(true);
        labelnumber.setBackground(Color.WHITE);
        detailsPanel.add(labelnumber);
        
        // Phone
        JLabel lblphone = new JLabel("Phone :");
        lblphone.setBounds(30, 240, 150, 25);
        lblphone.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(200, 240, 170, 25);
        labelphone.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelphone.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelphone.setOpaque(true);
        labelphone.setBackground(Color.WHITE);
        detailsPanel.add(labelphone);
        
        // Price
        JLabel lblprice = new JLabel("Total Price :");
        lblprice.setBounds(30, 280, 150, 25);
        lblprice.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblprice);
        
        labelprice = new JLabel();
        labelprice.setBounds(200, 280, 170, 25);
        labelprice.setFont(new Font("Times New Roman", Font.BOLD, 16));
        labelprice.setForeground(new Color(0, 100, 0));
        labelprice.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelprice.setOpaque(true);
        labelprice.setBackground(Color.WHITE);
        detailsPanel.add(labelprice);
        
        // Booking Status (if available in database)
        JLabel lblstatus = new JLabel("Status :");
        lblstatus.setBounds(30, 320, 150, 25);
        lblstatus.setFont(new Font("Times New Roman", Font.BOLD, 16));
        detailsPanel.add(lblstatus);
        
        labelstatus = new JLabel("Confirmed");
        labelstatus.setBounds(200, 320, 170, 25);
        labelstatus.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelstatus.setForeground(new Color(0, 100, 0));
        labelstatus.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelstatus.setOpaque(true);
        labelstatus.setBackground(new Color(220, 255, 220));
        detailsPanel.add(labelstatus);
        
        contentPanel.add(detailsPanel);
        
        // Right panel for image
        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(500, 20, 450, 440);
        imagePanel.setBackground(new Color(240, 248, 255));
        imagePanel.setLayout(null);
        imagePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Package Preview",
            0, 0,
            new Font("Times New Roman", Font.BOLD, 18),
            new Color(25, 75, 125)
        ));
        
        // Load appropriate image based on package
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/hotel12.jpg"));
            if (i1.getIconWidth() > 0) {
                Image i2 = i1.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
                ImageIcon i3 = new ImageIcon(i2);
                JLabel image = new JLabel(i3);
                image.setBounds(25, 30, 400, 300);
                
                // Add image border and shadow effect
                image.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(100, 100, 100), 1),
                    BorderFactory.createLineBorder(Color.WHITE, 2)
                ));
                imagePanel.add(image);
            } else {
                JLabel errorLabel = new JLabel("Image not available");
                errorLabel.setBounds(150, 150, 200, 30);
                errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
                errorLabel.setForeground(Color.RED);
                imagePanel.add(errorLabel);
            }
        } catch (Exception e) {
            JLabel errorLabel = new JLabel("Image not available");
            errorLabel.setBounds(150, 150, 200, 30);
            errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
            errorLabel.setForeground(Color.RED);
            imagePanel.add(errorLabel);
        }
        
        // Add package details text
        JLabel packageDetails = new JLabel("<html><div style='text-align: center;'>Your travel package includes:<br>" +
                                          "• Accommodation<br>" +
                                          "• Meals as specified<br>" +
                                          "• Transportation<br>" +
                                          "• Guided tours<br>" +
                                          "• 24/7 Support</div></html>");
        packageDetails.setBounds(25, 340, 400, 90);
        packageDetails.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        packageDetails.setForeground(new Color(60, 60, 60));
        imagePanel.add(packageDetails);
        
        contentPanel.add(imagePanel);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(150, 420, 300, 50);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        back = createStyledButton("Back", new Color(60, 130, 200));
        back.setFont(new Font("Times New Roman", Font.BOLD, 16));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Add print button
        JButton printButton = createStyledButton("Print Details", new Color(0, 150, 0));
        printButton.setFont(new Font("Times New Roman", Font.BOLD, 16));
        printButton.addActionListener(e -> printBookingDetails());
        buttonPanel.add(printButton);
        
        contentPanel.add(buttonPanel);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Create footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(25, 75, 125));
        footerPanel.setPreferredSize(new Dimension(1000, 40));
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        JLabel footerLabel = new JLabel("WanderWise Travel Agency © 2024 - Your booking details are secure");
        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Times New Roman", Font.PLAIN, 12));
        footerPanel.add(footerLabel);
        
        add(footerPanel, BorderLayout.SOUTH);
        
        // Load booking data
        loadBookingData();
        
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
    
    private void loadBookingData() {
        try {
            if (username == null || username.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No user specified!", 
                    "Warning", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Conn conn = new Conn();
            // Simplified query without booking_date column
            String query = "SELECT * FROM bookpackage WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            boolean found = false;
            while (rs.next()) {
                found = true;
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelpackage.setText(rs.getString("package"));
                labelnumber.setText(rs.getString("number"));
                labelpersons.setText(rs.getString("persons"));
                labelphone.setText(rs.getString("phone"));
                labelprice.setText(rs.getString("price"));
                
                // Update window title with package name
                setTitle("View Package: " + labelpackage.getText() + " - WanderWise Agency");
                
                // If you want to show only the latest booking, add a break here:
                // break;
            }
            
            if (!found) {
                JOptionPane.showMessageDialog(this, 
                    "<html><div style='text-align: center;'>No booking found for user: " + username + 
                    "<br>Please book a package first.</div></html>", 
                    "No Booking Found", 
                    JOptionPane.INFORMATION_MESSAGE);
                    
                // Set default values or leave empty
                labelusername.setText(username);
                labelpackage.setText("No Package Booked");
                labelpackage.setForeground(Color.RED);
                labelstatus.setText("Not Booked");
                labelstatus.setForeground(Color.RED);
                labelstatus.setBackground(new Color(255, 220, 220));
                
                // Clear other fields
                labelid.setText("");
                labelnumber.setText("");
                labelpersons.setText("");
                labelphone.setText("");
                labelprice.setText("");
            }
            
            rs.close();
            conn.closeConnection();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading booking data: " + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void printBookingDetails() {
        // Check if there's any booking data
        if (labelpackage.getText().isEmpty() || labelpackage.getText().equals("No Package Booked")) {
            JOptionPane.showMessageDialog(this,
                "No booking data to print!",
                "No Data",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Create a printable summary
        String bookingSummary = 
            "==============================\n" +
            "WANDERWISE TRAVEL AGENCY\n" +
            "==============================\n" +
            "Booking Details\n" +
            "==============================\n" +
            "Username: " + labelusername.getText() + "\n" +
            "Package: " + labelpackage.getText() + "\n" +
            "Persons: " + labelpersons.getText() + "\n" +
            "ID: " + labelid.getText() + "\n" +
            "Contact Number: " + labelnumber.getText() + "\n" +
            "Phone: " + labelphone.getText() + "\n" +
            "Total Price: " + labelprice.getText() + "\n" +
            "Status: " + labelstatus.getText() + "\n" +
            "==============================\n" +
            "Thank you for choosing WanderWise!\n" +
            "For support: support@wanderwise.com\n" +
            "==============================\n";
        
        // Show in dialog
        JTextArea textArea = new JTextArea(bookingSummary, 20, 40);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        textArea.setEditable(false);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        int option = JOptionPane.showConfirmDialog(this,
            scrollPane,
            "Print Booking Details",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.INFORMATION_MESSAGE);
        
        if (option == JOptionPane.OK_OPTION) {
            JOptionPane.showMessageDialog(this,
                "Booking details ready for printing.\nYou can copy the text above or take a screenshot.",
                "Print Ready",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == back) {
            this.dispose();
         
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewPackage("");
        });
    }
}