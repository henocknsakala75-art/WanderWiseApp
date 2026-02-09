package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;
import java.sql.*;

public class ForgetPassword extends JFrame implements ActionListener {
    
    JTextField tfUsername, tfname, tfquestion, tfanswer, tfpassword;
    JButton search, retrieve, back;
    JPanel p1, p2;
    
   public ForgetPassword() {
        setSize(900, 437);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("WanderWise - Recover Password");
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
                g2d.fillOval(380, 80, 80, 80);
                g2d.fillOval(150, 220, 50, 50);
            }
        };
        p1.setBounds(0, 0, 500, 400);
        p1.setLayout(null);
        add(p1);
        
        // Title and subtitle
        JLabel title = new JLabel("Recover Your Password");
        title.setBounds(30, 20, 440, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        p1.add(title);
        
        JLabel subtitle = new JLabel("Follow the steps to reset your password");
        subtitle.setBounds(30, 55, 440, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subtitle.setForeground(new Color(240, 240, 240));
        p1.add(subtitle);
        
        // Step indicator
        JPanel stepPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        stepPanel.setBounds(30, 85, 440, 30);
        stepPanel.setOpaque(false);
        
        String[] steps = {"1. Enter Username", "2. Answer Question", "3. Get Password"};
        for (String step : steps) {
            JLabel stepLabel = new JLabel(step);
            stepLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            stepLabel.setForeground(Color.WHITE);
            stepLabel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
            ));
            stepPanel.add(stepLabel);
        }
        p1.add(stepPanel);
        
        // Username
        JLabel lblUsername = createLabel("Username:", 130);
        p1.add(lblUsername);
        
        tfUsername = createTextField(130, 130, 220);
        p1.add(tfUsername);
        
        search = createStyledButton("Search", new Color(52, 152, 219));
        search.setBounds(360, 130, 100, 35);
        search.addActionListener(this);
        p1.add(search);
        
        // Name
        JLabel lblname = createLabel("Name:", 175);
        p1.add(lblname);
        
        tfname = createTextField(130, 175, 220);
        tfname.setEditable(false); // Read-only
        tfname.setBackground(new Color(240, 240, 240));
        p1.add(tfname);
        
        // Security question
        JLabel lblquestion = createLabel("Security Question:", 220);
        p1.add(lblquestion);
        
        tfquestion = createTextField(130, 220, 220);
        tfquestion.setEditable(false); // Read-only
        tfquestion.setBackground(new Color(240, 240, 240));
        p1.add(tfquestion);
        
        // Answer
        JLabel lblanswer = createLabel("Your Answer:", 265);
        p1.add(lblanswer);
        
        tfanswer = createTextField(130, 265, 220);
        p1.add(tfanswer);
        
        retrieve = createStyledButton("Retrieve", new Color(46, 204, 113));
        retrieve.setBounds(360, 265, 100, 35);
        retrieve.addActionListener(this);
        p1.add(retrieve);
        
        // Password
        JLabel lblpassword = createLabel("Your Password:", 310);
        p1.add(lblpassword);
        
        tfpassword = createTextField(130, 310, 220);
        tfpassword.setEditable(false); // Read-only
        tfpassword.setBackground(new Color(240, 240, 240));
        p1.add(tfpassword);
        
        // Back Button
        back = createStyledButton("Back to Login", new Color(149, 165, 166));
        back.setBounds(160, 355, 140, 35);
        back.addActionListener(this);
        p1.add(back);
        
        // Right panel for image and instructions
        p2 = new JPanel();
        p2.setLayout(null);
        p2.setBounds(500, 0, 400, 400);
        p2.setBackground(new Color(248, 248, 250));
        add(p2);
        
        // Add decorative border to right panel
        p2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 1, 0, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Forgot password image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/forgotpassword.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(100, 30, 200, 200);
        p2.add(image);
        
        // Instructions panel
        JPanel instructionPanel = new JPanel();
        instructionPanel.setLayout(new BoxLayout(instructionPanel, BoxLayout.Y_AXIS));
        instructionPanel.setBounds(20, 230, 360, 150);
        instructionPanel.setBackground(new Color(255, 255, 255, 200));
        instructionPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel instructionTitle = new JLabel("Password Recovery Guide");
        instructionTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        instructionTitle.setForeground(new Color(30, 144, 255));
        instructionTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        instructionPanel.add(instructionTitle);
        
        instructionPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        String[] instructions = {
            "1. Enter your username and click 'Search'",
            "2. Verify your security question",
            "3. Enter the correct answer",
            "4. Click 'Retrieve' to get your password",
            "5. Use the password to login"
        };
        
        for (String instruction : instructions) {
            JLabel instr = new JLabel(instruction);
            instr.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            instr.setForeground(new Color(80, 80, 80));
            instr.setAlignmentX(Component.LEFT_ALIGNMENT);
            instructionPanel.add(instr);
            instructionPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        p2.add(instructionPanel);
        
        // Security note
        JLabel securityNote = new JLabel("Your security information is protected");
        securityNote.setBounds(120, 380, 250, 20);
        securityNote.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        securityNote.setForeground(new Color(150, 150, 150));
        p2.add(securityNote);
    }
    
    private JLabel createLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(30, y, 100, 30);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(Color.WHITE);
        return label;
    }
    
    private JTextField createTextField(int x, int y, int width) {
        JTextField textField = new JTextField();
        textField.setBounds(x, y, width, 35);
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
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.1f), 2),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
                    BorderFactory.createEmptyBorder(10, 15, 10, 15)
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
        if (ae.getSource() == search) {
            handleSearch();
        } else if (ae.getSource() == retrieve) {
            handleRetrieve();
        } else if (ae.getSource() == back) {
            handleBack();
        }
    }
    
    private void handleSearch() {
        String username = tfUsername.getText().trim();
        
        if (username.isEmpty()) {
            showMessage("Please enter a username!", "error");
            tfUsername.requestFocus();
            return;
        }
        
        // INSTANT search - no delay
        try {
            String query = "select * from account where username = '" + username + "'";
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(query);
            
            if (rs.next()) {
                String name = rs.getString("name");
                String question = rs.getString("security");
                tfname.setText(name);
                tfquestion.setText(question);
                tfanswer.requestFocus();
                showMessage("Account found! Please answer your security question.", "success");
            } else {
                showMessage("Username not found. Please check and try again.", "error");
                tfname.setText("");
                tfquestion.setText("");
                tfpassword.setText("");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("An error occurred during search: " + e.getMessage(), "error");
        }
    }
    
    private void handleRetrieve() {
        String answer = tfanswer.getText().trim();
        String username = tfUsername.getText().trim();
        
        if (answer.isEmpty()) {
            showMessage("Please enter your security answer!", "error");
            tfanswer.requestFocus();
            return;
        }
        
        if (username.isEmpty()) {
            showMessage("Please search for your account first!", "error");
            tfUsername.requestFocus();
            return;
        }
        
        // INSTANT retrieve - no delay
        try {
            String query = "select * from account where answer = '" + answer + 
                           "' AND username = '" + username + "'";
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery(query);
            
            if (rs.next()) {
                String password = rs.getString("password");
                tfpassword.setText(password);
                showMessage("Password retrieved successfully! Please login with this password.", "success");
            } else {
                showMessage("Incorrect answer! Please try again.", "error");
                tfpassword.setText("");
            }
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("An error occurred: " + e.getMessage(), "error");
        }
    }
    
    private void handleBack() {
        setVisible(false);
        new Login();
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
        
        // Focus OK button for keyboard navigation
        okButton.requestFocus();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ForgetPassword();
        });
    }
}