package com.mycompany.loginandregistrationsystem;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class LoginFrame extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginFrame() {

        setTitle("SecureGate - Login");
        setSize(500, 570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 30, 50));

        // Header
        JLabel title = new JLabel("SECUREGATE");
        title.setBounds(115, 35, 300, 45);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel subtitle = new JLabel(
                "SECURE LOGIN & REGISTRATION SYSTEM"
        );
        subtitle.setBounds(75, 85, 350, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(subtitle);

        // Welcome Message
        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setBounds(100, 135, 300, 35);
        welcome.setFont(new Font("Arial", Font.BOLD, 23));
        welcome.setForeground(new Color(0, 200, 230));
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(welcome);

        JLabel message = new JLabel(
                "Please login to access your account"
        );
        message.setBounds(80, 170, 340, 25);
        message.setFont(new Font("Arial", Font.PLAIN, 13));
        message.setForeground(Color.LIGHT_GRAY);
        message.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(message);

        // Username
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(75, 220, 300, 25);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        usernameLabel.setForeground(Color.WHITE);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(75, 250, 350, 38);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(usernameField);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(75, 305, 300, 25);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passwordLabel.setForeground(Color.WHITE);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(75, 335, 350, 38);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(passwordField);

        // Show Password
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBounds(75, 380, 160, 25);
        showPassword.setBackground(new Color(20, 30, 50));
        showPassword.setForeground(Color.WHITE);
        showPassword.setFocusPainted(false);
        panel.add(showPassword);

        showPassword.addActionListener(e -> {

            if (showPassword.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('\u2022');
            }

        });

        // Forgot Password
        JButton forgotButton = new JButton("Forgot Password?");
        forgotButton.setBounds(280, 380, 145, 25);
        forgotButton.setForeground(new Color(0, 200, 240));
        forgotButton.setBackground(new Color(20, 30, 50));
        forgotButton.setBorderPainted(false);
        forgotButton.setFocusPainted(false);
        panel.add(forgotButton);

        forgotButton.addActionListener(e -> {
            dispose();
            new ForgotPasswordFrame();
        });

        // Login Button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(75, 425, 350, 42);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(new Color(0, 180, 220));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        panel.add(loginButton);

        loginButton.addActionListener(e -> loginUser());

        // Register Button
        JButton registerButton =
                new JButton("Don't have an account? Create Account");

        registerButton.setBounds(75, 480, 350, 30);
        registerButton.setFont(new Font("Arial", Font.PLAIN, 12));
        registerButton.setForeground(Color.WHITE);
        registerButton.setBackground(new Color(20, 30, 50));
        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);
        panel.add(registerButton);

        registerButton.addActionListener(e -> {
            dispose();
            new RegistrationFrame().setVisible(true);
        });

        add(panel);
        setVisible(true);
    }

    // Password Verification
    private boolean verifyPassword(char[] enteredPassword,
                                   String storedHash)
            throws Exception {

        String[] parts = storedHash.split(":");

        if (parts.length != 3) {
            return false;
        }

        int iterations = Integer.parseInt(parts[0]);

        byte[] salt = Base64.getDecoder().decode(parts[1]);
        byte[] expectedHash = Base64.getDecoder().decode(parts[2]);

        PBEKeySpec spec = new PBEKeySpec(
                enteredPassword, salt, iterations, 256
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] actualHash =
                    factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(
                    expectedHash, actualHash
            );

        } finally {
            spec.clearPassword();
        }
    }

    // Login Function
    private void loginUser() {

        String username = usernameField.getText().trim();
        char[] password = passwordField.getPassword();

        if (username.isEmpty() || password.length == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password!"
            );

            Arrays.fill(password, '\0');
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Database connection failed!"
                );

                return;
            }

            String sql =
                    "SELECT password FROM users WHERE username = ?";

            try (PreparedStatement pst =
                    con.prepareStatement(sql)) {

                pst.setString(1, username);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        String storedHash =
                                rs.getString("password");

                        if (verifyPassword(password, storedHash)) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Login Successful!"
                            );

                            dispose();
                            new DashboardFrame(username);

                        } else {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Incorrect username or password!"
                            );
                        }

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Incorrect username or password!"
                        );
                    }
                }
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login Error: " + ex.getMessage()
            );

            ex.printStackTrace();

        } finally {

            Arrays.fill(password, '\0');
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new LoginFrame()
        );
    }
}