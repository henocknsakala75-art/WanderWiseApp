package wanderwiseapp;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable {
    Thread thread;
    
    Splash() {
        
        setUndecorated(true);//without borders
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/splash.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1200, 600, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        add(image);
        
        setVisible(true);
        thread = new Thread(this);
        thread.start();
    }
    
    public void run() {
        try {
            Thread.sleep(7000);
            setVisible(false);
            dispose();
             new Login();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Splash frame = new Splash();
            
            int x = 1;
            for (int i = 1; i <= 500; x += 7, i += 6) {
                frame.setLocationRelativeTo(null);
                frame.setSize(x + i, i);
                try {
                    Thread.sleep(10);
                } catch (Exception e) {}
            }
        });
    }
}



