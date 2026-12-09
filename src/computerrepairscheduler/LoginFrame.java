
package computerrepairscheduler;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginFrame() {
        setTitle("Computer Repair Scheduler - Login");
        setSize(380, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        JLabel title = new JLabel(
                "COMPUTER REPAIR SCHEDULER",
                SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        JButton btnLogin = new JButton("LOGIN");

        panel.add(title);
        panel.add(new JLabel("Username:"));
        panel.add(txtUsername);
        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);

        add(panel, BorderLayout.CENTER);
        add(btnLogin, BorderLayout.SOUTH);

        btnLogin.addActionListener(e -> login());

        getRootPane().setDefaultButton(btnLogin);
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = new String(
                txtPassword.getPassword());

        if (username.equals("admin")
                && password.equals("admin123")) {

            JOptionPane.showMessageDialog(
                    this, "Login successful!");

            dispose();

            NewJFrame scheduler = new NewJFrame();
            scheduler.setLocationRelativeTo(null);
            scheduler.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Incorrect username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);

            txtPassword.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
