package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.sql.*;

public class Signup extends JFrame implements ActionListener {

    JButton create, back;
    JTextField tfname, tfUsername, tfpassword, tfanswer;
    Choice security;
    JPanel p1, p2;
    
    public Signup() {
        setSize(900, 400);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("WanderWise - Create Account");
        this.setResizable(false);
        
        // Apply modern gradient design
        applyModernGradientDesign();
        
        setVisible(true);
    }
    
    private void applyModernGradientDesign() {
        // Main window background
        getContentPane().setBackground(Color.WHITE);
        
        // Left panel with gradient and form
        p1 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Create gradient from light blue to deeper blue
                Color color1 = new Color(135, 206, 250);  // Light Sky Blue
                Color color2 = new Color(30, 144, 255);   // Dodger Blue
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), getHeight(), color2);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Add some decorative circles
                g2d.setColor(new Color(255, 255, 255, 30));
                g2d.fillOval(30, 30, 60, 60);
                g2d.fillOval(350, 100, 80, 80);
                g2d.fillOval(150, 250, 50, 50);
            }
        };
        p1.setBounds(0, 0, 500, 400);
        p1.setLayout(null);
        add(p1);
        
        // Form title
        JLabel title = new JLabel("Create Your Account");
        title.setBounds(50, 20, 400, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        p1.add(title);
        
        JLabel subtitle = new JLabel("Join WanderWise and start your journey");
        subtitle.setBounds(50, 55, 400, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(240, 240, 240));
        p1.add(subtitle);
        
        // Username
        JLabel lblUsername = createLabel("Username", 90);
        p1.add(lblUsername);
        
        tfUsername = createTextField(190, 90);
        p1.add(tfUsername);
        
        // Name
        JLabel lblname = createLabel("Full Name", 130);
        p1.add(lblname);
        
        tfname = createTextField(190, 130);
        p1.add(tfname);
        
        // Password
        JLabel lblpassword = createLabel("Password", 170);
        p1.add(lblpassword);
        
        tfpassword = createTextField(190, 170);
        p1.add(tfpassword);
        
        // Security questions
        JLabel lblsecurity = createLabel("Security Question", 210);
        p1.add(lblsecurity);
        
        security = new Choice();
        security.add("Your favorite animal");
        security.add("Your favorite color"); 
        security.add("Your dream city");
        security.add("Your lucky number");
        security.setBounds(190, 210, 180, 30);
        security.setBackground(new Color(248, 248, 248));
        security.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p1.add(security);
        
        // Custom Choice styling
        security.addItemListener(e -> {
            // Force repaint for better appearance
            security.repaint();
        });
        
        // Answer
        JLabel lblanswer = createLabel("Answer", 250);
        p1.add(lblanswer);
        
        tfanswer = createTextField(190, 250);
        p1.add(tfanswer);
        
        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setBounds(50, 300, 320, 50);
        buttonPanel.setOpaque(false);
        p1.add(buttonPanel);
        
        // Create Button
        create = createStyledButton("Create Account", new Color(46, 204, 113));
        create.addActionListener(this);
        buttonPanel.add(create);
        
        // Back Button
        back = createStyledButton("Back", new Color(52, 152, 219));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Right panel for image
        p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(500, 0, 400, 400);
        p2.setBackground(new Color(248, 248, 250));
        add(p2);
        
        // Add decorative border to right panel
        p2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(40, 40, 40, 40)
        ));
        
        // Signup image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/signup.png"));
        Image i2 = i1.getImage().getScaledInstance(250, 250, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 50, 250, 250);
        p2.add(image);
        
        // Privacy note
        JLabel privacyNote = new JLabel("<html><div style='text-align: center;'>Your information is protected<br>with industry-standard security</div></html>");
        privacyNote.setBounds(30, 320, 300, 40);
        privacyNote.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        privacyNote.setForeground(new Color(150, 150, 150));
        privacyNote.setHorizontalAlignment(SwingConstants.CENTER);
        p2.add(privacyNote);
    }
    
    private JLabel createLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(50, y, 120, 25);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(Color.WHITE);
        return label;
    }
    
    private JTextField createTextField(int x, int y) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, 180, 35);
        textField.setBackground(new Color(255, 255, 255, 230));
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
        
        // Add shadow effect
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
            
            @Override
            public void mousePressed(MouseEvent e) {
                button.setBackground(darkenColor(baseColor, 0.1f));
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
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
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == create) {
            handleAccountCreation();
        } else if (ae.getSource() == back) {
            handleBack();
        }
    }
    
    private void handleAccountCreation() {
        String username = tfUsername.getText().trim();
        String name = tfname.getText().trim();
        String password = tfpassword.getText().trim();
        String question = security.getSelectedItem();
        String answer = tfanswer.getText().trim();
        
        // VALIDATION
        if (username.isEmpty()) {
            showMessage("Please enter your Username!", "error");
            return;
        }
        
        if (isAllNumbers(username)) {
            showMessage("Username cannot contain only numbers!", "error");
            return;
        }
        
        if (name.isEmpty()) {
            showMessage("Please enter your Name!", "error");
            return;
        }
        
        if (isAllNumbers(name)) {
            showMessage("Name cannot contain only numbers!", "error");
            return;
        }
        
        if (password.isEmpty()) {
            showMessage("Please enter your Password!", "error");
            return;
        }
        
        if (password.length() < 5) {
            showMessage("Password must be at least 5 characters!", "error");
            return;
        }
        
        if (answer.isEmpty()) {
            showMessage("Please enter your Security answer!", "error");
            return;
        }
        
           
        // Process in background
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                try {
                    // Simulate processing delay
                    Thread.sleep(1000);
                    
                    String query = "insert into account values('"+username+"', '"+name+"', '"+password+"',"
                         + "'"+question+"', '"+answer+"')";
                    Conn c = new Conn();
                    c.s.executeUpdate(query);
                    return true;
                } catch (Exception e) {
                    e.printStackTrace();
                    return false;
                }
            }
            
            @Override
            protected void done() {
              try {
                    if (get()) {
                        showMessage("Account Created Successfully! Welcome to WanderWise.", "success");
                        // Delay before switching to login
                        Timer timer = new Timer(1500, e -> {
                            setVisible(false);
                            new Login();
                        });
                        timer.setRepeats(false);
                        timer.start();
                    } else {
                        showMessage("Error during account creation. Username might already exist.", "error");
                    }
                } catch (Exception e) {
                    showMessage("An unexpected error occurred.", "error");
                }
            }
        };
        
        worker.execute();
    }
    
    private void handleBack() {
        // Add fade out effect
        Timer timer = new Timer(50, new ActionListener() {
            float opacity = 1.0f;
            
            @Override
            public void actionPerformed(ActionEvent e) {
                opacity -= 0.1f;
                if (opacity <= 0) {
                    ((Timer)e.getSource()).stop();
                    setVisible(false);
                    new Login();
                } else {
                    // Note: This requires Java 7+ for setOpacity
                    if (opacity <= 0.5f) {
                        ((Timer)e.getSource()).stop();
                        setVisible(false);
                        new Login();
                    }
                }
            }
        });
        timer.start();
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
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    // Helper method to check if a string contains only numbers
    private boolean isAllNumbers(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        
        str = str.trim();
        
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Signup();
        });
    }
}