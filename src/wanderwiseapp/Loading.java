package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class Loading extends JFrame implements Runnable {
    
    Thread t;
    JProgressBar bar;
    String username;
    
    
    public void run() {
        try {
            for (int i = 1; i <= 101; i++) {
                int max = bar.getMaximum(); // 100
                int value = bar.getValue();
            
                if (value < max) {
                    bar.setValue(bar.getValue() + 1);
                } else {
                    setVisible(false);
                    new Dashboard(username); // open dashboard after loading
                    break; 
               }
                Thread.sleep(50);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
   public Loading(String username) {
        this.username = username;
        
        setSize(650, 400);
        setLocationRelativeTo(null);
        setLayout(null);
        this.setResizable(false);
        
        // Add background image
        ImageIcon backgroundImage = new ImageIcon(ClassLoader.getSystemResource("icons2/package2.jpg"));
        Image scaledBackground = backgroundImage.getImage().getScaledInstance(650, 400, Image.SCALE_SMOOTH);
        ImageIcon finalBackground = new ImageIcon(scaledBackground);
        
        JLabel background = new JLabel(finalBackground);
        background.setBounds(0, 0, 650, 400);
        add(background);
        
        // Add components on top of the background
        JLabel text = new JLabel("Welcome to wanderwise");
        text.setBounds(100, 20, 750, 50);
        text.setForeground(Color.WHITE); 
        text.setFont(new Font("Broadway", Font.BOLD, 35));
        background.add(text);
        
        bar = new JProgressBar();
        bar.setBounds(150, 100, 300, 35);
        bar.setStringPainted(true);
        background.add(bar);
        
        // Loading text
        JLabel loading = new JLabel("Loading, please wait...");
        loading.setBounds(200, 140, 150, 30);
        loading.setForeground(Color.RED); 
        loading.setFont(new Font("Raleway", Font.BOLD, 10));
        background.add(loading);
        
        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome " + username);
        welcomeLabel.setBounds(20, 310, 400, 40);
        welcomeLabel.setForeground(Color.WHITE); // Changed to white
        welcomeLabel.setFont(new Font("Raleway", Font.BOLD, 16));
        background.add(welcomeLabel);
        
        // Start the thread
        t = new Thread(this);
        t.start();
        
        setVisible(true);
    }
    
    
    
    public static void main(String[] args) {
        new Loading("");
    }
}