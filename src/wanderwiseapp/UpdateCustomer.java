package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import javax.swing.border.*;

public class UpdateCustomer extends JFrame implements ActionListener {
    
    JLabel labelusername, labelname;
    JTextField tfid, tfnumber, tfcountry, tfaddress, tfphone, tfemail, tfgender;
    JButton Update, back;
    
   public UpdateCustomer(String username) {
        setSize(850, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("Update Customer Details - WanderWise");
        this.setResizable(false);
        
        // Apply modern design
        applyModernDesign(username);
        
        setVisible(true);
    }
    
    private void applyModernDesign(String username) {
        // Main panel with gradient background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Create gradient background
                Color color1 = new Color(240, 248, 255);  // Alice Blue
                Color color2 = new Color(230, 240, 255);  // Light Blue
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 0, 850, 600);
        setContentPane(mainPanel);
        
        // Form container panel
        JPanel formPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Add subtle shadow
                g2d.setColor(new Color(0, 0, 0, 10));
                g2d.fillRoundRect(2, 2, getWidth(), getHeight(), 20, 20);
            }
        };
        formPanel.setLayout(null);
        formPanel.setBounds(30, 30, 400, 550);
        mainPanel.add(formPanel);
        
        // Title
        JLabel text = new JLabel("UPDATE DETAILS");
        text.setBounds(20, 20, 360, 40);
        text.setFont(new Font("Segoe UI", Font.BOLD, 24));
        text.setForeground(new Color(30, 144, 255));
        formPanel.add(text);
        
        // Subtitle
        JLabel subtitle = new JLabel("Update your personal information");
        subtitle.setBounds(20, 60, 360, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 100, 100));
        formPanel.add(subtitle);
        
        // Separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        separator.setBounds(20, 90, 360, 1);
        separator.setBackground(new Color(230, 230, 230));
        formPanel.add(separator);
        
        // Username 
        JLabel lblusername = createLabel("Username:", 110);
        formPanel.add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(150, 110, 230, 25);
        labelusername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelusername.setForeground(new Color(30, 144, 255));
        formPanel.add(labelusername);
        
        // ID
        JLabel lblid = createLabel("ID Type:", 150);
        formPanel.add(lblid);
        
        tfid = createTextField("", 150);
        formPanel.add(tfid);
        
        // ID Number
        JLabel lblnumber = createLabel("ID Number:", 190);
        formPanel.add(lblnumber);
        
        tfnumber = createTextField("", 190);
        formPanel.add(tfnumber);
        
        // Name
        JLabel lblname = createLabel("Full Name:", 230);
        formPanel.add(lblname);
        
        labelname = new JLabel();
        labelname.setBounds(150, 230, 230, 25);
        labelname.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelname.setForeground(new Color(30, 144, 255));
        formPanel.add(labelname);
        
        // Gender
        JLabel lblgender = createLabel("Gender:", 270);
        formPanel.add(lblgender);
        
        tfgender = createTextField("", 270);
        formPanel.add(tfgender);
        
        // Country
        JLabel lblcountry = createLabel("Country:", 310);
        formPanel.add(lblcountry);
        
        tfcountry = createTextField("", 310);
        formPanel.add(tfcountry);
        
        // Address
        JLabel lbladdress = createLabel("Address:", 350);
        formPanel.add(lbladdress);
        
        tfaddress = createTextField("", 350);
        formPanel.add(tfaddress);
        
        // Email
        JLabel lblemail = createLabel("Email:", 390);
        formPanel.add(lblemail);
        
        tfemail = createTextField("", 390);
        formPanel.add(tfemail);
        
        // Phone
        JLabel lblphone = createLabel("Phone:", 430);
        formPanel.add(lblphone);
        
        tfphone = createTextField("", 430);
        formPanel.add(tfphone);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setBounds(20, 490, 360, 50);
        buttonPanel.setOpaque(false);
        formPanel.add(buttonPanel);
        
        // Back Button
        back = createStyledButton("← Back", new Color(149, 165, 166));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Update Button
        Update = createStyledButton("Update", new Color(52, 152, 219));
        Update.addActionListener(this);
        buttonPanel.add(Update);
        
        // Right image panel
        JPanel imagePanel = new JPanel();
        imagePanel.setLayout(null);
        imagePanel.setBounds(450, 30, 370, 520);
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        mainPanel.add(imagePanel);
        
        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/update3.jpg"));
        Image i2 = i1.getImage().getScaledInstance(350, 300, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(10, 10, 350, 300);
        imagePanel.add(image);
        
        // Update benefits text
        JLabel benefitsText = new JLabel("<html><div style='text-align: center;'><b>Keep Your Details Updated</b><br><br>" +
            "• Ensure accurate bookings<br>" +
            "• Receive important updates<br>" +
            "• Faster check-in process<br>" +
            "• Personalized service<br>" +
            "• Better travel experience</div></html>");
        benefitsText.setBounds(10, 320, 350, 180);
        benefitsText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        benefitsText.setForeground(new Color(80, 80, 80));
        benefitsText.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(benefitsText);
        
        // Load customer data from database
        loadCustomerData(username);
    }
    
    private JLabel createLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(20, y, 120, 25);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }
    
    private JTextField createTextField(String defaultValue, int y) {
        JTextField textField = new JTextField(defaultValue);
        textField.setBounds(150, y, 230, 35);
        textField.setBackground(new Color(248, 248, 248));
        textField.setForeground(new Color(40, 40, 40));
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        textField.setCaretColor(new Color(30, 144, 255));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return textField;
    }
    
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.1f), 2),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)
                ));
            }
        });
        
        return button;
    }
    
    private Color darkenColor(Color color, float factor) {
        int r = Math.max((int)(color.getRed() * (1 - factor)), 0);
        int g = Math.max((int)(color.getGreen() * (1 - factor)), 0);
        int b = Math.max((int)(color.getBlue() * (1 - factor)), 0);
        return new Color(r, g, b);
    }
    
    private Color brightenColor(Color color, float factor) {
        int r = Math.min((int)(color.getRed() * (1 + factor)), 255);
        int g = Math.min((int)(color.getGreen() * (1 + factor)), 255);
        int b = Math.min((int)(color.getBlue() * (1 + factor)), 255);
        return new Color(r, g, b);
    }
    
    private void loadCustomerData(String username) {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer WHERE username = '" + username + "'");
            
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelname.setText(rs.getString("name"));
                tfid.setText(rs.getString("id"));
                tfnumber.setText(rs.getString("number"));
                tfgender.setText(rs.getString("gender"));
                tfcountry.setText(rs.getString("country"));
                tfaddress.setText(rs.getString("address"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
            } else {
                showMessage("No customer data found for this user.", "error");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error loading customer data: " + e.getMessage(), "error");
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == Update) {
            handleUpdateCustomer();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }
    
    private void handleUpdateCustomer() {
        String username = labelusername.getText();
        String id = tfid.getText().trim();
        String number = tfnumber.getText().trim();
        String name = labelname.getText();
        String gender = tfgender.getText().trim();
        String country = tfcountry.getText().trim();
        String address = tfaddress.getText().trim();
        String phone = tfphone.getText().trim();
        String email = tfemail.getText().trim();
        
        // Validation
        if (id.isEmpty() || number.isEmpty() || gender.isEmpty() || 
            country.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            showMessage("Please fill in all fields!", "error");
            return;
        }
        
        // Email validation
        if (!email.contains("@") || !email.contains(".")) {
            showMessage("Please enter a valid email address!", "error");
            return;
        }
        
        try {
            Conn c = new Conn();
            String query = "UPDATE customer SET id = '" + id + "', number = '" + number + "', " +
                           "name = '" + name + "', gender = '" + gender + "', country = '" + country + "', " +
                           "address = '" + address + "', phone = '" + phone + "', email = '" + email + "' " +
                           "WHERE username = '" + username + "'";
            
            int rowsAffected = c.s.executeUpdate(query);
            
            if (rowsAffected > 0) {
                showMessage("Customer details updated successfully! ✓", "success");
            } else {
                showMessage("No changes were made to the record.", "info");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error updating customer details: " + e.getMessage(), "error");
        }
    }
    
    private void showMessage(String message, String type) {
        Color color;
        String title;
        String icon = "";
        
        if (type.equals("success")) {
            color = new Color(46, 204, 113, 230); // Green
            title = "Success";
            icon = "✓ ";
        } else if (type.equals("error")) {
            color = new Color(231, 76, 60, 230); // Red
            title = "Error";
            icon = "✗ ";
        } else {
            color = new Color(52, 152, 219, 230); // Blue
            title = "Info";
            icon = "ℹ️ ";
        }
        
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(400, 180);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel messageLabel = new JLabel("<html><div style='text-align: center;'>" + icon + message + "</div></html>");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setForeground(Color.WHITE);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(messageLabel, BorderLayout.CENTER);
        
        JButton okButton = new JButton("OK");
        okButton.setBackground(Color.WHITE);
        okButton.setForeground(type.equals("success") ? new Color(46, 204, 113) : 
                              type.equals("error") ? new Color(231, 76, 60) : new Color(52, 152, 219));
        okButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        okButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        okButton.addActionListener(e -> {
            dialog.dispose();
            if (type.equals("success")) {
                setVisible(false);
            }
        });
        
        // Auto-close success messages after 2 seconds
        if (type.equals("success")) {
            Timer timer = new Timer(2000, e -> {
                dialog.dispose();
                setVisible(false);
            });
            timer.setRepeats(false);
            timer.start();
        }
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UpdateCustomer("");
        });
    }
}