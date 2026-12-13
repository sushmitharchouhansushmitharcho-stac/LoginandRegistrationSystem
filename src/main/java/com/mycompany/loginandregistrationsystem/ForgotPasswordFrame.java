package com.mycompany.loginandregistrationsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Arrays;
import java.util.Base64;
import java.security.SecureRandom;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class ForgotPasswordFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField newPasswordField;
    private JPasswordField confirmPasswordField;

    public ForgotPasswordFrame() {

        setTitle("SecureGate - Forgot Password");
        setSize(450, 580);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 30, 50));

        JLabel title = new JLabel("RESET PASSWORD");
        title.setBounds(85, 30, 300, 40);
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);
        panel.add(title);

        JLabel subtitle = new JLabel("Enter your registered email");
        subtitle.setBounds(110, 80, 250, 25);
        subtitle.setForeground(Color.LIGHT_GRAY);
        panel.add(subtitle);

        // Email
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setBounds(65, 125, 300, 25);
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(65, 155, 310, 38);
        panel.add(emailField);

        // New Password
        JLabel passwordLabel = new JLabel("New Password");
        passwordLabel.setBounds(65, 210, 300, 25);
        passwordLabel.setForeground(Color.WHITE);
        panel.add(passwordLabel);

        newPasswordField = new JPasswordField();
        newPasswordField.setBounds(65, 240, 310, 38);
        panel.add(newPasswordField);

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm New Password");
        confirmLabel.setBounds(65, 295, 300, 25);
        confirmLabel.setForeground(Color.WHITE);
        panel.add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(65, 325, 310, 38);
        panel.add(confirmPasswordField);

        // Show Password
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(65, 375, 150, 25);
        showPassword.setBackground(new Color(20, 30, 50));
        showPassword.setForeground(Color.WHITE);
        showPassword.setFocusPainted(false);
        panel.add(showPassword);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {

                newPasswordField.setEchoChar((char) 0);
                confirmPasswordField.setEchoChar((char) 0);

            } else {

                newPasswordField.setEchoChar('\u2022');
                confirmPasswordField.setEchoChar('\u2022');
            }
        });

        // Reset Button
        JButton resetButton = new JButton("RESET PASSWORD");
        resetButton.setBounds(65, 420, 310, 40);
        resetButton.setBackground(new Color(0, 180, 220));
        resetButton.setForeground(Color.WHITE);
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.setFocusPainted(false);
        panel.add(resetButton);

        // Back Button
        JButton backButton = new JButton("Back to Login");
        backButton.setBounds(140, 475, 160, 30);
        backButton.setBackground(new Color(20, 30, 50));
        backButton.setForeground(Color.WHITE);
        backButton.setBorderPainted(false);
        panel.add(backButton);

        resetButton.addActionListener(e -> resetPassword());

        backButton.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        add(panel);
        setVisible(true);
    }

    // Generate Password Hash
    private String hashPassword(char[] password) throws Exception {

        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        int iterations = 600000;

        PBEKeySpec spec = new PBEKeySpec(
                password, salt, iterations, 256
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return iterations + ":"
                    + Base64.getEncoder().encodeToString(salt) + ":"
                    + Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    // Reset Password
    private void resetPassword() {

        String email = emailField.getText().trim();

        char[] newPassword = newPasswordField.getPassword();
        char[] confirmPassword = confirmPasswordField.getPassword();

        if (email.isEmpty() || newPassword.length == 0
                || confirmPassword.length == 0) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all fields!"
            );

            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmPassword, '\0');
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this, "Enter a valid email address!"
            );

            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmPassword, '\0');
            return;
        }

        if (newPassword.length < 8) {

            JOptionPane.showMessageDialog(
                    this, "Password must contain at least 8 characters!"
            );

            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmPassword, '\0');
            return;
        }

        if (!Arrays.equals(newPassword, confirmPassword)) {

            JOptionPane.showMessageDialog(
                    this, "Passwords do not match!"
            );

            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmPassword, '\0');
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this, "Database connection failed!"
                );
                return;
            }

            String checkSql =
                    "SELECT id FROM users WHERE email = ?";

            try (PreparedStatement check =
                    con.prepareStatement(checkSql)) {

                check.setString(1, email);

                try (ResultSet rs = check.executeQuery()) {

                    if (!rs.next()) {

                        JOptionPane.showMessageDialog(
                                this, "No account found with this email!"
                        );

                        return;
                    }
                }
            }

            String hashedPassword = hashPassword(newPassword);

            String updateSql =
                    "UPDATE users SET password = ? WHERE email = ?";

            try (PreparedStatement update =
                    con.prepareStatement(updateSql)) {

                update.setString(1, hashedPassword);
                update.setString(2, email);

                int rowsUpdated = update.executeUpdate();

                if (rowsUpdated > 0) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Password updated successfully!"
                    );

                    dispose();
                    new LoginFrame();

                } else {

                    JOptionPane.showMessageDialog(
                            this, "Password update failed!"
                    );
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage()
            );

            ex.printStackTrace();

        } finally {

            Arrays.fill(newPassword, '\0');
            Arrays.fill(confirmPassword, '\0');
        }
    }
}