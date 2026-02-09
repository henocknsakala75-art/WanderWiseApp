package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class Payment extends JFrame implements ActionListener {
    
    JButton pay, back;
    JTextField cardNumberField, expiryField, cvvField;
    
    public Payment() {
        setSize(900, 700);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Secure Payment - WanderWise");
        this.setResizable(false);
        
        // Apply modern design
        applyModernDesign();
        
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
    
    private void applyModernDesign() {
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
                
                // Add payment pattern in background
                g2d.setColor(new Color(100, 149, 237, 10));
                for (int i = 0; i < 20; i++) {
                    int x = (int)(Math.random() * getWidth());
                    int y = (int)(Math.random() * getHeight());
                    g2d.fillOval(x, y, 30, 30);
                }
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 0, 900, 600);
        setContentPane(mainPanel);
        
        // Payment form panel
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
        formPanel.setBounds(250, 50, 400, 500);
        mainPanel.add(formPanel);
        
        // Title
        JLabel title = new JLabel("Secure Payment");
        title.setBounds(30, 50, 340, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(30, 144, 255));
        formPanel.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("Complete your payment securely");
        subtitle.setBounds(30, 90, 340, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(100, 100, 100));
        formPanel.add(subtitle);
        
        // Payment methods icons
        JPanel paymentMethods = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        paymentMethods.setBounds(30, 100, 350, 20);
        paymentMethods.setOpaque(false);
               
        // Separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        separator.setBounds(30, 145, 340, 1);
        separator.setBackground(new Color(230, 230, 230));
        formPanel.add(separator);
        
        // Card Number Field
        JLabel cardNumberLabel = new JLabel("Card Number");
        cardNumberLabel.setBounds(30, 160, 150, 25);
        cardNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cardNumberLabel.setForeground(new Color(60, 60, 60));
        formPanel.add(cardNumberLabel);
        
        cardNumberField = createTextField("1234 5678 9012 3456", 190);
        formPanel.add(cardNumberField);
        
        // Expiry Date Field
        JLabel expiryLabel = new JLabel("Expiry (MM/YY)");
        expiryLabel.setBounds(30, 240, 150, 25);
        expiryLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        expiryLabel.setForeground(new Color(60, 60, 60));
        formPanel.add(expiryLabel);
        
        expiryField = createTextField("12/25", 270);
        formPanel.add(expiryField);
        
        // CVV Field
        JLabel cvvLabel = new JLabel("CVV");
        cvvLabel.setBounds(30, 320, 150, 25);
        cvvLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        cvvLabel.setForeground(new Color(60, 60, 60));
        formPanel.add(cvvLabel);
        
        cvvField = createTextField("123", 350);
        formPanel.add(cvvField);
        
        
        // Security note
        JLabel securityNote = new JLabel("CVV is the 3-digit code on the back of your card");
        securityNote.setBounds(30, 390, 340, 20);
        securityNote.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        securityNote.setForeground(new Color(0, 128, 0));
        formPanel.add(securityNote);
   
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        buttonPanel.setBounds(30, 425, 330, 50);
        buttonPanel.setOpaque(false);
        formPanel.add(buttonPanel);
        
        // Back Button
        back = createStyledButton(" ← Back", new Color(149, 165, 166));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Pay Button
        pay = createStyledButton("Pay Now", new Color(46, 204, 113));
        pay.addActionListener(this);
        buttonPanel.add(pay);
        
        // Security info panel at bottom
        JPanel securityPanel = new JPanel();
        securityPanel.setLayout(null);
        securityPanel.setBounds(250, 460, 400, 80);
        securityPanel.setBackground(new Color(255, 255, 255, 200));
        securityPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        ));
        mainPanel.add(securityPanel);
             
    }
    
    private JTextField createTextField(String placeholder, int y) {
        JTextField textField = new JTextField(placeholder);
        textField.setBounds(30, y, 340, 40);
        textField.setBackground(new Color(248, 248, 248));
        textField.setForeground(new Color(40, 40, 40));
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        textField.setCaretColor(new Color(30, 144, 255));
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        return textField;
    }
    
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
            BorderFactory.createEmptyBorder(12, 25, 12, 25)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.1f), 2),
                    BorderFactory.createEmptyBorder(12, 25, 12, 25)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
                    BorderFactory.createEmptyBorder(12, 25, 12, 25)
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
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == pay) {
            handlePayment();
        } else {
            setVisible(false);
        }
    }

    private void handlePayment() {
        String cardNumber = cardNumberField.getText().replaceAll("\\s+", "");
        String expiryDate = expiryField.getText();
        String cvv = cvvField.getText();

        // Simple validation
        if (cardNumber.isEmpty() || expiryDate.isEmpty() || cvv.isEmpty()) {
            showMessage("Please fill out all fields.", "error");
            return;
        }
        
        // Validate card number format
        if (!cardNumber.matches("\\d{13,19}")) {
            showMessage("Card number should be 13-19 digits.", "error");
            return;
        }
        
        // Validate expiry date format
        if (!expiryDate.matches("(0[1-9]|1[0-2])/[0-9]{2}")) {
            showMessage("Use MM/YY format (e.g., 12/25)", "error");
            return;
        }
        
        // Validate CVV
        if (!cvv.matches("\\d{3,4}")) {
            showMessage("CVV should be 3 or 4 digits.", "error");
            return;
        }

        // Simulate payment processing
        boolean paymentSuccess = processPayment(cardNumber, expiryDate, cvv);

        if (paymentSuccess) {
            showMessage("Payment Successful! ✓", "success");
        } else {
            showMessage("Payment Failed! Please check your details.", "error");
        }
    }

    private boolean processPayment(String cardNumber, String expiryDate, String cvv) {
        // Simple check for Visa/MasterCard
        return cardNumber.startsWith("4") || cardNumber.startsWith("5"); 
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
            new Payment();
        });
    }
}