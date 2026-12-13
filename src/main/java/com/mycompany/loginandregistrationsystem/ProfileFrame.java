package com.mycompany.loginandregistrationsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ProfileFrame extends JFrame {

    private JTextField nameField;
    private JTextField usernameField;
    private JTextField emailField;

    private String currentUsername;

    public ProfileFrame(String username) {

        currentUsername = username;

        setTitle("SecureGate - My Profile");
        setSize(500, 530);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 30, 50));

        JLabel title = new JLabel("MY PROFILE");
        title.setBounds(155, 30, 250, 40);
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);
        panel.add(title);

        // Full Name
        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(55, 110, 130, 30);
        nameLabel.setForeground(Color.LIGHT_GRAY);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(180, 110, 250, 32);
        panel.add(nameField);

        // Username
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(55, 175, 130, 30);
        usernameLabel.setForeground(Color.LIGHT_GRAY);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(180, 175, 250, 32);
        panel.add(usernameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(55, 240, 130, 30);
        emailLabel.setForeground(Color.LIGHT_GRAY);
        emailLabel.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(180, 240, 250, 32);
        panel.add(emailField);

        // Save Button
        JButton saveButton = new JButton("SAVE CHANGES");
        saveButton.setBounds(55, 330, 180, 40);
        saveButton.setBackground(new Color(0, 180, 220));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.setFocusPainted(false);
        panel.add(saveButton);

        // Close Button
        JButton closeButton = new JButton("CLOSE");
        closeButton.setBounds(255, 330, 175, 40);
        closeButton.setBackground(Color.WHITE);
        closeButton.setForeground(new Color(20, 30, 50));
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setFocusPainted(false);
        panel.add(closeButton);

        saveButton.addActionListener(e -> updateProfile());

        closeButton.addActionListener(e -> dispose());

        add(panel);

        loadProfile();

        setVisible(true);
    }

    // Load Profile Information
    private void loadProfile() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            String sql = "SELECT fullname, username, email FROM users WHERE username = ?";

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, currentUsername);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        nameField.setText(rs.getString("fullname"));
                        usernameField.setText(rs.getString("username"));
                        emailField.setText(rs.getString("email"));

                    } else {

                        JOptionPane.showMessageDialog(
                                this, "User profile not found!"
                        );
                    }
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + ex.getMessage()
            );

            ex.printStackTrace();
        }
    }

    // Update Profile Information
    private void updateProfile() {

        String fullname = nameField.getText().trim();
        String newUsername = usernameField.getText().trim();
        String email = emailField.getText().trim();

        if (fullname.isEmpty() || newUsername.isEmpty() || email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all fields!"
            );

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid email address!"
            );

            return;
        }

        String sql = "UPDATE users SET fullname = ?, username = ?, email = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, fullname);
                pst.setString(2, newUsername);
                pst.setString(3, email);
                pst.setString(4, currentUsername);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    currentUsername = newUsername;

                    JOptionPane.showMessageDialog(
                            this, "Profile Updated Successfully!"
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Profile could not be updated!"
                    );
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Update Error: " + ex.getMessage()
            );

            ex.printStackTrace();
        }
    }
}