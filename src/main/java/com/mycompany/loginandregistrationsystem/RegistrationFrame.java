package com.mycompany.loginandregistrationsystem;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.sql.*;
import java.util.Arrays;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class RegistrationFrame extends JFrame {

    JTextField nameField, usernameField, emailField;
    JPasswordField passwordField, confirmPasswordField;
    JLabel passwordStrengthLabel;

    public RegistrationFrame() {

        setTitle("SecureGate - Registration");
        setSize(500, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 30, 50));

        // Header
        JLabel title = new JLabel("SECUREGATE");
        title.setBounds(100, 20, 300, 45);
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(title);

        JLabel subtitle = new JLabel(
                "SECURE LOGIN & REGISTRATION SYSTEM"
        );
        subtitle.setBounds(75, 65, 350, 25);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(subtitle);

        // Divider
        JPanel divider = new JPanel();
        divider.setBounds(55, 100, 390, 2);
        divider.setBackground(new Color(0, 180, 220));
        panel.add(divider);

        JLabel heading = new JLabel("CREATE ACCOUNT");
        heading.setBounds(100, 115, 300, 35);
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(new Color(0, 200, 230));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(heading);

        JLabel message = new JLabel(
                "Fill in your details to get started"
        );
        message.setBounds(100, 150, 300, 22);
        message.setFont(new Font("Arial", Font.PLAIN, 13));
        message.setForeground(Color.LIGHT_GRAY);
        message.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(message);

        // Full Name
        JLabel nameLabel = new JLabel("Full Name");
        nameLabel.setBounds(65, 190, 300, 25);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(Color.WHITE);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(65, 218, 370, 35);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(nameField);

        // Username
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(65, 265, 300, 25);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        usernameLabel.setForeground(Color.WHITE);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(65, 293, 370, 35);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(usernameField);

        // Email
        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setBounds(65, 340, 300, 25);
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        emailLabel.setForeground(Color.WHITE);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(65, 368, 370, 35);
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(emailField);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(65, 415, 300, 25);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passwordLabel.setForeground(Color.WHITE);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(65, 443, 370, 35);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(passwordField);

        // Password Strength
        passwordStrengthLabel =
                new JLabel("Password strength: Not entered");

        passwordStrengthLabel.setBounds(65, 480, 300, 22);
        passwordStrengthLabel.setFont(
                new Font("Arial", Font.BOLD, 12)
        );
        passwordStrengthLabel.setForeground(Color.LIGHT_GRAY);
        panel.add(passwordStrengthLabel);

        passwordField.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                updatePasswordStrength();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                updatePasswordStrength();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                updatePasswordStrength();
            }
        });

        // Show Password
        JCheckBox showPassword =
                new JCheckBox("Show Password");

        showPassword.setBounds(65, 502, 160, 25);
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

        // Confirm Password
        JLabel confirmLabel =
                new JLabel("Confirm Password");

        confirmLabel.setBounds(65, 535, 300, 25);
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 14));
        confirmLabel.setForeground(Color.WHITE);
        panel.add(confirmLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setBounds(65, 563, 370, 35);
        confirmPasswordField.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );
        panel.add(confirmPasswordField);

        // Show Confirm Password
        JCheckBox showConfirmPassword =
                new JCheckBox("Show Confirm Password");

        showConfirmPassword.setBounds(65, 602, 210, 25);
        showConfirmPassword.setBackground(new Color(20, 30, 50));
        showConfirmPassword.setForeground(Color.WHITE);
        showConfirmPassword.setFocusPainted(false);
        panel.add(showConfirmPassword);

        showConfirmPassword.addActionListener(e -> {

            if (showConfirmPassword.isSelected()) {
                confirmPasswordField.setEchoChar((char) 0);
            } else {
                confirmPasswordField.setEchoChar('\u2022');
            }
        });

        // Register Button
        JButton registerButton = new JButton("CREATE ACCOUNT");
        registerButton.setBounds(65, 640, 370, 40);
        registerButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );
        registerButton.setBackground(new Color(0, 180, 220));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        panel.add(registerButton);

        registerButton.addActionListener(e -> registerUser());

        // Back to Login
        JButton loginButton =
                new JButton("Already have an account? Login");

        loginButton.setBounds(95, 690, 310, 25);
        loginButton.setFont(
                new Font("Arial", Font.PLAIN, 12)
        );
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(20, 30, 50));
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);
        panel.add(loginButton);

        loginButton.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        add(panel);
        setVisible(true);
    }

    // Password Strength Indicator
    private void updatePasswordStrength() {

        char[] password = passwordField.getPassword();

        if (password.length == 0) {

            passwordStrengthLabel.setText(
                    "Password strength: Not entered"
            );

            passwordStrengthLabel.setForeground(Color.LIGHT_GRAY);
            Arrays.fill(password, '\0');
            return;
        }

        int score = 0;

        boolean hasLower = false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char ch : password) {

            if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSpecial = true;
            }
        }

        if (hasLower) score++;
        if (hasUpper) score++;
        if (hasDigit) score++;
        if (hasSpecial) score++;

        if (password.length < 8 || score <= 1) {

            passwordStrengthLabel.setText(
                    "Password strength: WEAK"
            );

            passwordStrengthLabel.setForeground(Color.RED);

        } else if (score < 4) {

            passwordStrengthLabel.setText(
                    "Password strength: MEDIUM"
            );

            passwordStrengthLabel.setForeground(Color.ORANGE);

        } else {

            passwordStrengthLabel.setText(
                    "Password strength: STRONG"
            );

            passwordStrengthLabel.setForeground(Color.GREEN);
        }

        Arrays.fill(password, '\0');
    }

    // Password Hashing
    private String hashPassword(char[] password)
            throws Exception {

        byte[] salt = new byte[16];

        new SecureRandom().nextBytes(salt);

        int iterations = 600000;

        PBEKeySpec spec = new PBEKeySpec(
                password, salt, iterations, 256
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance(
                            "PBKDF2WithHmacSHA256"
                    );

            byte[] hash =
                    factory.generateSecret(spec).getEncoded();

            return iterations + ":" +
                    Base64.getEncoder().encodeToString(salt)
                    + ":" +
                    Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    // Registration Function
    private void registerUser() {

        String fullname = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();

        char[] password = passwordField.getPassword();
        char[] confirmPassword =
                confirmPasswordField.getPassword();

        try {

            // Empty Field Validation
            if (fullname.isEmpty()
                    || username.isEmpty()
                    || email.isEmpty()
                    || password.length == 0
                    || confirmPassword.length == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields!"
                );

                return;
            }

            // Email Validation
            if (!email.matches(
                    "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid email address!"
                );

                return;
            }

            // Password Length Validation
            if (password.length < 8) {

                JOptionPane.showMessageDialog(
                        this,
                        "Password must contain at least 8 characters!"
                );

                return;
            }

            // Confirm Password Validation
            if (!Arrays.equals(password, confirmPassword)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Passwords do not match!"
                );

                return;
            }

            // Hash Password
            String hashedPassword = hashPassword(password);

            // Database Connection
            try (Connection con = DBConnection.getConnection()) {

                if (con == null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Database connection failed!"
                    );

                    return;
                }

                // Check Existing Username or Email
                String checkQuery =
                        "SELECT id FROM users "
                        + "WHERE username = ? OR email = ?";

                try (PreparedStatement check =
                        con.prepareStatement(checkQuery)) {

                    check.setString(1, username);
                    check.setString(2, email);

                    try (ResultSet rs = check.executeQuery()) {

                        if (rs.next()) {

                            JOptionPane.showMessageDialog(
                                    this,
                                    "Username or Email already exists!"
                            );

                            return;
                        }
                    }
                }

                // Insert Registration Details
                String insertQuery =
                        "INSERT INTO users "
                        + "(fullname, username, email, password) "
                        + "VALUES (?, ?, ?, ?)";

                try (PreparedStatement pst =
                        con.prepareStatement(insertQuery)) {

                    pst.setString(1, fullname);
                    pst.setString(2, username);
                    pst.setString(3, email);
                    pst.setString(4, hashedPassword);

                    pst.executeUpdate();

                    JOptionPane.showMessageDialog(
        this,
        "Registration Successful! Please Login."
);

// Open Login Page
dispose();
new LoginFrame().setVisible(true);

                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + ex.getMessage()
            );

            ex.printStackTrace();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage()
            );

            ex.printStackTrace();

        } finally {

            Arrays.fill(password, '\0');
            Arrays.fill(confirmPassword, '\0');
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new RegistrationFrame()
        );
    }
}