package toko;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/db_kasir"; // Ubah sesuai nama DB kamu
    private static final String USERNAME = "root"; // Default untuk XAMPP
    private static final String PASSWORD = "kela"; // Ganti jika tidak kosong

    private static Connection connection = null;

    // Method untuk membuat koneksi jika belum ada
    public void connect() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver"); // Driver untuk MySQL 8+
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Koneksi ke database berhasil.");
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver JDBC tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Gagal koneksi ke database: " + e.getMessage());
        }
    }

    // Method untuk mengambil koneksi
    public Connection getConnection() {
        return connection;
    }
}
