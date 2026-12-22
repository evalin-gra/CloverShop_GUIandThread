import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HalamanTransaksi extends JFrame {

    JComboBox<String> cmbProduk;
    JTextField txtHarga, txtJumlah;
    JTable tabel;
    DefaultTableModel model;
    JLabel lblTotal;

    int total = 0;

    public HalamanTransaksi() {
        setTitle("CloverShop - Transaksi");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(242, 247, 239));

        JLabel judul = new JLabel("Transaksi Penjualan");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(75, 105, 77));
        judul.setBounds(30, 20, 350, 40);
        add(judul);

        JLabel produk = new JLabel("Pilih Produk");
        produk.setBounds(30, 90, 120, 25);
        add(produk);

        cmbProduk = new JComboBox<>();
        cmbProduk.setBounds(150, 90, 220, 30);
        add(cmbProduk);

        JLabel harga = new JLabel("Harga");
        harga.setBounds(30, 135, 120, 25);
        add(harga);

        txtHarga = new JTextField();
        txtHarga.setBounds(150, 135, 220, 30);
        txtHarga.setEditable(false);
        add(txtHarga);

        JLabel jumlah = new JLabel("Jumlah");
        jumlah.setBounds(30, 180, 120, 25);
        add(jumlah);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(150, 180, 220, 30);
        add(txtJumlah);

        JButton btnTambah = new JButton("Tambah");
        btnTambah.setBounds(150, 225, 100, 35);
        add(btnTambah);

        // Tabel transaksi
        String[] kolom = {
            "ID Produk", "Nama Produk", "Harga", "Jumlah", "Subtotal"
        };
        model = new DefaultTableModel(kolom, 0);
        tabel = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(400, 90, 410, 250);
        add(scroll);

        lblTotal = new JLabel("Total: Rp0");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 20));
        lblTotal.setForeground(new Color(75, 105, 77));
        lblTotal.setBounds(400, 360, 300, 35);
        add(lblTotal);

        JButton btnSimpan = new JButton("Simpan Transaksi");
        btnSimpan.setBounds(400, 420, 180, 40);
        add(btnSimpan);

        JButton btnHapus = new JButton("Hapus Item");
        btnHapus.setBounds(590, 420, 150, 40);
        add(btnHapus);

        cmbProduk.addActionListener(e -> tampilkanHarga());

        btnTambah.addActionListener(e -> tambahItem());

        btnSimpan.addActionListener(e -> simpanTransaksi());

        btnHapus.addActionListener(e -> hapusItem());

        tampilkanProduk();
        setVisible(true);
    }
    void tampilkanProduk() {

        cmbProduk.removeAllItems();

        new SwingWorker<List<String>, Void>() {

            protected List<String> doInBackground() throws Exception {

                List<String> daftarProduk = new ArrayList<>();

                String sql = "SELECT nama_produk FROM produk WHERE stok > 0";

                try (Connection conn = Koneksi.getKoneksi();
                     Statement st = conn.createStatement();
                     ResultSet rs = st.executeQuery(sql)) {

                    while (rs.next()) {
                        daftarProduk.add(rs.getString("nama_produk"));
                    }
                }
                return daftarProduk;
            }
            protected void done() {

                try {
                    List<String> daftarProduk = get();

                    for (String nama : daftarProduk) {
                        cmbProduk.addItem(nama);
                    }

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        HalamanTransaksi.this,
                        "Gagal menampilkan produk: " + e.getMessage()
                    );
                }
            }
        }.execute();
    }
    // Menampilkan harga menggunakan Thread
    void tampilkanHarga() {
        String nama = (String) cmbProduk.getSelectedItem();
        if (nama == null) {
            txtHarga.setText("");
            return;
        }
        new SwingWorker<String, Void>() {
            protected String doInBackground() throws Exception {
                String sql = "SELECT harga FROM produk WHERE nama_produk=?";
                try (Connection conn = Koneksi.getKoneksi();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, nama);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            return rs.getString("harga");
                        }
                    }
                }
                return null;
            }
            protected void done() {
                try {
                    String harga = get();
                    // Memastikan produk yang dipilih belum berubah
                    if (nama.equals(cmbProduk.getSelectedItem())) {
                        txtHarga.setText(harga == null ? "" : harga);
                    }
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        HalamanTransaksi.this,
                        "Gagal mengambil harga: " + e.getMessage()
                    );
                }
            }
        }.execute();
    }
    void tambahItem() {
        try {
            String nama = (String) cmbProduk.getSelectedItem();
            if (nama == null) {
                JOptionPane.showMessageDialog(this, "Belum ada produk!");
                return;
            }
            int harga = Integer.parseInt(txtHarga.getText());
            int jumlah = Integer.parseInt(txtJumlah.getText());
            if (jumlah <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Jumlah harus lebih dari 0!"
                );
                return;
            }
            new SwingWorker<Object[], Void>() {
                protected Object[] doInBackground() throws Exception {
                    String sql = "SELECT id_produk, stok FROM produk "
                            + "WHERE nama_produk=?";
                    try (Connection conn = Koneksi.getKoneksi();
                         PreparedStatement ps = conn.prepareStatement(sql)) {

                        ps.setString(1, nama);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (rs.next()) {

                                int id = rs.getInt("id_produk");
                                int stok = rs.getInt("stok");

                                if (jumlah > stok) {
                                    throw new SQLException(
                                        "Stok tidak mencukupi!"
                                    );
                                }
                                int subtotal = harga * jumlah;
                                return new Object[]{
                                    id, nama, harga, jumlah, subtotal
                                };
                            }
                        }
                    }
                    throw new SQLException("Produk tidak ditemukan!");
                }
                protected void done() {
                    try {
                        Object[] data = get();

                        model.addRow(data);

                        int subtotal = (int) data[4];

                        total += subtotal;

                        lblTotal.setText("Total: Rp" + total);

                        txtJumlah.setText("");

                    } catch (Exception e) {

                        Throwable sebab = e.getCause() != null
                                ? e.getCause() : e;

                        JOptionPane.showMessageDialog(
                            HalamanTransaksi.this,
                            "Gagal menambahkan item: " + sebab.getMessage()
                        );
                    }
                }
            }.execute();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Masukkan jumlah yang benar!"
            );
        }
    }
    void hapusItem() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih item yang ingin dihapus!"
            );
            return;
        }
        int subtotal = Integer.parseInt(
            model.getValueAt(baris, 4).toString()
        )
        total -= subtotal;
        model.removeRow(baris);
        lblTotal.setText("Total: Rp" + total);
    }
    // Menyimpan transaksi menggunakan Thread
    void simpanTransaksi() {

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(
                this, "Belum ada produk dalam transaksi!"
            );
            return;
        }

        int totalTransaksi = total;

        // Mengambil data tabel sebelum Thread dijalankan
        Object[][] dataTransaksi = new Object[model.getRowCount()][3];

        for (int i = 0; i < model.getRowCount(); i++) {

            dataTransaksi[i][0] = model.getValueAt(i, 0);
            dataTransaksi[i][1] = model.getValueAt(i, 3);
            dataTransaksi[i][2] = model.getValueAt(i, 4);
        }
        new SwingWorker<Void, Void>() {

            protected Void doInBackground() throws Exception {

                try (Connection conn = Koneksi.getKoneksi()) {

                    conn.setAutoCommit(false);

                    try {
                        // Menyimpan transaksi utama
                        String sql = "INSERT INTO transaksi "
                                + "(total_harga) VALUES (?)";

                        int idTransaksi;

                        try (PreparedStatement ps = conn.prepareStatement(
                                sql, Statement.RETURN_GENERATED_KEYS)) {

                            ps.setInt(1, totalTransaksi);

                            ps.executeUpdate();

                            try (ResultSet rs = ps.getGeneratedKeys()) {

                                if (!rs.next()) {
                                    throw new SQLException(
                                        "ID transaksi gagal dibuat!"
                                    );
                                }

                                idTransaksi = rs.getInt(1);
                            }
                        }
                        // Menyimpan detail transaksi
                        String sqlDetail = "INSERT INTO detail_transaksi "
                                + "(id_transaksi, id_produk, jumlah, subtotal) "
                                + "VALUES (?, ?, ?, ?)";

                        // Mengurangi stok produk
                        String sqlStok = "UPDATE produk "
                                + "SET stok = stok - ? "
                                + "WHERE id_produk = ? AND stok >= ?";
                        try (PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                             PreparedStatement psStok = conn.prepareStatement(sqlStok)) {

                            for (Object[] data : dataTransaksi) {
                                int idProduk = Integer.parseInt(
                                    data[0].toString()
                                );
                                int jumlah = Integer.parseInt(
                                    data[1].toString()
                                );
                                int subtotal = Integer.parseInt(
                                    data[2].toString()
                                );
                                // Mengurangi stok
                                psStok.setInt(1, jumlah);
                                psStok.setInt(2, idProduk);
                                psStok.setInt(3, jumlah);

                                if (psStok.executeUpdate() == 0) {
                                    throw new SQLException(
                                        "Stok produk tidak mencukupi!"
                                    );
                                }
                                // Menyimpan detail transaksi
                                psDetail.setInt(1, idTransaksi);
                                psDetail.setInt(2, idProduk);
                                psDetail.setInt(3, jumlah);
                                psDetail.setInt(4, subtotal);

                                psDetail.executeUpdate();
                            }
                        }
                        // Menyimpan seluruh perubahan
                        conn.commit();

                    } catch (Exception e) {
                        conn.rollback();
                        throw e;
                    }
                }
                return null;
            }
            protected void done() {
                try {
                    get();

                    JOptionPane.showMessageDialog(
                        HalamanTransaksi.this,
                        "Transaksi berhasil disimpan!"
                    );
                    model.setRowCount(0);
                    total = 0;

                    lblTotal.setText("Total: Rp0");

                    txtHarga.setText("");
                    txtJumlah.setText("");
                    tampilkanProduk();

                } catch (Exception e) {

                    Throwable sebab = e.getCause() != null
                            ? e.getCause() : e;

                    JOptionPane.showMessageDialog(
                        HalamanTransaksi.this,
                        "Transaksi gagal: " + sebab.getMessage()
                    );
                }
            }
        }.execute();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HalamanTransaksi::new);
    }
}