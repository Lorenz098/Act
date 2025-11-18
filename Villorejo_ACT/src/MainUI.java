import javax.swing.*;

public class MainUI extends JFrame {
    
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;
    private JButton loginButton;
    private JTextArea outputArea;

    PermissionManager pm = new PermissionManager();
    SecurityLayer sl = new SecurityLayer();

    public MainUI() {
        setTitle("Secure System Login");
        setSize(360, 430);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel userLbl = new JLabel("Username:");
        userLbl.setBounds(30, 30, 100, 20);
        add(userLbl);

        usernameField = new JTextField();
        usernameField.setBounds(130, 30, 180, 25);
        add(usernameField);

        JLabel passLbl = new JLabel("Password:");
        passLbl.setBounds(30, 80, 100, 20);
        add(passLbl);

        passwordField = new JPasswordField();
        passwordField.setBounds(130, 80, 180, 25);
        add(passwordField);

        JLabel roleLbl = new JLabel("Role:");
        roleLbl.setBounds(30, 130, 100, 20);
        add(roleLbl);

        roleBox = new JComboBox<>(new String[]{"student", "teacher", "admin"});
        roleBox.setBounds(130, 130, 180, 25);
        add(roleBox);

        loginButton = new JButton("Login");
        loginButton.setBounds(120, 180, 100, 30);
        add(loginButton);

        outputArea = new JTextArea();
        outputArea.setBounds(30, 230, 280, 140);
        outputArea.setEditable(false);
        add(outputArea);

        loginButton.addActionListener(e -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String role = roleBox.getSelectedItem().toString();

        if (!sl.passwordCheck(password)) {
            outputArea.setText("❌ Incorrect password!");
            return;
        }

        // Simulate 2FA prompt
        String code = JOptionPane.showInputDialog(this, "Enter 2FA Code:");
        if (!sl.twoFactorCheck(code)) {
            outputArea.setText("❌ 2FA Failed!");
            return;
        }

        User user = new User(username, role);
        String perms = pm.getPermissions(user.getRole());

        outputArea.setText(
                "✔ Login successful!\n" +
                "User: " + user.getUsername() + "\n" +
                "Role: " + user.getRole() + "\n" +
                "Permissions: " + perms + "\n\n"
        );

        // Intrusion detection
        String action = JOptionPane.showInputDialog(this, "Enter an action (ex. view, edit, delete):");

        if (sl.intrusionDetection(action) && !role.equals("admin")) {
            outputArea.append("⚠ Intrusion Detected! Action Blocked\n");
        } else {
            outputArea.append("✔ Action Allowed: " + action);
        }
    }

    public static void main(String[] args) {
        new MainUI().setVisible(true);
    }
}
