# CloverShop_GUIandThread
# # 🍀 CloverShop 🍀

**Aplikasi Penjualan | Latihan Materi GUI dan Multithreading pada Java**

| **Nama Pengembang**       | **NIM**         |
| ------------------------- | --------------- |
| **EVALINDA GRACIA FAOZI** | **F1D02510048** |

🌿 Java Swing • 🧵 SwingWorker • MySQL • JDBC

---

## Tentang Project 

**CloverShop** merupakan aplikasi penjualan berbasis desktop yang dikembangkan menggunakan bahasa pemrograman Java. Project ini dibuat sebagai penerapan materi **Graphical User Interface (GUI)** dan **Multithreading**.

GUI digunakan untuk membangun tampilan aplikasi yang interaktif dan memudahkan pengguna dalam mengakses berbagai fitur. Sementara itu, Multithreading diterapkan untuk menjalankan proses tertentu di background agar aplikasi tetap responsif saat melakukan pengolahan data.

## ✨ Fitur Aplikasi

| Fitur            | Deskripsi                                                            |
| ---------------- | -------------------------------------------------------------------- |
| 🔐 Login         | Halaman autentikasi admin.                                           |
| 🏡 Dashboard     | Menampilkan ringkasan jumlah produk, transaksi, dan total penjualan. |
| 📦 Kelola Produk | Menambah, mengubah, menghapus, dan melihat data produk.              |
| 🛒 Transaksi     | Melakukan pembelian dan menghitung total transaksi.                  |
| 📊 Laporan       | Menampilkan riwayat dan ringkasan penjualan.                         |

## 💻 Penerapan GUI

Penerapan GUI pada CloverShop menggunakan **Java Swing** untuk membangun komponen antarmuka, seperti:

- `JFrame` – Membuat jendela aplikasi.
- `JPanel` – Mengatur tata letak komponen.
- `JLabel` – Menampilkan teks dan informasi.
- `JButton` – Menjalankan aksi berdasarkan interaksi pengguna.
- `JTextField` – Menerima input data.
- `JTable` – Menampilkan data dalam bentuk tabel.
- `JComboBox` – Menyediakan pilihan data.

## 🧵 Penerapan Multithreading

Multithreading diterapkan menggunakan **SwingWorker** untuk menjalankan proses database di background thread agar tidak menghambat responsivitas tampilan aplikasi.

Penerapannya meliputi:

- Mengambil data dari database secara asynchronous.
- Menjalankan proses login di background.
- Memuat informasi dari database tanpa membuat tampilan macet.
- Memperbarui tampilan setelah proses selesai menggunakan method `done()`.

## 🛠️ Teknologi yang Digunakan

| Teknologi   | Kegunaan                          |
| ----------- | --------------------------------- |
| Java        | Bahasa pemrograman utama.         |
| Java Swing  | Membuat tampilan antarmuka.       |
| SwingWorker | Menjalankan proses di background. |
| MySQL       | Menyimpan dan mengelola data.     |
| XAMPP       | Menjalankan database lokal.       |
| JDBC        | Menghubungkan Java dengan MySQL.  |

## 🗄️ Struktur Database

Database yang digunakan bernama `clovershop`, dengan tabel utama:

| Nama Tabel         | Keterangan                                |
| ------------------ | ----------------------------------------- |
| `admin`            | Menyimpan data akun admin.                |
| `produk`           | Menyimpan informasi produk.               |
| `transaksi`        | Menyimpan data transaksi penjualan.       |
| `detail_transaksi` | Menyimpan rincian produk dalam transaksi. |

## 📸 Tampilan Aplikasi

### 🔐 Halaman Login
![Halaman Login](Clover/Login.png)

### 🏡 Dashboard
![Dashboard](Clover/Dashboard.png)

### 📦 Kelola Produk
![Kelola Produk](Clover/KelolaProduk.png)

### 🛒 Transaksi Penjualan
![Transaksi Penjualan](Clover/Transaksi.png)

### 📊 Laporan Penjualan
![Laporan Penjualan](Clover/LaporanPenjualan.png)

---

<p align="center">
  🍀 **CloverShop**<br>
  <i>Belajar GUI, Menerapkan Thread, Membangun Aplikasi.</i>
</p>

---

<p align="center">
  🌱 **CloverShop**<br>
  <i>Antarmuka Interaktif, Performa Responsif.</i>
</p>
