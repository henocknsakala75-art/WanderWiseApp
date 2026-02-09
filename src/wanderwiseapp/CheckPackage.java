package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class CheckPackage extends JFrame {
    
    
   public CheckPackage() {
        setSize(900, 680);
        setLocationRelativeTo(null);
        this.setResizable(false);
        
        String[] package1 = {"GOLD PACKAGE","6 Days and 7 Nights","Airport Assistance","Half Day City Tour","Dailly Buffet","Soft Drinks Free","Full Day 3 Island Cruiser","English Speaking Guide","BOOK PACKAGE","SPECIAL SUMMER","$1500","package1.jpg"};
        String[] package2 = {"SILVER PACKAGE","5 Days and 6 Nights","Toll Free","Entrance Free Tickets","Meet and Great at Airport","Welcome Drinks on Arrival","Night Safari","Cruise with Dinner","BOOK NOW","SPECIAL SUMMER","$1100","package5.jpg"};
        String[] package3 = {"BRONZE PACKAGE", "6 Days and 5 Nights","Return Airface","Free Clubbing"," Horse Riding & Other Games","Hard Drinks Free","Daily Buffet","BBQ Dinner","BOOK NOW","SPECIAL SUMMER","$800","package2.jpg"};
        
        
        JTabbedPane tab = new JTabbedPane();
        JPanel p1 = createPackage(package1);                    
        tab.addTab("Package 1", null, p1); 
        
        JPanel p2 = createPackage(package2); 
        tab.addTab("Package 2", null, p2); 
        
        JPanel p3 = createPackage(package3); 
        tab.addTab("Package 3", null, p3); 
        
        add(tab);        
        
          // Create header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 75, 125));
        headerPanel.setPreferredSize(new Dimension(900, 80));
        headerPanel.setLayout(null);
        
        JLabel titleLabel = new JLabel("EXPLORE OUR TRAVEL PACKAGES");
        titleLabel.setBounds(200, 20, 500, 40);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        
        setVisible(true);
    
}
    
 public JPanel createPackage(String[] pack) {
      JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel(pack[0]);
        l1.setBounds(50, 5, 300, 30);
        l1.setForeground(Color.BLACK);
        l1.setFont(new Font("Times New Roman", Font.BOLD, 25));
        p1.add(l1);
        
        JLabel l2 = new JLabel(pack[1]);
        l2.setBounds(30, 60, 300, 30);
        l2.setForeground(Color.RED);
        l2.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l2);
        
        JLabel l3 = new JLabel(pack[2]);
        l3.setBounds(30, 110, 300, 30);
        l3.setForeground(Color.BLUE);
        l3.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l3);
        
        JLabel l4 = new JLabel(pack[3]);
        l4.setBounds(30, 160, 300, 30);
        l4.setForeground(Color.RED);
        l4.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l4);
        
        JLabel l5 = new JLabel(pack[4]);
        l5.setBounds(30, 210, 300, 30);
        l5.setForeground(Color.BLUE);
        l5.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l5);
        
        JLabel l6 = new JLabel(pack[5]);
        l6.setBounds(30, 260, 300, 30);
        l6.setForeground(Color.RED);
        l6.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l6);
        
        JLabel l7 = new JLabel(pack[6]);
        l7.setBounds(30, 310, 300, 30);
        l7.setForeground(Color.BLUE);
        l7.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l7);
        
        JLabel l8 = new JLabel(pack[7]);
        l8.setBounds(30, 360, 300, 30);
        l8.setForeground(Color.RED);
        l8.setFont(new Font("Times New Roman", Font.BOLD, 18));
        p1.add(l8);
        
        JLabel l9 = new JLabel(pack[8]);
        l9.setBounds(60, 430, 300, 30);
        l9.setForeground(Color.ORANGE);
        l9.setFont(new Font("Times New Roman", Font.BOLD, 23));
        p1.add(l9);
        
        JLabel l10 = new JLabel(pack[9]);
        l10.setBounds(80, 480, 300, 30);
        l10.setForeground(Color.MAGENTA);
        l10.setFont(new Font("Britannic Bold", Font.BOLD, 23));
        p1.add(l10);
        
        JLabel l11 = new JLabel(pack[10]);
        l11.setBounds(500, 480, 300, 30);
        l11.setForeground(Color.cyan);
        l11.setFont(new Font("Times New Roman", Font.BOLD, 23));
        p1.add(l11);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/"+pack[11]));
        Image i2 = i1.getImage().getScaledInstance(500, 400, Image.SCALE_AREA_AVERAGING);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(320, 50, 500, 400);
        p1.add(image);
     
        return p1;
        
 }
   
    
public static void main (String[] agrs) {
    new CheckPackage();
}
}
