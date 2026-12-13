package com.mycompany.loginandregistrationsystem;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(String username) {

        setTitle("SecureGate - Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 30, 50));

        // Header
        JLabel title = new JLabel("SECUREGATE");
        title.setBounds(35, 25, 300, 45);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        panel.add(title);

        JLabel subtitle = new JLabel("SECURE LOGIN & REGISTRATION SYSTEM");
        subtitle.setBounds(38, 70, 350, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(Color.LIGHT_GRAY);
        panel.add(subtitle);

        // Divider
        JPanel divider = new JPanel();
        divider.setBounds(35, 110, 620, 2);
        divider.setBackground(new Color(0, 180, 220));
        panel.add(divider);

        // Welcome Section
        JLabel welcome = new JLabel("Welcome, " + username + "!");
        welcome.setBounds(80, 145, 540, 45);
        welcome.setFont(new Font("Arial", Font.BOLD, 28));
        welcome.setForeground(new Color(0, 200, 230));
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(welcome);

        JLabel message = new JLabel(
                "You have successfully logged in to SecureGate."
        );
        message.setBounds(80, 195, 540, 30);
        message.setFont(new Font("Arial", Font.PLAIN, 15));
        message.setForeground(Color.LIGHT_GRAY);
        message.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(message);

        // Status Card
        JPanel statusCard = new JPanel();
        statusCard.setLayout(null);
        statusCard.setBounds(150, 245, 400, 65);
        statusCard.setBackground(new Color(35, 50, 75));
        panel.add(statusCard);

        JLabel status = new JLabel("ACCOUNT STATUS: LOGGED IN");
        status.setBounds(0, 15, 400, 35);
        status.setFont(new Font("Arial", Font.BOLD, 15));
        status.setForeground(new Color(0, 220, 150));
        status.setHorizontalAlignment(SwingConstants.CENTER);
        statusCard.add(status);

        // Profile Button
        JButton profileButton = new JButton("MY PROFILE");
        profileButton.setBounds(150, 340, 180, 45);
        profileButton.setFont(new Font("Arial", Font.BOLD, 14));
        profileButton.setBackground(Color.WHITE);
        profileButton.setForeground(new Color(20, 30, 50));
        profileButton.setFocusPainted(false);
        panel.add(profileButton);

        profileButton.addActionListener(e -> {
            new ProfileFrame(username);
        });

        // Logout Button
        JButton logoutButton = new JButton("LOGOUT");
        logoutButton.setBounds(370, 340, 180, 45);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        logoutButton.setBackground(new Color(0, 180, 220));
        logoutButton.setForeground(Color.WHITE);
        logoutButton.setFocusPainted(false);
        panel.add(logoutButton);

        logoutButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        // Footer
        JLabel footer = new JLabel(
                "SecureGate | Your account security matters"
        );
        footer.setBounds(100, 425, 500, 20);
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(footer);

        add(panel);
        setVisible(true);
    }
}