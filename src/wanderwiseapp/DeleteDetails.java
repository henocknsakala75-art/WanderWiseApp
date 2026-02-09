package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.*;
import javax.swing.border.*;

public class DeleteDetails extends JFrame implements ActionListener {
    JButton delete, back;
    String username;
    
  public DeleteDetails(String username) {
        this.username = username;
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(null);
        setTitle("Delete Account - WanderWise");
        this.setResizable(false);
        
        // Apply modern design
        applyModernDesign();
        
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
            }
        };
        mainPanel.setLayout(null);
        mainPanel.setBounds(0, 0, 900, 650);
        setContentPane(mainPanel);
        
        // Warning panel (red warning background)
        JPanel warningPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Create warning gradient
                Color color1 = new Color(255, 240, 240);  // Light red
                Color color2 = new Color(255, 230, 230);  // Lighter red
                GradientPaint gradient = new GradientPaint(0, 0, color1, getWidth(), 0, color2);
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Add red border
                g2d.setColor(new Color(231, 76, 60, 100));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);
            }
        };
        warningPanel.setLayout(null);
        warningPanel.setBounds(30, 20, 840, 90);
        mainPanel.add(warningPanel);
               
        JLabel warningTitle = new JLabel("ACCOUNT DELETION WARNING");
        warningTitle.setBounds(80, 15, 400, 30);
        warningTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        warningTitle.setForeground(new Color(192, 57, 43));
        warningPanel.add(warningTitle);
        
        JLabel warningText = new JLabel("This action is permanent and cannot be undone. All your data will be permanently deleted.");
        warningText.setBounds(80, 45, 700, 25);
        warningText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        warningText.setForeground(new Color(192, 57, 43));
        warningPanel.add(warningText);
        
        // Content panel (white background)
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
        contentPanel.setBounds(30, 130, 840, 380);
        mainPanel.add(contentPanel);
        
        // Left column - Customer Details
        JPanel detailsPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(Color.WHITE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Add border
                g2d.setColor(new Color(230, 230, 230));
                g2d.setStroke(new BasicStroke(1));
                g2d.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
            }
        };
        detailsPanel.setLayout(null);
        detailsPanel.setBounds(20, 20, 400, 340);
        contentPanel.add(detailsPanel);
        
        // Right column - Deletion Info
        JPanel deletionInfoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(255, 245, 245));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                
                // Add red border
                g2d.setColor(new Color(231, 76, 60, 50));
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 15, 15);
            }
        };
        deletionInfoPanel.setLayout(null);
        deletionInfoPanel.setBounds(440, 20, 380, 340);
        contentPanel.add(deletionInfoPanel);
        
        // Details panel title
        JLabel detailsTitle = new JLabel("Your Current Details");
        detailsTitle.setBounds(20, 20, 360, 30);
        detailsTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        detailsTitle.setForeground(new Color(30, 144, 255));
        detailsPanel.add(detailsTitle);
        
        // Create customer detail labels and values
        int yPos = 70;
        JLabel lblusername = createDetailLabel("Username:", yPos);
        detailsPanel.add(lblusername);
        
        JLabel labelusername = createDetailValue("", yPos);
        detailsPanel.add(labelusername);
        
        yPos += 40;
        JLabel lblid = createDetailLabel("ID Type:", yPos);
        detailsPanel.add(lblid);
        
        JLabel labelid = createDetailValue("", yPos);
        detailsPanel.add(labelid);
        
        yPos += 40;
        JLabel lblnumber = createDetailLabel("ID Number:", yPos);
        detailsPanel.add(lblnumber);
        
        JLabel labelnumber = createDetailValue("", yPos);
        detailsPanel.add(labelnumber);
        
        yPos += 40;
        JLabel lblname = createDetailLabel("Name:", yPos);
        detailsPanel.add(lblname);
        
        JLabel labelname = createDetailValue("", yPos);
        detailsPanel.add(labelname);
        
        yPos += 40;
        JLabel lblgender = createDetailLabel("Gender:", yPos);
        detailsPanel.add(lblgender);
        
        JLabel labelgender = createDetailValue("", yPos);
        detailsPanel.add(labelgender);
        
        // Deletion Info Panel content
        JLabel deletionTitle = new JLabel("What Will Be Deleted");
        deletionTitle.setBounds(20, 20, 340, 30);
        deletionTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        deletionTitle.setForeground(new Color(192, 57, 43));
        deletionInfoPanel.add(deletionTitle);
             
        // Deletion list
        JPanel deletionListPanel = new JPanel();
        deletionListPanel.setLayout(new BoxLayout(deletionListPanel, BoxLayout.Y_AXIS));
        deletionListPanel.setBounds(20, 100, 340, 190);
        deletionListPanel.setOpaque(false);
        
        String[] deletionItems = {
            "• Your account login credentials",
            "• All personal information",
            "• Travel package bookings",
            "• Hotel reservations",
            "• Payment history",
            "• Customer support tickets",
            "• Travel preferences",
            "• Booking history"
        };
        
        for (String item : deletionItems) {
            JLabel itemLabel = new JLabel(item);
            itemLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            itemLabel.setForeground(new Color(120, 60, 60));
            itemLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            itemLabel.setBorder(BorderFactory.createEmptyBorder(2, 10, 2, 10));
            deletionListPanel.add(itemLabel);
        }
        
        deletionInfoPanel.add(deletionListPanel);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 0));
        buttonPanel.setBounds(30, 530, 840, 80);
        buttonPanel.setOpaque(false);
        mainPanel.add(buttonPanel);
        
        // Back Button
        back = createStyledButton("← Back to Safety", new Color(149, 165, 166));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Delete Button (red for danger)
        delete = createStyledButton("Permanently Delete Account", new Color(231, 76, 60));
        delete.addActionListener(this);
        buttonPanel.add(delete);
        
        // Load customer data
        loadCustomerData(labelusername, labelid, labelnumber, labelname, labelgender);
    }
    
    private JLabel createDetailLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(20, y, 150, 30);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }
    
    private JLabel createDetailValue(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(180, y, 200, 30);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        label.setForeground(new Color(30, 144, 255));
        label.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(0, 5, 5, 0)
        ));
        return label;
    }
    
    private JButton createStyledButton(String text, Color baseColor) {
        JButton button = new JButton(text);
        button.setBackground(baseColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        // Add rounded corners effect
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
            BorderFactory.createEmptyBorder(15, 40, 15, 40)
        ));
        
        // Add hover effect
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(baseColor, 0.1f));
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.1f), 2),
                    BorderFactory.createEmptyBorder(15, 40, 15, 40)
                ));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(baseColor);
                button.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(darkenColor(baseColor, 0.2f), 1),
                    BorderFactory.createEmptyBorder(15, 40, 15, 40)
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
    
    private void loadCustomerData(JLabel labelusername, JLabel labelid, JLabel labelnumber, 
                                 JLabel labelname, JLabel labelgender) {
        try {
            Conn conn = new Conn();
            String query = ("select * from customer WHERE username = '" + username + "'");
            ResultSet rs = conn.s.executeQuery(query);
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));
                labelname.setText(rs.getString("name"));
                labelnumber.setText(rs.getString("number"));
                labelgender.setText(rs.getString("gender"));
            } else {
                showMessage("No customer data found.", "info");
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
        if (ae.getSource() == delete) {
            handleDelete();
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }
    
    private void handleDelete() {
        // Custom confirmation dialog with modern design
        JDialog confirmDialog = new JDialog(this, "Final Confirmation", true);
        confirmDialog.setSize(550, 300);
        confirmDialog.setLocationRelativeTo(this);
        confirmDialog.setResizable(false);
        
        JPanel dialogPanel = new JPanel(new BorderLayout(20, 20));
        dialogPanel.setBackground(new Color(255, 245, 245));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Warning content
        JPanel warningContent = new JPanel();
        warningContent.setLayout(new BoxLayout(warningContent, BoxLayout.Y_AXIS));
        warningContent.setBackground(new Color(255, 245, 245));
        
        JLabel warningIcon = new JLabel("FINAL WARNING");
        warningIcon.setFont(new Font("Segoe UI", Font.BOLD, 24));
        warningIcon.setForeground(new Color(192, 57, 43));
        warningIcon.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel warningText = new JLabel("<html><div style='text-align: center;'>" +
            "<p style='color: #c0392b; font-size: 16px; margin: 10px 0;'><b>This is your last chance to cancel!</b></p>" +
            "<p style='color: #7f8c8d; font-size: 14px; margin: 10px 0;'>Once deleted, your account and all associated data will be permanently removed from our systems.</p>" +
            "<p style='color: #e74c3c; font-size: 13px; margin: 10px 0; font-weight: bold;'>This action cannot be reversed!</p>" +
            "</div></html>");
        warningText.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        warningContent.add(warningIcon);
        warningContent.add(Box.createRigidArea(new Dimension(0, 15)));
        warningContent.add(warningText);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 0));
        buttonPanel.setBackground(new Color(255, 245, 245));
        
        JButton cancelButton = createDialogButton("Cancel", new Color(149, 165, 166));
        cancelButton.addActionListener(e -> {
            confirmDialog.dispose();
            showMessage("Account deletion cancelled. Your data is safe.", "info");
        });
        
        JButton confirmDeleteButton = createDialogButton("DELETE PERMANENTLY", new Color(231, 76, 60));
        confirmDeleteButton.addActionListener(e -> {
            confirmDialog.dispose();
            performDeletion();
        });
        
        buttonPanel.add(cancelButton);
        buttonPanel.add(confirmDeleteButton);
        
        dialogPanel.add(warningContent, BorderLayout.CENTER);
        dialogPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        confirmDialog.setContentPane(dialogPanel);
        confirmDialog.setVisible(true);
    }
    
    private JButton createDialogButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(darkenColor(color, 0.2f), 1),
            BorderFactory.createEmptyBorder(12, 30, 12, 30)
        ));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(brightenColor(color, 0.1f));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
        
        return button;
    }
    
    private void performDeletion() {
        try {
            Conn c = new Conn();
            c.s.executeUpdate("delete from account where username='" + username + "'");
            c.s.executeUpdate("delete from customer where username='" + username + "'");
            c.s.executeUpdate("delete from bookpackage where username='" + username + "'");
            c.s.executeUpdate("delete from bookhotel where username='" + username + "'");
            
            // Show final success message
            JDialog successDialog = new JDialog(this, "Account Deleted", true);
            successDialog.setSize(500, 250);
            successDialog.setLocationRelativeTo(this);
            successDialog.setResizable(false);
            
            JPanel successPanel = new JPanel(new BorderLayout(20, 20));
            successPanel.setBackground(new Color(46, 204, 113, 230));
            successPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
            
                        
            JLabel successText = new JLabel("<html><div style='text-align: center; color: white;'>" +
                "<p style='font-size: 18px; font-weight: bold;'>Account Successfully Deleted</p>" +
                "<p style='font-size: 14px; margin-top: 10px;'>All your data has been permanently removed from our systems.</p>" +
                "<p style='font-size: 13px; margin-top: 10px;'>The application will close in 3 seconds...</p>" +
                "</div></html>");
            successText.setHorizontalAlignment(SwingConstants.CENTER);
            
            
            successPanel.add(successText, BorderLayout.CENTER);
            
            successDialog.setContentPane(successPanel);
            successDialog.setVisible(true);
            
            // Close after delay
            Timer timer = new Timer(3000, e -> {
                successDialog.dispose();
                System.exit(0);
            });
            timer.setRepeats(false);
            timer.start();
            
        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Error deleting account: " + e.getMessage(), "error");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DeleteDetails("");
        });
    }
}