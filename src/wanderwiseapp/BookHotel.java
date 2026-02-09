package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import javax.swing.border.*;

public class BookHotel extends JFrame implements ActionListener {
    
    Choice chotel, cac, cfood;
    JTextField tfpersons, tfdays;
    String username;
    JLabel labelusername, labelid, labelnumber, labelphone, labelprice;
    JButton checkprice, bookhotel, back;
    
   public  BookHotel(String username) {
        this.username = username;
        setSize(950, 680);
        setLayout(null);
        setLocationRelativeTo(null);
        setTitle("Book Hotel - WanderWise");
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
        mainPanel.setBounds(0, 0, 950, 700);
        setContentPane(mainPanel);
        
        // Left form panel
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
        formPanel.setBounds(30, 30, 480, 540);
        mainPanel.add(formPanel);
        
        // Title
        JLabel text = new JLabel("BOOK HOTEL");
        text.setBounds(30, 20, 420, 40);
        text.setFont(new Font("Segoe UI", Font.BOLD, 24));
        text.setForeground(new Color(30, 144, 255));
        formPanel.add(text);
        
        // Subtitle
        JLabel subtitle = new JLabel("Find and book your perfect stay");
        subtitle.setBounds(30, 60, 420, 20);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 100, 100));
        formPanel.add(subtitle);
        
        // Section separator
        JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
        separator.setBounds(30, 90, 420, 1);
        separator.setBackground(new Color(230, 230, 230));
        formPanel.add(separator);
        
        // Username
        JLabel lblusername = createLabel("Username :", 110);
        formPanel.add(lblusername);
        
        labelusername = new JLabel();
        labelusername.setBounds(200, 110, 250, 25);
        labelusername.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelusername.setForeground(new Color(30, 144, 255));
        formPanel.add(labelusername);
        
        // Select hotel
        JLabel lblhotel = createLabel("Select Hotel", 150);
        formPanel.add(lblhotel);
        
        chotel = new Choice();
        chotel.setBounds(200, 150, 250, 25);
        chotel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        chotel.setBackground(Color.WHITE);
        
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("Select * from hotel");
            while(rs.next()) {
                chotel.add(rs.getString("name"));
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        formPanel.add(chotel);
        
        // Add a border container for Choice
        JPanel chotelContainer = new JPanel();
        chotelContainer.setBounds(200, 150, 250, 23);
        chotelContainer.setBackground(Color.WHITE);
        chotelContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        formPanel.add(chotelContainer);
        
        // Number of persons
        JLabel lblpersons = createLabel("Total Persons", 190);
        formPanel.add(lblpersons);
        
        tfpersons = createTextField("1", 190);
        formPanel.add(tfpersons);
        
        // Number of days
        JLabel lbldays = createLabel("No. of Days", 230);
        formPanel.add(lbldays);
        
        tfdays = createTextField("1", 230);
        formPanel.add(tfdays);
        
        // AC / Non-AC
        JLabel lblac = createLabel("AC/ No-AC", 270);
        formPanel.add(lblac);
        
        cac = new Choice();
        cac.add("AC");
        cac.add("No-AC");
        cac.setBounds(200, 270, 250, 25);
        cac.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cac.setBackground(Color.WHITE);
        formPanel.add(cac);
        
        // Add a border container for AC Choice
        JPanel cacContainer = new JPanel();
        cacContainer.setBounds(200, 270, 250, 23);
        cacContainer.setBackground(Color.WHITE);
        cacContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        formPanel.add(cacContainer);
        
        // Food included
        JLabel lblfood = createLabel("Food Included", 310);
        formPanel.add(lblfood);
        
        cfood = new Choice();
        cfood.add("Yes");
        cfood.add("No");
        cfood.setBounds(200, 310, 250, 25);
        cfood.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cfood.setBackground(Color.WHITE);
        formPanel.add(cfood);
        
        // Add a border container for Food Choice
        JPanel cfoodContainer = new JPanel();
        cfoodContainer.setBounds(200, 310, 250, 23);
        cfoodContainer.setBackground(Color.WHITE);
        cfoodContainer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        formPanel.add(cfoodContainer);
        
        // Section separator 2
        JSeparator separator2 = new JSeparator(SwingConstants.HORIZONTAL);
        separator2.setBounds(30, 360, 420, 1);
        separator2.setBackground(new Color(230, 230, 230));
        formPanel.add(separator2);
        
        // Customer details section title
        JLabel detailsTitle = new JLabel("Your Details");
        detailsTitle.setBounds(30, 375, 420, 25);
        detailsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        detailsTitle.setForeground(new Color(30, 144, 255));
        formPanel.add(detailsTitle);
        
        // ID
        JLabel lblid = createLabel("ID :", 410);
        formPanel.add(lblid);
        
        labelid = new JLabel();
        labelid.setBounds(200, 410, 250, 25);
        labelid.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelid.setForeground(new Color(60, 60, 60));
        formPanel.add(labelid);
        
        // Number
        JLabel lblnumber = createLabel("Number :", 445);
        formPanel.add(lblnumber);
        
        labelnumber = new JLabel();
        labelnumber.setBounds(200, 445, 250, 25);
        labelnumber.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelnumber.setForeground(new Color(60, 60, 60));
        formPanel.add(labelnumber);
        
        // Phone
        JLabel lblphone = createLabel("Phone :", 480);
        formPanel.add(lblphone);
        
        labelphone = new JLabel();
        labelphone.setBounds(200, 480, 250, 25);
        labelphone.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelphone.setForeground(new Color(60, 60, 60));
        formPanel.add(labelphone);
        
        // Total Price
        JLabel lbltotal = createLabel("Total Price :", 515);
        formPanel.add(lbltotal);
        
        labelprice = new JLabel("$ 0");
        labelprice.setBounds(200, 515, 250, 25);
        labelprice.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelprice.setForeground(new Color(46, 204, 113));
        formPanel.add(labelprice);
        
        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setBounds(30, 580, 420, 50);
        buttonPanel.setOpaque(false);
        mainPanel.add(buttonPanel);
        
        // Check Price button
        checkprice = createStyledButton("Check Price", new Color(52, 152, 219));
        checkprice.addActionListener(this);
        buttonPanel.add(checkprice);
        
        // Book Hotel button
        bookhotel = createStyledButton("Book Hotel", new Color(46, 204, 113));
        bookhotel.addActionListener(this);
        buttonPanel.add(bookhotel);
        
        // Back button
        back = createStyledButton("Back", new Color(149, 165, 166));
        back.addActionListener(this);
        buttonPanel.add(back);
        
        // Right image panel
        JPanel imagePanel = new JPanel();
        imagePanel.setLayout(null);
        imagePanel.setBounds(530, 30, 380, 520);
        imagePanel.setBackground(Color.WHITE);
        imagePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        mainPanel.add(imagePanel);
        
        // Hotel image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/book.jpg"));
        Image i2 = i1.getImage().getScaledInstance(360, 300, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(10, 10, 360, 300);
        imagePanel.add(image);
        
        // Benefits text
        JLabel benefitsText = new JLabel("<html><div style='text-align: center;'><b>Hotel Booking Benefits</b><br><br>" +
            "• Best price guarantee<br>" +
            "• Free cancellation options<br>" +
            "• 24/7 customer support<br>" +
            "• Verified hotel reviews<br>" +
            "• Secure booking process</div></html>");
        benefitsText.setBounds(10, 320, 360, 150);
        benefitsText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        benefitsText.setForeground(new Color(80, 80, 80));
        benefitsText.setHorizontalAlignment(SwingConstants.CENTER);
        imagePanel.add(benefitsText);
        
        // Load customer data
        loadCustomerData();
    }
    
    private JLabel createLabel(String text, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(30, y, 150, 25);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setForeground(new Color(60, 60, 60));
        return label;
    }
    
    private JTextField createTextField(String defaultValue, int y) {
        JTextField textField = new JTextField(defaultValue);
        textField.setBounds(200, y, 250, 35);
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
    
    private void loadCustomerData() {
        try {
            Conn conn = new Conn();
            String query = "SELECT * FROM customer WHERE username = '" + username + "'";
            ResultSet rs = conn.s.executeQuery(query);
            
            if (rs.next()) {
                labelusername.setText(rs.getString("username"));
                labelid.setText(rs.getString("id"));            
                labelnumber.setText(rs.getString("number"));          
                labelphone.setText(rs.getString("phone"));
            } else {
                JOptionPane.showMessageDialog(this, "Please add your customer details first!");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading customer data!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
      if (ae.getSource() == checkprice){
          try {
              Conn c = new Conn();
              ResultSet rs = c.s.executeQuery("SELECT * FROM hotel WHERE name='"+chotel.getSelectedItem()+"'");
              while (rs.next()){
                  int cost = Integer.parseInt(rs.getString("costperperson"));
                  int food = Integer.parseInt(rs.getString("foodincluded"));
                  int ac = Integer.parseInt(rs.getString("acroom"));
                  
                  int persons = Integer.parseInt(tfpersons.getText());
                  int days = Integer.parseInt(tfdays.getText());
                  
                  String acselected = cac.getSelectedItem();
                  String foodselected = cfood.getSelectedItem();
                  
                  if (persons * days > 0){
                      int total = 0;
                      total += acselected.equals("AC") ? ac : 0;
                      total += foodselected.equals("Yes") ? food : 0;
                      total += cost;
                      total = total * persons * days;
                      labelprice.setText("$" + total);
                  } else {
                      JOptionPane.showMessageDialog(null, "Please enter a Valid number");
                  }
                  
              }
              
          } catch (Exception e){
              e.printStackTrace();
          }
                  
      }  else if (ae.getSource() == bookhotel){
          try {
            Conn c = new Conn();
            String query = "INSERT INTO bookhotel (username, name, persons, days, ac, food, id, number, phone, price) " +
                           "VALUES ('" + labelusername.getText() + "', '" + 
                           chotel.getSelectedItem() + "', '" + tfpersons.getText() + "', '" + tfdays.getText() + "', '" + cac.getSelectedItem()+ "', '" + cfood.getSelectedItem()+ "','" + 
                           labelid.getText() + "', '" + labelnumber.getText() + "', '" + 
                           labelphone.getText() + "', '" + labelprice.getText() + "')";
            
            c.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Hotel Booked Successfully!");
            setVisible(false);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error booking Hotel!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }
  
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BookHotel(""); 
        });
    }
}