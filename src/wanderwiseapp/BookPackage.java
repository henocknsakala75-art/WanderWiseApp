package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class BookPackage extends JFrame implements ActionListener {
    
    // Components
    private Choice cpackage;
    private JTextField tfpersons;
    private String username;
    private JLabel labelusername, labelid, labelnumber, labelphone, labelprice;
    private JButton checkprice, bookpackage, back;
    
    // Price constants
    private static final int GOLD_PRICE = 1500;
    private static final int SILVER_PRICE = 1100;
    private static final int BRONZE_PRICE = 800;
    
  public  BookPackage(String username) {
        this.username = username;
        setTitle("Book Travel Package - WanderWise Agency");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        this.setResizable(false);
        
        // Create main panel with BorderLayout
        setLayout(new BorderLayout());
        
        // Create header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 75, 125));
        headerPanel.setPreferredSize(new Dimension(1100, 80));
        headerPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("BOOK TRAVEL PACKAGE");
        titleLabel.setBounds(350, 20, 400, 40);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Create content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(null);
        contentPanel.setBackground(Color.WHITE);
        
        // Left panel for form
        JPanel formPanel = new JPanel();
        formPanel.setBounds(50, 20, 450, 380);
        formPanel.setBackground(new Color(240, 248, 255));
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Booking Details",
            0, 0,
            new Font("Times New Roman", Font.BOLD, 18),
            new Color(25, 75, 125)
        ));
        
        // Username
        JLabel lblusername = new JLabel("Username :");
        lblusername.setBounds(40, 40, 120, 25);
        lblusername.setFont(new Font("Times New Roman", Font.BOLD, 16));
        formPanel.add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(180, 40, 220, 25);
        labelusername.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        labelusername.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelusername.setOpaque(true);
        labelusername.setBackground(Color.WHITE);
        formPanel.add(labelusername);
        
        // Select package
        JLabel lblpackage = new JLabel("Select Package :");
        lblpackage.setBounds(40, 80, 140, 25);
        lblpackage.setFont(new Font("Times New Roman", Font.BOLD, 16));
        formPanel.add(lblpackage);
        
        cpackage = new Choice();
        cpackage.add("Gold Package");
        cpackage.add("Silver Package");
        cpackage.add("Bronze Package");
        cpackage.setBounds(180, 80, 220, 25);
        cpackage.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        formPanel.add(cpackage);
        
        // Number of persons
        JLabel lblpersons = new JLabel("Number of Persons :");
        lblpersons.setBounds(40, 120, 160, 25);
        lblpersons.setFont(new Font("Times New Roman", Font.BOLD, 16));
        formPanel.add(lblpersons);
        
        tfpersons = new JTextField("1");
        tfpersons.setBounds(180, 120, 100, 25);
        tfpersons.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        tfpersons.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        formPanel.add(tfpersons);
        
        // Customer Information Section
        JLabel infoTitle = new JLabel("Customer Information");
        infoTitle.setBounds(40, 160, 300, 25);
        infoTitle.setFont(new Font("Times New Roman", Font.BOLD, 16));
        infoTitle.setForeground(new Color(25, 75, 125));
        formPanel.add(infoTitle);
        
        // ID
        JLabel lblid = new JLabel("ID :");
        lblid.setBounds(60, 190, 80, 25);
        lblid.setFont(new Font("Times New Roman", Font.BOLD, 15));
        formPanel.add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(180, 190, 220, 25);
        labelid.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        labelid.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelid.setOpaque(true);
        labelid.setBackground(Color.WHITE);
        formPanel.add(labelid);
        
        // Number
        JLabel lblnumber = new JLabel("Number :");
        lblnumber.setBounds(60, 230, 80, 25);
        lblnumber.setFont(new Font("Times New Roman", Font.BOLD, 15));
        formPanel.add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(180, 230, 220, 25);
        labelnumber.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        labelnumber.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelnumber.setOpaque(true);
        labelnumber.setBackground(Color.WHITE);
        formPanel.add(labelnumber);
        
        // Phone
        JLabel lblphone = new JLabel("Phone :");
        lblphone.setBounds(60, 270, 80, 25);
        lblphone.setFont(new Font("Times New Roman", Font.BOLD, 15));
        formPanel.add(lblphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(180, 270, 220, 25);
        labelphone.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        labelphone.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        labelphone.setOpaque(true);
        labelphone.setBackground(Color.WHITE);
        formPanel.add(labelphone);
        
        // Total Price
        JLabel lbltotal = new JLabel("Total Price :");
        lbltotal.setBounds(60, 310, 100, 25);
        lbltotal.setFont(new Font("Times New Roman", Font.BOLD, 16));
        formPanel.add(lbltotal);
        
        labelprice = new JLabel("$ 0");
        labelprice.setBounds(180, 310, 150, 25);
        labelprice.setFont(new Font("Times New Roman", Font.BOLD, 18));
        labelprice.setForeground(new Color(0, 100, 0));
        formPanel.add(labelprice);
        
        contentPanel.add(formPanel);
        
        // Right panel for image
        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(550, 20, 500, 380);
        imagePanel.setBackground(new Color(240, 248, 255));
        imagePanel.setLayout(null);
        imagePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(180, 180, 180), 2),
            "Package Preview",
            0, 0,
            new Font("Times New Roman", Font.BOLD, 18),
            new Color(25, 75, 125)
        ));
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/bookpackage.jpg"));
        if (i1.getIconWidth() > 0) {
            Image i2 = i1.getImage().getScaledInstance(450, 320, Image.SCALE_SMOOTH);
            ImageIcon i3 = new ImageIcon(i2);
            JLabel image = new JLabel(i3);
            image.setBounds(20, 30, 450, 320);
            imagePanel.add(image);
        } else {
            JLabel errorLabel = new JLabel("Image not available");
            errorLabel.setBounds(150, 150, 200, 30);
            errorLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
            errorLabel.setForeground(Color.RED);
            imagePanel.add(errorLabel);
        }
        
        contentPanel.add(imagePanel);
        
        // Load customer data
        loadCustomerData();
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(200, 420, 700, 60);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(Color.WHITE);
        
        // Check Price button
        checkprice = createStyledButton("Check Price", new Color(60, 130, 200));
        checkprice.setFont(new Font("Times New Roman", Font.BOLD, 16));
        checkprice.addActionListener(this);
        
        // Book Package button
        bookpackage = createStyledButton("Book Package", new Color(0, 150, 0));
        bookpackage.setFont(new Font("Times New Roman", Font.BOLD, 16));
        bookpackage.addActionListener(this);
        
        // Back button
        back = createStyledButton("Back", new Color(200, 50, 50));
        back.setFont(new Font("Times New Roman", Font.BOLD, 16));
        back.addActionListener(this);
        
        buttonPanel.add(checkprice);
        buttonPanel.add(bookpackage);
        buttonPanel.add(back);
        
        contentPanel.add(buttonPanel);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Create footer
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(25, 75, 125));
        footerPanel.setPreferredSize(new Dimension(1100, 40));
        footerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        JLabel footerLabel = new JLabel("WanderWise Travel Agency © 2025");
        footerLabel.setForeground(Color.WHITE);
        footerLabel.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        footerPanel.add(footerLabel);
        
        add(footerPanel, BorderLayout.SOUTH);
        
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
    
    private void loadCustomerData() {
        try {
            if (username == null || username.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No user selected!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Conn conn = new Conn();
            String query = "SELECT * FROM customer WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));            
                labelnumber.setText(rs.getString("number"));          
                labelphone.setText(rs.getString("phone"));
            } else {
                JOptionPane.showMessageDialog(this, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
            rs.close();
            conn.closeConnection();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading customer data!", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == checkprice) {
            calculatePrice();
        } else if (ae.getSource() == bookpackage) {
            bookPackage();
        } else if (ae.getSource() == back) {
            this.dispose();
            // Here you would typically open the previous window
            // new CheckPackage();
        }
    }
    
    private void calculatePrice() {
        String pack = cpackage.getSelectedItem();
        int cost = 0;
        
        if (pack.equals("Gold Package")) {
            cost = GOLD_PRICE;
        } else if (pack.equals("Silver Package")) {
            cost = SILVER_PRICE;
        } else if (pack.equals("Bronze Package")) {
            cost = BRONZE_PRICE;
        }
        
        try {
            int persons = Integer.parseInt(tfpersons.getText());
            if (persons <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "Number of persons must be greater than 0!", 
                    "Invalid Input", 
                    JOptionPane.WARNING_MESSAGE);
                tfpersons.setText("1");
                return;
            }
            
            if (persons > 20) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Booking for more than 20 persons? Contact us for group discounts! Continue?",
                    "Group Booking",
                    JOptionPane.YES_NO_OPTION);
                    
                if (confirm != JOptionPane.YES_OPTION) {
                    tfpersons.setText("1");
                    return;
                }
            }
            
            cost *= persons;
            labelprice.setText("$ " + cost);
            labelprice.setForeground(new Color(0, 100, 0));
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a valid number for persons!", 
                "Invalid Input", 
                JOptionPane.ERROR_MESSAGE);
            tfpersons.setText("1");
        }
    }
    
    private void bookPackage() {
        // Validation
        if (labelprice.getText().equals("$ 0") || labelprice.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please check price first!", 
                "Warning", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (tfpersons.getText().isEmpty() || tfpersons.getText().equals("0")) {
            JOptionPane.showMessageDialog(this, 
                "Please enter number of persons!", 
                "Warning", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (labelid.getText().isEmpty() || labelnumber.getText().isEmpty() || labelphone.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Customer information missing!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Confirm booking
        int confirm = JOptionPane.showConfirmDialog(this,
            "Confirm booking of " + cpackage.getSelectedItem() + 
            " for " + tfpersons.getText() + " person(s) at " + labelprice.getText() + "?",
            "Confirm Booking",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        try {
            Conn c = new Conn();
            String query = "INSERT INTO bookpackage (username, package, persons, id, number, phone, price) " +
                           "VALUES ('" + labelusername.getText() + "', '" + 
                           cpackage.getSelectedItem() + "', '" + tfpersons.getText() + "', '" + 
                           labelid.getText() + "', '" + labelnumber.getText() + "', '" + 
                           labelphone.getText() + "', '" + labelprice.getText() + "')";
            
            c.s.executeUpdate(query);
            
            JOptionPane.showMessageDialog(null, 
                "Package Booked Successfully!\n\n" +
                "Package: " + cpackage.getSelectedItem() + "\n" +
                "Persons: " + tfpersons.getText() + "\n" +
                "Total Price: " + labelprice.getText(),
                "Booking Confirmed",
                JOptionPane.INFORMATION_MESSAGE);
            
            // Reset form
            resetForm();
            
            c.closeConnection();
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Error booking package!\n" + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void resetForm() {
        tfpersons.setText("1");
        labelprice.setText("$ 0");
        labelprice.setForeground(new Color(0, 100, 0));
        cpackage.select("Gold Package");
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
           new BookPackage("");
        });
    }
}