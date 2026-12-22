import java.awt.*;
import java.sql.*;
import java.util.concurrent.ExecutionException;
import javax.swing.*;

public class Login extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;

    public Login() {
        setTitle("CloverShop - Login");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(242, 247, 239));
        panel.setLayout(null);

        JLabel judul = new JLabel("CloverShop");
        judul.setFont(new Font("Serif", Font.BOLD, 32));
        judul.setForeground(new Color(75, 105, 77));
        judul.setBounds(95, 40, 250, 45);
        panel.add(judul);

        JLabel subjudul = new JLabel("Welcome to CloverShop!");
        subjudul.setFont(new Font("Arial", Font.PLAIN, 14));
        subjudul.setBounds(112, 85, 200, 25);
        panel.add(subjudul);

        JLabel username = new JLabel("Username");
        username.setBounds(55, 145, 100, 25);
        panel.add(username);

        txtUsername = new JTextField();
        txtUsername.setBounds(55, 175, 275, 35);
        panel.add(txtUsername);

        JLabel password = new JLabel("Password");
        password.setBounds(55, 225, 100, 25);
        panel.add(password);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(55, 255, 275, 35);
        panel.add(txtPassword);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(55, 320, 275, 40);
        btnLogin.setBackground(new Color(104, 139, 105));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        panel.add(btnLogin);

        btnLogin.addActionListener(e -> login());

        add(panel);
        setVisible(true);
    }
    void login() {

        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        btnLogin.setEnabled(false);
        btnLogin.setText("Memproses...");

        new SwingWorker<Boolean, Void>() {

            protected Boolean doInBackground() throws Exception {

                String sql = "SELECT * FROM admin "
                        + "WHERE username = ? AND password = ?";

                try (Connection conn = Koneksi.getKoneksi()) {

                    try (PreparedStatement ps = conn.prepareStatement(sql)) {

                        ps.setString(1, username);
                        ps.setString(2, password);

                        try (ResultSet rs = ps.executeQuery()) {
                            return rs.next();
                        }
                    }
                }
            }
            protected void done() {
                btnLogin.setEnabled(true);
                btnLogin.setText("LOGIN");
                try {

                    if (get()) {
                        JOptionPane.showMessageDialog(
                            Login.this,
                            "Login berhasil! Selamat datang di CloverShop."
                        );
                        dispose();
                        new Dashboard();

                    } else {
                        JOptionPane.showMessageDialog(
                            Login.this,
                            "Username atau password salah!"
                        );
                    }
                } catch (InterruptedException | ExecutionException e) {

                    Throwable sebab = e.getCause() != null
                            ? e.getCause() : e;
                    JOptionPane.showMessageDialog(
                        Login.this,
                        "Terjadi kesalahan: " + sebab.getMessage()
                    );
                }
            }

        }.execute();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}