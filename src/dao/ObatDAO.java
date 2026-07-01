package dao;

import model.Obat;
import util.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ObatDAO {

    public List<Obat> getAll() {
        List<Obat> list = new ArrayList<>();
        String sql = "SELECT * FROM obat ORDER BY kode ASC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Obat o = new Obat(
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("jenis"),
                    rs.getInt("stok"),
                    rs.getBigDecimal("harga"),
                    rs.getDate("kadaluarsa")
                );
                list.add(o);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data: " + e.getMessage());
        }
        return list;
    }

    public Obat getByKode(String kode) {
        String sql = "SELECT * FROM obat WHERE kode = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Obat(
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("jenis"),
                    rs.getInt("stok"),
                    rs.getBigDecimal("harga"),
                    rs.getDate("kadaluarsa")
                );
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data: " + e.getMessage());
        }
        return null;
    }

    public boolean tambah(Obat o) {
        String sql = "INSERT INTO obat (kode, nama, jenis, stok, harga, kadaluarsa) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getKode());
            ps.setString(2, o.getNama());
            ps.setString(3, o.getJenis());
            ps.setInt(4, o.getStok());
            ps.setBigDecimal(5, o.getHarga());
            ps.setDate(6, new java.sql.Date(o.getKadaluarsa().getTime()));
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal tambah data: " + e.getMessage());
            return false;
        }
    }

    public boolean update(Obat o) {
        String sql = "UPDATE obat SET nama=?, jenis=?, stok=?, harga=?, kadaluarsa=? WHERE kode=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getNama());
            ps.setString(2, o.getJenis());
            ps.setInt(3, o.getStok());
            ps.setBigDecimal(4, o.getHarga());
            ps.setDate(5, new java.sql.Date(o.getKadaluarsa().getTime()));
            ps.setString(6, o.getKode());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal update data: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus(String kode) {
        String sql = "DELETE FROM obat WHERE kode = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kode);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal hapus data: " + e.getMessage());
            return false;
        }
    }
}
