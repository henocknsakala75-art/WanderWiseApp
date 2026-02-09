package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import javax.swing.border.*;

public class ViewCustomer extends JFrame implements ActionListener {
    JButton back;
    
   public ViewCustomer(String username) {
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("View Customer Details - WanderWise");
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
        mainPanel.setBounds(0, 0, 900, 650);
        setContentPane(mainPanel);
        
        // Title panel
        JPanel titlePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                
                // Create gradient for header
                Color color1 = new Color(30, 144, 255);  // Dodger Blue
                Color color2 = new Color(0, 0, 139);     // Dark Blue
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), 0, color2);
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        titlePanel.setLayout(null);
        titlePanel.setBounds(0, 0, 900, 80);
        mainPanel.add(titlePanel);
        
        // Title
        JLabel title = new JLabel("CUSTOMER PROFILE");
        title.setBounds(30, 15, 400, 50);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        
        // Subtitle
        JLabel subtitle = new JLabel("View your personal information");
        subtitle.setBounds(30, 45, 400, 30);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitle.setForeground(new Color(200, 200, 255));
        titlePanel.add(subtitle);
        
        // Main content container
        JPanel contentPanel = new JPanel() {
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
        contentPanel.setLayout(null);
        contentPanel.setBounds(30, 100, 840, 400);
        mainPanel.add(contentPanel);
        
        // Left column
        JPanel leftColumn = new JPanel();
        leftColumn.setLayout(null);
        leftColumn.setBounds(30, 30, 380, 340);
        leftColumn.setOpaque(false);
        contentPanel.add(leftColumn);
        
        // Right column
        JPanel rightColumn = new JPanel();
        rightColumn.setLayout(null);
        rightColumn.setBounds(430, 30, 380, 340);
        rightColumn.setOpaque(false);
        contentPanel.add(rightColumn);
        
        // Left column labels and values
        JLabel lblusername = createSectionLabel("Username:", 10);
        leftColumn.add(lblusername);
        
        JLabel labelusername = createValueLabel("", 10);
        leftColumn.add(labelusername);
        
        JLabel lblid = createSectionLabel("ID Type:", 60);
        leftColumn.add(lblid);
        
        JLabel labelid = createValueLabel("", 60);
        leftColumn.add(labelid);
        
        JLabel lblnumber = createSectionLabel("ID Number:", 110);
        leftColumn.add(lblnumber);
        
        JLabel labelnumber = createValueLabel("", 110);
        leftColumn.add(labelnumber);
        
        JLabel lblname = createSectionLabel("Name:", 160);
        leftColumn.add(lblname);
        
        JLabel labelname = createValueLabel("", 160);
        leftColumn.add(labelname);
        
        JLabel lblgender = createSectionLabel("Gender:", 210);
        leftColumn.add(lblgender);
        
        JLabel labelgender = createValueLabel("", 210);
        leftColumn.add(labelgender);
        
        // Right column labels and values
        JLabel lblcountry = createSectionLabel("Country:", 10);
        rightColumn.add(lblcountry);
        
        JLabel labelcountry = createValueLabel("", 10);
        rightColumn.add(labelcountry);
        
        JLabel lbladdress = createSectionLabel("Address:", 60);
        rightColumn.add(lbladdress);
        
        JLabel labeladdress = createValueLabel("", 60);
        rightColumn.add(labeladdress);
        
        JLabel lblphone = createSectionLabel("Phone:", 110);
        rightColumn.add(lblphone);
        
        JLabel labelphone = createValueLabel("", 110);
        rightColumn.add(labelphone);
        
        JLabel lblemail = createSectionLabel("Email:", 160);
        rightColumn.add(lblemail);
        
        JLabel labelemail = createValueLabel("", 160);
        rightColumn.add(labelemail);
        
        // Separator between columns
        JSeparator verticalSeparator = new JSeparator(SwingConstants.VERTICAL);
        verticalSeparator.setBounds(415, 30, 1, 340);
        verticalSeparator.setBackground(new Color(230, 230, 230));
        contentPanel.add(verticalSeparator);
        
        // Horizontal separator
        JSeparator horizontalSeparator = new JSeparator(SwingConstants.HORIZONTAL);
        horizontalSeparator.setBounds(30, 380, 780, 1);
        horizontalSeparator.setBackground(new Color(230, 230, 230));
        contentPanel.add(horizontalSeparator);
        
        // Back Button
        back = createStyledButton("← Back to Dashboard", new Color(149, 165, 166));
        back.setBounds(350, 520, 210, 45);
        back.addActionListener(this);
        mainPanel.add(back);
        
        // Load customer data
        loadCustomerData(username, labelusername, labelid, labelnumber, labelname, 
                        labelgender, labelcountry, labeladdress, labelphone, labelemail);
    }
    
    private JLabel createSectionLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(20, y, 150, 40);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }
    
    private JLabel createValueLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(180, y, 180, 40);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(new Color(30, 144, 255));
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(0, 0, 5, 0)
        ));
        return label;
    }
    
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
            BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.1f), 2),
                    BorderFactory.createEmptyBorder(12, 30, 12, 30)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
                    BorderFactory.createEmptyBorder(12, 30, 12, 30)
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
    
    private void loadCustomerData(String username, JLabel labelusername, JLabel labelid, 
                                 JLabel labelnumber, JLabel labelname, JLabel labelgender,
                                 JLabel labelcountry, JLabel labeladdress, JLabel labelphone,
                                 JLabel labelemail) {
        try {
            Conn conn = new Conn();
            String query = "select * from customer WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelname.setText(rs.getString("name"));
                labelnumber.setText(rs.getString("number"));
                labelgender.setText(rs.getString("gender"));
                labelcountry.setText(rs.getString("country"));
                labeladdress.setText(rs.getString("address"));
                labelphone.setText(rs.getString("phone"));
                labelemail.setText(rs.getString("email"));
            } else {
                showMessage("No customer data found for this user.", "info");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error loading customer data!", "error");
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
        okButton.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.add(okButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ViewCustomer("");
        });
    }
}