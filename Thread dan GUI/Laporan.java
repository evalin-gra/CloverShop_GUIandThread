import java.awt.*;
import java.sql.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Laporan extends JFrame {

    JTable tabel;
    DefaultTableModel model;
    JLabel lblTotalTransaksi, lblTotalPenjualan;

    public Laporan() {
        setTitle("CloverShop - Laporan Penjualan");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(242, 247, 239));

        JLabel judul = new JLabel("Laporan Penjualan");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(75, 105, 77));
        judul.setBounds(30, 20, 350, 40);
        add(judul);

        // Informasi laporan
        JPanel panelTotal = new JPanel();
        panelTotal.setBackground(Color.WHITE);
        panelTotal.setBounds(30, 85, 350, 90);
        panelTotal.setLayout(new GridLayout(2, 1));

        lblTotalTransaksi = new JLabel("Total Transaksi: 0");
        lblTotalTransaksi.setFont(new Font("Arial", Font.BOLD, 16));

        lblTotalPenjualan = new JLabel("Total Penjualan: Rp0");
        lblTotalPenjualan.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotalPenjualan.setForeground(new Color(75, 105, 77));

        panelTotal.add(lblTotalTransaksi);
        panelTotal.add(lblTotalPenjualan);

        add(panelTotal);

        // Tabel laporan
        String[] kolom = {
            "ID Transaksi", "Tanggal", "Total Harga"
        };

        model = new DefaultTableModel(kolom, 0);
        tabel = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(30, 210, 770, 230);
        add(scroll);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.setBounds(30, 460, 120, 35);
        add(btnRefresh);

        btnRefresh.addActionListener(e -> tampilkanLaporan());

        tampilkanLaporan();

        setVisible(true);
    }

    // Menampilkan laporan menggunakan Thread
    void tampilkanLaporan() {

        model.setRowCount(0);

        new SwingWorker<Void, Object[]>() {

            int jumlahTransaksi = 0;
            int totalPenjualan = 0;

            protected Void doInBackground() throws Exception {

                String sql = "SELECT * FROM transaksi ORDER BY tanggal DESC";

                try (Connection conn = Koneksi.getKoneksi();
                     Statement st = conn.createStatement();
                     ResultSet rs = st.executeQuery(sql)) {

                    while (rs.next()) {

                        int total = rs.getInt("total_harga");

                        publish(new Object[]{
                            rs.getInt("id_transaksi"),
                            rs.getTimestamp("tanggal"),
                            total
                        });

                        jumlahTransaksi++;
                        totalPenjualan += total;
                    }
                }

                return null;
            }

            protected void process(List<Object[]> data) {

                for (Object[] baris : data) {
                    model.addRow(baris);
                }
            }

            protected void done() {

                try {

                    get();

                    lblTotalTransaksi.setText(
                        "Total Transaksi: " + jumlahTransaksi
                    );

                    lblTotalPenjualan.setText(
                        "Total Penjualan: Rp" + totalPenjualan
                    );

                } catch (Exception e) {

                    JOptionPane.showMessageDialog(
                        Laporan.this,
                        "Gagal menampilkan laporan: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Laporan::new);
    }
}