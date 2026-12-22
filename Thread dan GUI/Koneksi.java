import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {

    public static Connection getKoneksi() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/clovershop";
        String user = "root";
        String password = "";

        Connection koneksi = DriverManager.getConnection(url, user, password);

        System.out.println("Berhasil terhubung ke database CloverShop!");

        return koneksi;
    }

    public static void main(String[] args) {
        try (Connection koneksi = getKoneksi()) {
            // Tes koneksi saja
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}