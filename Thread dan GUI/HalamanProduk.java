import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HalamanProduk extends JFrame {

    JTextField txtNama, txtKategori, txtHarga, txtStok;
    JTextArea txtDeskripsi;
    JTable tabel;
    DefaultTableModel model;

    public HalamanProduk() {
        setTitle("CloverShop - Kelola Produk");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(242, 247, 239));
        panel.setLayout(null);

        JLabel judul = new JLabel("Kelola Produk");
        judul.setFont(new Font("Arial", Font.BOLD, 26));
        judul.setForeground(new Color(75, 105, 77));
        judul.setBounds(30, 20, 300, 40);
        panel.add(judul);

        // Form produk
        JLabel nama = new JLabel("Nama Produk");
        nama.setBounds(30, 80, 120, 25);
        panel.add(nama);

        txtNama = new JTextField();
        txtNama.setBounds(150, 80, 200, 30);
        panel.add(txtNama);

        JLabel kategori = new JLabel("Kategori");
        kategori.setBounds(30, 120, 120, 25);
        panel.add(kategori);

        txtKategori = new JTextField();
        txtKategori.setBounds(150, 120, 200, 30);
        panel.add(txtKategori);

        JLabel harga = new JLabel("Harga");
        harga.setBounds(30, 160, 120, 25);
        panel.add(harga);

        txtHarga = new JTextField();
        txtHarga.setBounds(150, 160, 200, 30);
        panel.add(txtHarga);

        JLabel stok = new JLabel("Stok");
        stok.setBounds(30, 200, 120, 25);
        panel.add(stok);

        txtStok = new JTextField();
        txtStok.setBounds(150, 200, 200, 30);
        panel.add(txtStok);

        JLabel deskripsi = new JLabel("Deskripsi");
        deskripsi.setBounds(30, 240, 120, 25);
        panel.add(deskripsi);

        txtDeskripsi = new JTextArea();
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        scrollDeskripsi.setBounds(150, 240, 200, 60);
        panel.add(scrollDeskripsi);

        // Tombol
        JButton btnTambah = new JButton("Tambah");
        btnTambah.setBounds(30, 320, 100, 35);
        panel.add(btnTambah);

        JButton btnEdit = new JButton("Edit");
        btnEdit.setBounds(140, 320, 100, 35);
        panel.add(btnEdit);

        JButton btnHapus = new JButton("Hapus");
        btnHapus.setBounds(250, 320, 100, 35);
        panel.add(btnHapus);

        JButton btnBersih = new JButton("Bersihkan");
        btnBersih.setBounds(30, 365, 320, 35);
        panel.add(btnBersih);

        // Tabel produk
        String[] kolom = {
            "ID", "Nama Produk", "Kategori",
            "Harga", "Stok", "Deskripsi"
        };

        model = new DefaultTableModel(kolom, 0);
        tabel = new JTable(model);

        JScrollPane scrollTabel = new JScrollPane(tabel);
        scrollTabel.setBounds(380, 80, 480, 350);
        panel.add(scrollTabel);

        // Aksi tombol
        btnTambah.addActionListener(e -> tambahProduk());
        btnEdit.addActionListener(e -> editProduk());
        btnHapus.addActionListener(e -> hapusProduk());
        btnBersih.addActionListener(e -> bersihkanForm());

        tabel.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int baris = tabel.getSelectedRow();

                if (baris != -1) {
                    txtNama.setText(model.getValueAt(baris, 1).toString());
                    txtKategori.setText(model.getValueAt(baris, 2).toString());
                    txtHarga.setText(model.getValueAt(baris, 3).toString());
                    txtStok.setText(model.getValueAt(baris, 4).toString());
                    txtDeskripsi.setText(model.getValueAt(baris, 5).toString());
                }
            }
        });

        add(panel);

        tampilkanProduk();

        setVisible(true);
    }

    // Menampilkan produk menggunakan Thread
    void tampilkanProduk() {

        model.setRowCount(0);

        new SwingWorker<Void, Object[]>() {

            protected Void doInBackground() throws Exception {

                String sql = "SELECT * FROM produk";

                try (Connection conn = Koneksi.getKoneksi();
                     Statement st = conn.createStatement();
                     ResultSet rs = st.executeQuery(sql)) {

                    while (rs.next()) {

                        publish(new Object[]{
                            rs.getInt("id_produk"),
                            rs.getString("nama_produk"),
                            rs.getString("kategori"),
                            rs.getInt("harga"),
                            rs.getInt("stok"),
                            rs.getString("deskripsi")
                        });
                    }
                }

                return null;
            }
            protected void process(java.util.List<Object[]> data) {

                for (Object[] baris : data) {
                    model.addRow(baris);
                }
            }
            protected void done() {

                try {
                    get();

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Gagal menampilkan produk: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }
    // Menambahkan produk menggunakan Thread
    void tambahProduk() {

        String nama = txtNama.getText();
        String kategori = txtKategori.getText();
        String deskripsi = txtDeskripsi.getText();

        int harga, stok;

        try {
            harga = Integer.parseInt(txtHarga.getText());
            stok = Integer.parseInt(txtStok.getText());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Harga dan stok harus berupa angka!"
            );
            return;
        }
        new SwingWorker<Void, Void>() {
            protected Void doInBackground() throws Exception {

                String sql = "INSERT INTO produk "
                        + "(nama_produk, kategori, harga, stok, deskripsi) "
                        + "VALUES (?, ?, ?, ?, ?)";

                try (Connection conn = Koneksi.getKoneksi();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, nama);
                    ps.setString(2, kategori);
                    ps.setInt(3, harga);
                    ps.setInt(4, stok);
                    ps.setString(5, deskripsi);

                    ps.executeUpdate();
                }
                return null;
            }
            protected void done() {

                try {
                    get();

                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Produk berhasil ditambahkan!"
                    );

                    tampilkanProduk();
                    bersihkanForm();

                } catch (Exception e) {

                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Gagal menambahkan produk: " + e.getMessage()
                    );
                }
            }
        }.execute();
    }
    // Mengedit produk menggunakan Thread
    void editProduk() {

        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih produk yang ingin diedit!"
            );
            return;
        }
        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );
        String nama = txtNama.getText();
        String kategori = txtKategori.getText();
        String deskripsi = txtDeskripsi.getText();

        int harga, stok;

        try {
            harga = Integer.parseInt(txtHarga.getText());
            stok = Integer.parseInt(txtStok.getText());

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Harga dan stok harus berupa angka!"
            );
            return;
        }
        new SwingWorker<Void, Void>() {
            protected Void doInBackground() throws Exception {

                String sql = "UPDATE produk SET nama_produk=?, kategori=?, "
                        + "harga=?, stok=?, deskripsi=? WHERE id_produk=?";

                try (Connection conn = Koneksi.getKoneksi();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, nama);
                    ps.setString(2, kategori);
                    ps.setInt(3, harga);
                    ps.setInt(4, stok);
                    ps.setString(5, deskripsi);
                    ps.setInt(6, id);

                    ps.executeUpdate();
                }
                return null;
            }
            protected void done() {
                try {
                    get();

                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Produk berhasil diedit!"
                    );

                    tampilkanProduk();
                    bersihkanForm();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Gagal mengedit produk: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }
    // Menghapus produk menggunakan Thread
    void hapusProduk() {
        int baris = tabel.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(
                this, "Pilih produk yang ingin dihapus!"
            );
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus produk ini?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi != JOptionPane.YES_OPTION) return;

        int id = Integer.parseInt(
            model.getValueAt(baris, 0).toString()
        );
        new SwingWorker<Void, Void>() {
            protected Void doInBackground() throws Exception {
                String sql = "DELETE FROM produk WHERE id_produk=?";
                try (Connection conn = Koneksi.getKoneksi();
                     PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, id);
                    ps.executeUpdate();
                }
                return null;
            }
            protected void done() {

                try {
                    get();

                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Produk berhasil dihapus!"
                    );

                    tampilkanProduk();
                    bersihkanForm();
                } catch (Exception e) {

                    JOptionPane.showMessageDialog(
                        HalamanProduk.this,
                        "Gagal menghapus produk: " + e.getMessage()
                    );
                }
            }

        }.execute();
    }
    // Membersihkan form
    void bersihkanForm() {
        txtNama.setText("");
        txtKategori.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        txtDeskripsi.setText("");

        tabel.clearSelection();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HalamanProduk::new);
    }
}