package dao;

import config.DatabaseConnection;
import model.Barang;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    public BarangDAO() {
        createTable();
    }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS barang (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "nama VARCHAR(100) NOT NULL," +
                "kategori VARCHAR(100) NOT NULL," +
                "harga DOUBLE NOT NULL," +
                "stok INT NOT NULL" +
                ")";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Gagal membuat tabel: " + e.getMessage());
        }
    }


    public void insert(Barang b) {
        String sql = "INSERT INTO barang(nama,kategori,harga,stok) VALUES(?,?,?,?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, b.getNama());
            pst.setString(2, b.getKategori());
            pst.setDouble(3, b.getHarga());
            pst.setInt(4, b.getStok());
            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal insert: " + e.getMessage());
        }
    }

    public List<Barang> getAll() {
        List<Barang> list = new ArrayList<>();
        String sql = "SELECT * FROM barang";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Barang(
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getDouble("harga"),
                        rs.getInt("stok")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Database tidak dapat diakses!");
        }
        return list;
    }

    public void update(Barang b) {
        String sql = "UPDATE barang SET nama=?, kategori=?, harga=?, stok=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, b.getNama());
            pst.setString(2, b.getKategori());
            pst.setDouble(3, b.getHarga());
            pst.setInt(4, b.getStok());
            pst.setInt(5, b.getId());
            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal update: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM barang WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal hapus: " + e.getMessage());
        }
    }
}
