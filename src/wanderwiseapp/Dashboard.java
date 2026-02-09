package wanderwiseapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {
    
    String username;
    JButton addPersonalDetails, viewPersonalDetails, UpdatePersonalDetails, checkPackage, bookPackage, viewPackage, 
            viewHotel;
    JButton bookHotel, viewBookedHotel, payments, calculator, notepad, about, deletePersonalDetails, destinations;
    JScrollPane scrollPane;
    
    Dashboard(String username) {
        this.username = username;
        
        setSize(1290, 815);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        
        //Main content panel that will hold everything
        JPanel mainContentPanel = new JPanel();
        mainContentPanel.setLayout(null);
        mainContentPanel.setPreferredSize(new Dimension(1290, 815));
        mainContentPanel.setBackground(Color.WHITE);
        
        // Create scroll pane and add the main content panel to it
        scrollPane = new JScrollPane(mainContentPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        setContentPane(scrollPane);
        
        JPanel p1 = new JPanel();
        p1.setLayout(null);
        p1.setBackground(new Color(0, 0, 102));
        p1.setBounds(0, 0, 1290, 65);
        mainContentPanel.add(p1);
        
        // First Icon
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons2/dashboard.png"));
        Image i2 = i1.getImage().getScaledInstance(70, 70, Image.SCALE_AREA_AVERAGING);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(5, 0, 70, 70);
        p1.add(image);
        
        JLabel heading = new JLabel("Dashboard");
        heading.setBounds(80, 10, 300, 40);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Broadway", Font.BOLD, 26));
        p1.add(heading);
                
        
        JPanel p2 = new JPanel();
        p2.setLayout(null);
        p2.setBackground(new Color(0, 0, 102));
        p2.setBounds(0, 65, 300, 750);
        mainContentPanel.add(p2);
        
        // Add Personal Details
        addPersonalDetails = new JButton("Add Personal Details");
        addPersonalDetails.setBounds(0, 0, 300, 50);
        addPersonalDetails.setBackground(new Color(0, 0, 102));
        addPersonalDetails.setForeground(Color.WHITE);
        addPersonalDetails.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        addPersonalDetails.setMargin(new Insets(0, 0, 0, 60));
        addPersonalDetails.addActionListener(this);
        p2.add(addPersonalDetails);
        
        // Update Personal Details
        UpdatePersonalDetails = new JButton("Update Personal Details");
        UpdatePersonalDetails.setBounds(0, 50, 300, 50);
        UpdatePersonalDetails.setBackground(new Color(0, 0, 102));
        UpdatePersonalDetails.setForeground(Color.WHITE);
        UpdatePersonalDetails.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        UpdatePersonalDetails.setMargin(new Insets(0, 0, 0, 30));
        UpdatePersonalDetails.addActionListener(this);
        p2.add(UpdatePersonalDetails);
        
        // View Details
        viewPersonalDetails = new JButton("View Details");
        viewPersonalDetails.setBounds(0, 100, 300, 50);
        viewPersonalDetails.setBackground(new Color(0, 0, 102));
        viewPersonalDetails.setForeground(Color.WHITE);
        viewPersonalDetails.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        viewPersonalDetails.setMargin(new Insets(0, 0, 0, 130));
        viewPersonalDetails.addActionListener(this);
        p2.add(viewPersonalDetails);
        
        // Delete Personal Details
        deletePersonalDetails = new JButton("Delete Personal Details");
        deletePersonalDetails.setBounds(0, 150, 300, 50);
        deletePersonalDetails.setBackground(new Color(0, 0, 102));
        deletePersonalDetails.setForeground(Color.WHITE);
        deletePersonalDetails.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        deletePersonalDetails.setMargin(new Insets(0, 0, 0, 40));
        deletePersonalDetails.addActionListener(this);
        p2.add(deletePersonalDetails);
        
        // Check package
        checkPackage = new JButton("Check Package");
        checkPackage.setBounds(0, 200, 300, 50);
        checkPackage.setBackground(new Color(0, 0, 102));
        checkPackage.setForeground(Color.WHITE);
        checkPackage.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        checkPackage.setMargin(new Insets(0, 0, 0, 110));
        checkPackage.addActionListener(this);
        p2.add(checkPackage);
        
        // Book package
        bookPackage = new JButton("Book Package");
        bookPackage.setBounds(0, 250, 300, 50);
        bookPackage.setBackground(new Color(0, 0, 102));
        bookPackage.setForeground(Color.WHITE);
        bookPackage.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        bookPackage.setMargin(new Insets(0, 0, 0, 115));
        bookPackage.addActionListener(this);
        p2.add(bookPackage);
        
        // View package
        viewPackage = new JButton("View Package");
        viewPackage.setBounds(0, 300, 300, 50);
        viewPackage.setBackground(new Color(0, 0, 102));
        viewPackage.setForeground(Color.WHITE);
        viewPackage.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        viewPackage.setMargin(new Insets(0, 0, 0, 115));
        viewPackage.addActionListener(this);
        p2.add(viewPackage);
        
        // View Hotel
        viewHotel = new JButton("View Hotel");
        viewHotel.setBounds(0, 350, 300, 50);
        viewHotel.setBackground(new Color(0, 0, 102));
        viewHotel.setForeground(Color.WHITE);
        viewHotel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        viewHotel.setMargin(new Insets(0, 0, 0, 120));
        viewHotel.addActionListener(this);
        p2.add(viewHotel);
        
        // Book Hotel
        bookHotel = new JButton("Book Hotel");
        bookHotel.setBounds(0, 400, 300, 50);
        bookHotel.setBackground(new Color(0, 0, 102));
        bookHotel.setForeground(Color.WHITE);
        bookHotel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        bookHotel.setMargin(new Insets(0, 0, 0, 120));
        bookHotel.addActionListener(this);
        p2.add(bookHotel);
        
        // View booked hotel
        viewBookedHotel = new JButton("View Booked Hotel");
        viewBookedHotel.setBounds(0, 450, 300, 50);
        viewBookedHotel.setBackground(new Color(0, 0, 102));
        viewBookedHotel.setForeground(Color.WHITE);
        viewBookedHotel.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        viewBookedHotel.setMargin(new Insets(0, 0, 0, 70));
        viewBookedHotel.addActionListener(this);
        p2.add(viewBookedHotel);
        
        // destinations
        destinations = new JButton("Destinations");
        destinations.setBounds(0, 500, 300, 50);
        destinations.setBackground(new Color(0, 0, 102));
        destinations.setForeground(Color.WHITE);
        destinations.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        destinations.setMargin(new Insets(0, 0, 0, 125));
        destinations.addActionListener(this);
        p2.add(destinations);
        
        // payments
        payments = new JButton("Payments");
        payments.setBounds(0, 550, 300, 50);
        payments.setBackground(new Color(0, 0, 102));
        payments.setForeground(Color.WHITE);
        payments.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        payments.setMargin(new Insets(0, 0, 0, 155));
        payments.addActionListener(this);
        p2.add(payments);
        
        // calculator
        calculator = new JButton("Calculator");
        calculator.setBounds(0, 600, 300, 50);
        calculator.setBackground(new Color(0, 0, 102));
        calculator.setForeground(Color.WHITE);
        calculator.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        calculator.setMargin(new Insets(0, 0, 0, 145));
        calculator.addActionListener(this);
        p2.add(calculator);
        
        // notepad
        notepad = new JButton("Notepad");
        notepad.setBounds(0, 650, 300, 50);
        notepad.setBackground(new Color(0, 0, 102));
        notepad.setForeground(Color.WHITE);
        notepad.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        notepad.setMargin(new Insets(0, 0, 0, 155));
        notepad.addActionListener(this);
        p2.add(notepad);
        
        // About
        about = new JButton("About us");
        about.setBounds(0, 700, 300, 50);
        about.setBackground(new Color(0, 0, 102));
        about.setForeground(Color.WHITE);
        about.setFont(new Font("Times New Roman", Font.PLAIN, 20));
        about.addActionListener(this);
        about.setMargin(new Insets(0, 0, 0, 175));
        p2.add(about);
        
        // Second Icon
        ImageIcon i4 = new ImageIcon(ClassLoader.getSystemResource("icons2/home.jpg"));
        Image i5 = i4.getImage().getScaledInstance(1000, 815, Image.SCALE_DEFAULT);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel image2 = new JLabel(i6);
        image2.setBounds(0, 0, 1580, 815);
        mainContentPanel.add(image2);
        
        JLabel text = new JLabel("Wanderwise Agency");
        text.setBounds(540, 70, 1500, 70);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("ALGERIAN", Font.BOLD, 50));
        image2.add(text);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == addPersonalDetails) {
            new AddCustomer(username);
        } else if (ae.getSource() == viewPersonalDetails) {
            new ViewCustomer(username);
        } else if (ae.getSource() == UpdatePersonalDetails) {
            new UpdateCustomer(username);
        } else if (ae.getSource() == checkPackage) {
            new CheckPackage();
        } else if (ae.getSource() == bookPackage) {
            new BookPackage(username);
        } else if (ae.getSource() == viewPackage) {
            new ViewPackage(username);
        } else if (ae.getSource() == viewHotel) {
            new CheckHotels();
        } else if (ae.getSource() == bookHotel) {
            new BookHotel(username);
        } else if (ae.getSource() == viewBookedHotel) {
            new ViewBookedHotel(username);
        } else if (ae.getSource() == payments) {
            new Payment();
        } else if (ae.getSource() == calculator) {
            try {
                Runtime.getRuntime().exec("calc.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == notepad) {
            try {
                Runtime.getRuntime().exec("notepad.exe");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == about) {
            new AboutUs();
        } else if (ae.getSource() == deletePersonalDetails) {
            new DeleteDetails(username);
        } else if (ae.getSource() == destinations) {
            new Destinations();
        }
    }
    
    public static void main(String[] args) {
        new Dashboard("");
    }
}