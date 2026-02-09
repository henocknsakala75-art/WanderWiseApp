package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import javax.swing.border.*;

public class AddCustomer extends JFrame implements ActionListener {
    
    JLabel labelusername, labelname;
    JComboBox comboid;
    JTextField tfnumber, tfcountry, tfaddress, tfphone, tfemail;
    JRadioButton rmale, rfemale;
    JButton add, back;
    ButtonGroup bg; 
    
  public  AddCustomer(String username) {
        setSize(850, 650);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Add Customer Details - WanderWise");
        this.setResizable(false);
        
        // Initialize ButtonGroup
        bg = new ButtonGroup();
        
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
        mainPanel.setBounds(0, 0, 850, 650);
        setContentPane(mainPanel);
        
        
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
        formPanel.setBounds(30, 30, 400, 600); 
        mainPanel.add(formPanel);
        
        // Title
        JLabel title = new JLabel("Add Customer Details");
        title.setBounds(20, 20, 360, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(new Color(30, 144, 255));
        formPanel.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Fill in your personal information");
        subtitle.setBounds(20, 60, 360, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 100, 100));
        formPanel.add(subtitle);
        
        // Username 
        JLabel lblusername = new JLabel("Username:");
        lblusername.setBounds(20, 100, 150, 25);
        lblusername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblusername.setForeground(new Color(60, 60, 60));
        formPanel.add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(180, 100, 200, 25);
        labelusername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelusername.setForeground(new Color(30, 144, 255));
        formPanel.add(labelusername);
        
        // Separator
        JSeparator separator1 = new JSeparator(SwingConstants.HORIZONTAL);
        separator1.setBounds(20, 125, 360, 1);
        separator1.setBackground(new Color(230, 230, 230));
        formPanel.add(separator1);
        
        // ID Type
        JLabel lblid = new JLabel("ID Type:");
        lblid.setBounds(20, 140, 150, 25);
        lblid.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblid.setForeground(new Color(60, 60, 60));
        formPanel.add(lblid);
        
        comboid = new JComboBox(new String[] {"Passport", "Driver License", 
            "National ID Card", "Identity Card"});
        comboid.setBounds(180, 140, 200, 35);
        comboid.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        comboid.setBackground(Color.WHITE);
        comboid.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        formPanel.add(comboid);
        
        // ID Number
        JLabel lblnumber = new JLabel("ID Number:");
        lblnumber.setBounds(20, 190, 150, 25);
        lblnumber.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblnumber.setForeground(new Color(60, 60, 60));
        formPanel.add(lblnumber);
        
        tfnumber = createTextField(180, 190);
        formPanel.add(tfnumber);
        
        // Name
        JLabel lblname = new JLabel("Name:");
        lblname.setBounds(20, 240, 150, 25);
        lblname.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblname.setForeground(new Color(60, 60, 60));
        formPanel.add(lblname);
        
        labelname = new JLabel();
        labelname.setBounds(180, 240, 200, 25);
        labelname.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelname.setForeground(new Color(30, 144, 255));
        formPanel.add(labelname);
        
        // Gender
        JLabel lblgender = new JLabel("Gender:");
        lblgender.setBounds(20, 290, 150, 25);
        lblgender.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblgender.setForeground(new Color(60, 60, 60));
        formPanel.add(lblgender);
        
        // Radio buttons container
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        genderPanel.setBounds(180, 285, 200, 35);
        genderPanel.setOpaque(false);
        
        rmale = createRadioButton("Male");
        rfemale = createRadioButton("Female");
        
        // Add to instance variable ButtonGroup
        bg.add(rmale);
        bg.add(rfemale);
        
        genderPanel.add(rmale);
        genderPanel.add(rfemale);
        formPanel.add(genderPanel);
        
        // Country
        JLabel lblcountry = new JLabel("Country:");
        lblcountry.setBounds(20, 330, 150, 25);
        lblcountry.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblcountry.setForeground(new Color(60, 60, 60));
        formPanel.add(lblcountry);
        
        tfcountry = createTextField(180, 330);
        formPanel.add(tfcountry);
        
        // Address
        JLabel lbladdress = new JLabel("Address:");
        lbladdress.setBounds(20, 380, 150, 25);
        lbladdress.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lbladdress.setForeground(new Color(60, 60, 60));
        formPanel.add(lbladdress);
        
        tfaddress = createTextField(180, 380);
        formPanel.add(tfaddress);
        
        // Email
        JLabel lblemail = new JLabel("Email:");
        lblemail.setBounds(20, 420, 150, 25);
        lblemail.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblemail.setForeground(new Color(60, 60, 60));
        formPanel.add(lblemail);
        
        tfemail = createTextField(180, 420);
        formPanel.add(tfemail);
        
        // Phone - MOVED UP to make space for buttons
        JLabel lblphone = new JLabel("Phone:");
        lblphone.setBounds(20, 460, 150, 25);
        lblphone.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblphone.setForeground(new Color(60, 60, 60));
        formPanel.add(lblphone);
        
        tfphone = createTextField(180, 460);
        formPanel.add(tfphone);
        
        // Button Panel - MOVED INSIDE form panel bounds (y=510 -> y=500)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setBounds(20, 500, 360, 50); 
        buttonPanel.setOpaque(false);
        formPanel.add(buttonPanel);
        
        // Back Button
        back = createStyledButton("← Back", new Color(149, 165, 166));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Add Button
        add = createStyledButton("Add Details", new Color(46, 204, 113));
        add.addActionListener(this);
        buttonPanel.add(add);
        
        // Image panel
        JPanel imagePanel = new JPanel();
        imagePanel.setLayout(null);
        imagePanel.setBounds(450, 30, 370, 600); // Match height with form panel
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        mainPanel.add(imagePanel);
        
        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/image.jpg"));
        Image i2 = i1.getImage().getScaledInstance(350, 350, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(10, 10, 350, 380);
        imagePanel.add(image);
        
        // Info text
        JLabel infoText = new JLabel("<html><div style='text-align: center;'><b>Why Add Your Details?</b><br><br>" +
            "• Faster booking process<br>" +
            "• Personalized recommendations<br>" +
            "• Secure information storage<br>" +
            "• Quick form filling<br>" +
            "• Better travel experience</div></html>");
        infoText.setBounds(10, 370, 350, 200);
        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoText.setForeground(new Color(80, 80, 80));
        infoText.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(infoText);
        
        // Load user data from database
        loadUserData(username);
    }
    
    private JTextField createTextField(int x, int y) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, 200, 35);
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
    
    private JRadioButton createRadioButton(String text) {
        JRadioButton radioButton = new JRadioButton(text);
        radioButton.setBackground(Color.WHITE);
        radioButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        radioButton.setForeground(new Color(60, 60, 60));
        radioButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        radioButton.setFocusPainted(false);
        return radioButton;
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
    
    private void loadUserData(String username) {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from account WHERE username = '"+username+"'");
            
            while(rs.next()){
                labelusername.setText(rs.getString("username"));
                labelname.setText(rs.getString("name"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error loading user data: " + e.getMessage(), "error");
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == add) {
            handleAddCustomer();
        } else {
            setVisible(false);
        }
    }
    
    private void handleAddCustomer() {
        String username = labelusername.getText();
        String id = (String) comboid.getSelectedItem();
        String number = tfnumber.getText();
        String name = labelname.getText();
        String gender = null;
        
        if (rmale.isSelected()) {
            gender = "Male";
        } else if (rfemale.isSelected()) {
            gender = "Female";
        } else {
            showMessage("Please select a gender", "error");
            return;
        }
        
        String country = tfcountry.getText();
        String address = tfaddress.getText();
        String phone = tfphone.getText();
        String email = tfemail.getText();
        
        // Validation
        if (number.isEmpty() || country.isEmpty() || address.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            showMessage("Please fill in all fields", "error");
            return;
        }
        
        if (!email.contains("@") || !email.contains(".")) {
            showMessage("Please enter a valid email address", "error");
            return;
        }
        
        try {
            Conn c = new Conn();
            String query = "insert into customer values('"+username+"', '"+id+"', '"+number+"',"
                 + "'"+name+"', '"+gender+"', '"+country+"', '"+address+"', '"+phone+"', '"+email+"')";
            c.s.executeUpdate(query);
            
            showMessage("Customer details added successfully! ✓", "success");
            
            // Clear form after successful submission
            tfnumber.setText("");
            tfcountry.setText("");
            tfaddress.setText("");
            tfphone.setText("");
            tfemail.setText("");
            bg.clearSelection(); // Now this will work
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error adding customer details: " + e.getMessage(), "error");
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
        } else {
            color = new Color(231, 76, 60, 230); // Red
            title = "Error";
            icon = "✗ ";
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
        okButton.setForeground(type.equals("success") ? new Color(46, 204, 113) : new Color(231, 76, 60));
        okButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        okButton.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        okButton.addActionListener(e -> dialog.dispose());
        
        // Auto-close success messages after 2 seconds
        if (type.equals("success")) {
            Timer timer = new Timer(2000, e -> dialog.dispose());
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
            new AddCustomer("");
        });
    }
}