
import java.awt.*;
import java.sql.*;
import java.util.concurrent.ExecutionException;
import javax.swing.*;

public class Dashboard extends JFrame {
    JLabel lblTotalProduk, lblTotalTransaksi, lblTotalPenjualan;

    public Dashboard() {
        setTitle("CloverShop - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(75, 105, 77));
        sidebar.setPreferredSize(new Dimension(210, 600));
        sidebar.setLayout(new GridLayout(8, 1, 5, 5));

        JLabel logo = new JLabel("CloverShop", SwingConstants.CENTER);
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);
        sidebar.add(logo);

        JButton btnDashboard = new JButton("Dashboard");
        JButton btnProduk = new JButton("Kelola Produk");
        JButton btnTransaksi = new JButton("Transaksi");
        JButton btnLaporan = new JButton("Laporan");
        JButton btnLogout = new JButton("Logout");

        JButton[] buttons = {btnDashboard, btnProduk, btnTransaksi, btnLaporan, btnLogout};
        for (JButton button : buttons) {
            button.setBackground(new Color(95, 128, 96));
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            sidebar.add(button);
        }

        // Konten utama
        JPanel content = new JPanel(null);
        content.setBackground(new Color(242, 247, 239));

        JLabel judul = new JLabel("Dashboard");
        judul.setFont(new Font("Arial", Font.BOLD, 28));
        judul.setForeground(new Color(75, 105, 77));
        judul.setBounds(35, 30, 300, 40);
        content.add(judul);

        JLabel welcome = new JLabel("Selamat datang di CloverShop!");
        welcome.setFont(new Font("Arial", Font.PLAIN, 16));
        welcome.setBounds(35, 80, 400, 30);
        content.add(welcome);

        // Kartu informasi
        String[] namaKartu = {"Total Produk", "Total Transaksi", "Total Penjualan"};
        JLabel[] nilaiKartu = new JLabel[3];
        int x = 35;

        for (int i = 0; i < namaKartu.length; i++) {
            JPanel kartu = new JPanel(new GridLayout(2, 1));
            kartu.setBackground(Color.WHITE);
            kartu.setBounds(x, 150, 180, 110);

            JLabel nama = new JLabel(namaKartu[i], SwingConstants.CENTER);
            nilaiKartu[i] = new JLabel("Memuat...", SwingConstants.CENTER);
            nama.setFont(new Font("Arial", Font.PLAIN, 14));
            nilaiKartu[i].setFont(new Font("Arial", Font.BOLD, 23));
            nilaiKartu[i].setForeground(new Color(75, 105, 77));

            kartu.add(nama);
            kartu.add(nilaiKartu[i]);
            content.add(kartu);
            x += 205;
        }

        lblTotalProduk = nilaiKartu[0];
        lblTotalTransaksi = nilaiKartu[1];
        lblTotalPenjualan = nilaiKartu[2];

        // Aksi tombol
        btnDashboard.addActionListener(e -> tampilkanData());
        btnProduk.addActionListener(e -> new HalamanProduk());
        btnTransaksi.addActionListener(e -> new HalamanTransaksi());
        btnLaporan.addActionListener(e -> new Laporan());
        btnLogout.addActionListener(e -> {
            dispose();
            new Login();
        });

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        tampilkanData();
        setVisible(true);
    }
    // Mengambil data menggunakan Thread
    void tampilkanData() {
        new SwingWorker<int[], Void>() {
            protected int[] doInBackground() throws Exception {
                int[] data = new int[3];
                try (Connection conn = Koneksi.getKoneksi()) {
                    String[] sql = {
                        "SELECT COUNT(*) FROM produk",
                        "SELECT COUNT(*) FROM transaksi",
                        "SELECT COALESCE(SUM(total_harga), 0) FROM transaksi"
                    };
                    for (int i = 0; i < sql.length; i++) {
                        try (Statement st = conn.createStatement();
                             ResultSet rs = st.executeQuery(sql[i])) {
                            if (rs.next()) data[i] = rs.getInt(1);
                        }
                    }
                }
                return data;
            }
            protected void done() {
                try {
                    int[] data = get();
                    lblTotalProduk.setText(String.valueOf(data[0]));
                    lblTotalTransaksi.setText(String.valueOf(data[1]));
                    lblTotalPenjualan.setText("Rp" + data[2]);
                } catch (InterruptedException | ExecutionException e) {
                    lblTotalProduk.setText("-");
                    lblTotalTransaksi.setText("-");
                    lblTotalPenjualan.setText("-");
                    JOptionPane.showMessageDialog(Dashboard.this,
                        "Gagal mengambil data dashboard: " + e.getMessage());
                }
            }
        }.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Dashboard::new);
    }
}
