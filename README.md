# CloverShop_GUIandThread
# 🌿 CloverShop
### Aplikasi Penjualan Berbasis GUI dan Multithreading

<p align="center">
  **Dikembangkan oleh Evalinda Gracia Faozi**<br>
  NIM: F1D02510048
</p>

<p align="center">
  Aplikasi penjualan berbasis Java yang menerapkan Graphical User Interface (GUI) dan Multithreading untuk menghasilkan aplikasi yang interaktif dan responsif.
</p>

---

## 🍀 Tentang Project

**CloverShop** merupakan aplikasi penjualan berbasis desktop yang dikembangkan menggunakan bahasa pemrograman Java. Project ini berfokus pada penerapan **Graphical User Interface (GUI)** dan **Multithreading** dalam pengembangan aplikasi.

GUI digunakan untuk membangun tampilan aplikasi yang interaktif dan memudahkan pengguna dalam mengakses berbagai fitur. Sementara itu, Multithreading diterapkan untuk menjalankan proses tertentu, seperti pengambilan dan pengolahan data dari database, di background tanpa mengganggu responsivitas tampilan aplikasi.

## ✨ Fitur Aplikasi

| Fitur | Deskripsi |
|---|---|
| 🔐 Login | Halaman autentikasi untuk admin. |
| 🏡 Dashboard | Menampilkan ringkasan jumlah produk, transaksi, dan total penjualan. |
| 📦 Kelola Produk | Menambah, mengubah, menghapus, dan melihat data produk. |
| 🛒 Transaksi | Melakukan pembelian dan menghitung total transaksi. |
| 📊 Laporan | Menampilkan riwayat dan ringkasan penjualan. |

## 💻 Penerapan GUI

Penerapan GUI pada CloverShop menggunakan **Java Swing** untuk membangun komponen antarmuka, seperti:

- `JFrame` – Membuat jendela aplikasi.
- `JPanel` – Mengatur tata letak komponen.
- `JLabel` – Menampilkan teks dan informasi.
- `JButton` – Menjalankan aksi berdasarkan interaksi pengguna.
- `JTextField` – Menerima input data.
- `JTable` – Menampilkan data dalam bentuk tabel.
- `JComboBox` – Menyediakan pilihan data.

## ⚡ Penerapan Multithreading

Multithreading diterapkan menggunakan **SwingWorker** untuk menjalankan proses database di background thread sehingga proses tersebut tidak menghambat Event Dispatch Thread (EDT) yang bertanggung jawab terhadap tampilan GUI.

Penerapannya meliputi:

- Mengambil data dari database secara asynchronous.
- Menjalankan proses login tanpa membuat tampilan aplikasi macet.
- Memuat informasi dari database di background.
- Memperbarui tampilan setelah proses selesai menggunakan method `done()`.

Dengan penerapan ini, aplikasi tetap dapat merespons interaksi pengguna selama proses pengolahan data berlangsung.

## 🛠️ Teknologi yang Digunakan

- **Java** – Bahasa pemrograman utama.
- **Java Swing** – Membuat tampilan antarmuka aplikasi.
- **SwingWorker** – Menjalankan proses di background.
- **MySQL** – Menyimpan dan mengelola data.
- **XAMPP** – Menjalankan database lokal.
- **JDBC** – Menghubungkan aplikasi Java dengan MySQL.

## 🗄️ Struktur Database

Database yang digunakan bernama `clovershop`, dengan beberapa tabel utama:

| Nama Tabel | Keterangan |
|---|---|
| `admin` | Menyimpan data akun admin. |
| `produk` | Menyimpan informasi produk. |
| `transaksi` | Menyimpan data transaksi penjualan. |
| `detail_transaksi` | Menyimpan rincian produk dalam setiap transaksi. |

## 📸 Tampilan Aplikasi

Berikut beberapa tampilan antarmuka aplikasi CloverShop:

- **Halaman Login** – Halaman untuk autentikasi admin.
- **Halaman Dashboard** – Menampilkan ringkasan informasi penjualan.
- **Halaman Kelola Produk** – Mengelola data produk.
- **Halaman Transaksi** – Melakukan pencatatan transaksi.
- **Halaman Laporan** – Menampilkan laporan penjualan.

---

<p align="center">
  🌱 **CloverShop**<br>
  <i>Antarmuka Interaktif, Performa Responsif.</i>
</p>
