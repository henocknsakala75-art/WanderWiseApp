package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JButton login, signup, password;
    JTextField tfusername, tfpassword;
    JPanel p1, p2;
    JLabel lblusername, lblpassword;
    
   public Login() {
        setSize(900, 400);
        setLocation(350, 200);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("WanderWise - Login");
        this.setResizable(false);
        
        // Apply modern gradient design
        applyModernGradientDesign();
        
        setVisible(true);
    }
    
    private void applyModernGradientDesign() {
        // Main window background
        getContentPane().setBackground(Color.WHITE);
        
        // Left panel with gradient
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
                g2d.fillOval(50, 50, 80, 80);
                g2d.fillOval(250, 150, 120, 120);
                g2d.fillOval(100, 250, 60, 60);
            }
        };
        p1.setBounds(0, 0, 400, 400);
        p1.setLayout(null);
        add(p1);
        
        // Logo/Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/login5.png"));
        Image i2 = i1.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(110, 100, 180, 180);
        p1.add(image);
        
        // Add travel quote
        JLabel quote = new JLabel("<html><div style='text-align: center;'>Adventure Awaits<br><span style='font-size: 12px;'>Begin your journey here</span></div></html>");
        quote.setBounds(80, 280, 240, 50);
        quote.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        quote.setForeground(Color.WHITE);
        quote.setHorizontalAlignment(SwingConstants.CENTER);
        p1.add(quote);
        
        // Right panel for form
        p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(400, 30, 450, 300);
        p2.setBackground(Color.WHITE);
        add(p2);
        
        // Title
        JLabel title = new JLabel("Welcome Back");
        title.setBounds(60, 0, 300, 60);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(30, 144, 255));
        p2.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Sign in to your WanderWise account");
        subtitle.setBounds(60, 35, 300, 30);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(100, 100, 100));
        p2.add(subtitle);
        
        // Username
        lblusername = new JLabel("Username");
        lblusername.setBounds(60, 70, 100, 25);
        lblusername.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblusername.setForeground(new Color(60, 60, 60));
        p2.add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(60, 95, 300, 40);
        tfusername.setBackground(new Color(248, 248, 248));
        tfusername.setForeground(new Color(40, 40, 40));
        tfusername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfusername.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        tfusername.setCaretColor(new Color(30, 144, 255));
        p2.add(tfusername);
        
        // Password
        lblpassword = new JLabel("Password");
        lblpassword.setBounds(60, 145, 100, 25);
        lblpassword.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblpassword.setForeground(new Color(60, 60, 60));
        p2.add(lblpassword);
        
        tfpassword = new JTextField();
        tfpassword.setBounds(60, 170, 300, 40);
        tfpassword.setBackground(new Color(248, 248, 248));
        tfpassword.setForeground(new Color(40, 40, 40));
        tfpassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tfpassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        tfpassword.setCaretColor(new Color(30, 144, 255));
        p2.add(tfpassword);
        
        // Buttons Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBounds(60, 220, 300, 40);
        buttonPanel.setOpaque(false);
        p2.add(buttonPanel);
        
        // Login Button
        login = createStyledButton("Login");
        login.addActionListener(this);
        buttonPanel.add(login);
        
        // Signup Button
        signup = createStyledButton("Signup");
        signup.addActionListener(this);
        buttonPanel.add(signup);
        
        // Forgot Password Button (separate line)
        password = new JButton("Forgot Password?");
        password.setBounds(60, 270, 300, 35);
        password.setBackground(Color.WHITE);
        password.setForeground(new Color(100, 149, 237));
        password.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        password.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        password.setCursor(new Cursor(Cursor.HAND_CURSOR));
        password.setFocusPainted(false);
        password.addActionListener(this);
        
        // Add hover effect to Forgot Password
        password.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                password.setForeground(new Color(30, 144, 255));
                password.setFont(new Font("Segoe UI", Font.BOLD, 13));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                password.setForeground(new Color(100, 149, 237));
                password.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            }
        });
        
        p2.add(password);
        
        // Add a subtle divider
        JSeparator divider = new JSeparator(SwingConstants.HORIZONTAL);
        divider.setBounds(60, 310, 300, 1);
        divider.setBackground(new Color(230, 230, 230));
        p2.add(divider);
        
        // Add footer text
        JLabel footer = new JLabel("© 2024 WanderWise Travel Agency. All rights reserved.");
        footer.setBounds(60, 320, 300, 20);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        footer.setForeground(new Color(150, 150, 150));
        p2.add(footer);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(50, 110, 160), 1),
            BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));
        
        // Add shadow effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(30, 144, 255));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(20, 124, 235), 2),
                    BorderFactory.createEmptyBorder(12, 30, 12, 30)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(70, 130, 180));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(50, 110, 160), 1),
                    BorderFactory.createEmptyBorder(12, 30, 12, 30)
                ));
            }
            
            @Override
            public void mousePressed(MouseEvent e) {
                button.setBackground(new Color(20, 124, 235));
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                button.setBackground(new Color(30, 144, 255));
            }
        });
        
        return button;
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            handleLogin();
        } else if (ae.getSource() == signup) {
            setVisible(false);
            new Signup();
        } else {
            setVisible(false);
            new ForgetPassword();
        }
    }
    
    private void handleLogin() {
        try {
            String username = tfusername.getText();
            String pass = tfpassword.getText();
            
            // Validate input
            if (username.isEmpty() || pass.isEmpty()) {
                showMessage("Please enter both username and password", "error");
                return;
            }
            
            String query = "select * from account WHERE username ='"+username+"'"
                + "AND password = '"+pass+"'";
            
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(query);
            
            if (rs.next()) {
                // Show loading/success message
                showMessage("Login successful! Welcome back, " + username, "success");
                
                // Close login window after a delay
                Timer timer = new Timer(1000, e -> {
                    setVisible(false);
                    new Loading(username);
                });
                timer.setRepeats(false);
                timer.start();
                
            } else {
                showMessage("Incorrect username or password", "error");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("An error occurred. Please try again.", "error");
        }
    }
    
    private void showMessage(String message, String type) {
        Color color;
        String title;
        
        if (type.equals("success")) {
            color = new Color(144, 238, 144, 230); // Light green
            title = "Success";
        } else {
            color = new Color(255, 182, 193, 230); // Light pink
            title = "Error";
        }
        
        JDialog dialog = new JDialog(this, title, true);
        dialog.setSize(350, 150);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(color);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel messageLabel = new JLabel(message);
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(messageLabel, BorderLayout.CENTER);
        
        JButton okButton = new JButton("OK");
        okButton.setBackground(new Color(70, 130, 180));
        okButton.setForeground(Color.WHITE);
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
    
    public static void main(String[] args) {
        // Use SwingUtilities for thread safety
        SwingUtilities.invokeLater(() -> {
            new Login();
        });
    }
}