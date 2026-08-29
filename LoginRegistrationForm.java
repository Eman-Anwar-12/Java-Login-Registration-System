import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class LoginRegistrationForm extends JFrame {

    // Store registered users temporarily
    static HashMap<String, String> users = new HashMap<>();

    // Colors
    Color navy = new Color(30, 41, 59);
    Color purple = new Color(167, 139, 250);
    Color lightText = new Color(203, 213, 225);

    JTextField usernameField;
    JPasswordField passwordField;

    // Constructor
    public LoginRegistrationForm() {

        setTitle("Login & Registration System");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        showLoginForm();

        setVisible(true);
    }

    // ================= LOGIN FORM =================

    void showLoginForm() {

        JPanel panel = new JPanel();
        panel.setBackground(navy);
        panel.setLayout(null);

        // Title
        JLabel title = new JLabel("WELCOME BACK");
        title.setBounds(0, 45, 450, 40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        // Subtitle
        JLabel subtitle = new JLabel("Login to your account");
        subtitle.setBounds(0, 85, 450, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setForeground(lightText);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        // Username
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(55, 135, 330, 25);
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        usernameField = new JTextField();
        usernameField.setBounds(55, 160, 330, 40);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(55, 215, 330, 25);
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));

        passwordField = new JPasswordField();
        passwordField.setBounds(55, 240, 330, 40);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        // Login Button
        JButton loginButton = new JButton("LOGIN");
        loginButton.setBounds(55, 305, 330, 42);
        loginButton.setBackground(purple);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setFocusPainted(false);

        // Register Text
        JLabel registerText = new JLabel("Don't have an account?");
        registerText.setBounds(80, 370, 170, 25);
        registerText.setForeground(Color.WHITE);

        // Register Button
        JButton registerButton = new JButton("Register");
        registerButton.setBounds(245, 367, 100, 30);
        registerButton.setBackground(navy);
        registerButton.setForeground(purple);
        registerButton.setBorderPainted(false);
        registerButton.setFocusPainted(false);

        // Login Action
        loginButton.addActionListener(e -> loginUser());

        // Register Action
        registerButton.addActionListener(e -> showRegistrationForm());

        // Add components
        panel.add(title);
        panel.add(subtitle);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerText);
        panel.add(registerButton);

        setContentPane(panel);

        revalidate();
        repaint();
    }

    // ================= REGISTRATION FORM =================

    void showRegistrationForm() {

        JPanel panel = new JPanel();
        panel.setBackground(navy);
        panel.setLayout(null);

        // Title
        JLabel title = new JLabel("CREATE ACCOUNT");
        title.setBounds(0, 35, 450, 40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        // Subtitle
        JLabel subtitle = new JLabel("Register your new account");
        subtitle.setBounds(0, 75, 450, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setForeground(lightText);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        // Username
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(55, 120, 330, 25);
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JTextField newUsername = new JTextField();
        newUsername.setBounds(55, 145, 330, 40);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(55, 195, 330, 25);
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPasswordField newPassword = new JPasswordField();
        newPassword.setBounds(55, 220, 330, 40);

        // Confirm Password
        JLabel confirmLabel = new JLabel("Confirm Password");
        confirmLabel.setBounds(55, 270, 330, 25);
        confirmLabel.setForeground(Color.WHITE);
        confirmLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPasswordField confirmPassword = new JPasswordField();
        confirmPassword.setBounds(55, 295, 330, 40);

        // Register Button
        JButton registerButton = new JButton("REGISTER");
        registerButton.setBounds(55, 350, 330, 42);
        registerButton.setBackground(purple);
        registerButton.setForeground(Color.WHITE);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setFocusPainted(false);

        // Back Button
        JButton backButton = new JButton("← Back to Login");
        backButton.setBounds(140, 410, 170, 30);
        backButton.setBackground(navy);
        backButton.setForeground(purple);
        backButton.setBorderPainted(false);
        backButton.setFocusPainted(false);

        // Registration Action
        registerButton.addActionListener(e -> {

            String username = newUsername.getText();
            String password = new String(newPassword.getPassword());
            String confirm = new String(confirmPassword.getPassword());

            // Empty fields
            if (username.isEmpty() ||
                password.isEmpty() ||
                confirm.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill all fields.",
                        "Registration",
                        JOptionPane.WARNING_MESSAGE
                );

            }

            // Password checking
            else if (!password.equals(confirm)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Passwords do not match.",
                        "Registration",
                        JOptionPane.ERROR_MESSAGE
                );

            }

            // Username already exists
            else if (users.containsKey(username)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Username already exists.",
                        "Registration",
                        JOptionPane.ERROR_MESSAGE
                );

            }

            // Successful registration
            else {

                users.put(username, password);

                JOptionPane.showMessageDialog(
                        this,
                        "Registration successful!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                showLoginForm();
            }
        });

        // Back to Login
        backButton.addActionListener(e -> showLoginForm());

        // Add components
        panel.add(title);
        panel.add(subtitle);
        panel.add(usernameLabel);
        panel.add(newUsername);
        panel.add(passwordLabel);
        panel.add(newPassword);
        panel.add(confirmLabel);
        panel.add(confirmPassword);
        panel.add(registerButton);
        panel.add(backButton);

        setContentPane(panel);

        revalidate();
        repaint();
    }

    // ================= LOGIN FUNCTION =================

    void loginUser() {

        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (users.containsKey(username) &&
            users.get(username).equals(password)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!\nWelcome, " + username + "!",
                    "Login",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginRegistrationForm();
        });
    }
}