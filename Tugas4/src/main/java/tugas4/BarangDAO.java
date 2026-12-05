
package tugas4;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {

    // 1. MENAMPILKAN SEMUA DATA
    public List<Barang> semua() throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = """
            SELECT kode, nama, kategori, jumlah, harga
            FROM barang
            ORDER BY kode
            """;

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Barang barang = new Barang(
                    rs.getInt("kode"),
                    rs.getString("nama"),
                    rs.getString("kategori"),
                    rs.getInt("jumlah"),
                    rs.getBigDecimal("harga")
                );

                daftar.add(barang);
            }
        }

        return daftar;
    }

    // 2. MENAMBAHKAN DATA
    public void tambah(Barang barang) throws SQLException {

        String sql = """
            INSERT INTO barang
            (kode, nama, kategori, jumlah, harga)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, barang.getKode());
            ps.setString(2, barang.getNama());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getJumlah());
            ps.setBigDecimal(5, barang.getHarga());

            ps.executeUpdate();
        }
    }

    // 3. MENGUBAH DATA
    public void ubah(int kodeLama, Barang barang)
            throws SQLException {

        String sql = """
            UPDATE barang
            SET kode = ?, nama = ?, kategori = ?,
                jumlah = ?, harga = ?
            WHERE kode = ?
            """;

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, barang.getKode());
            ps.setString(2, barang.getNama());
            ps.setString(3, barang.getKategori());
            ps.setInt(4, barang.getJumlah());
            ps.setBigDecimal(5, barang.getHarga());
            ps.setInt(6, kodeLama);

            int hasil = ps.executeUpdate();

            if (hasil == 0) {
                throw new SQLException("Data barang tidak ditemukan.");
            }
        }
    }

    // 4. MENGHAPUS DATA
    public void hapus(int kode) throws SQLException {

        String sql = "DELETE FROM barang WHERE kode = ?";

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, kode);

            int hasil = ps.executeUpdate();

            if (hasil == 0) {
                throw new SQLException("Data barang tidak ditemukan.");
            }
        }
    }

    // 5. MENCARI DATA BERDASARKAN KODE ATAU NAMA
    public List<Barang> cari(String kataKunci)
            throws SQLException {

        List<Barang> daftar = new ArrayList<>();

        String sql = """
            SELECT kode, nama, kategori, jumlah, harga
            FROM barang
            WHERE CAST(kode AS CHAR) LIKE ?
               OR nama LIKE ?
            ORDER BY kode
            """;

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            String pola = "%" + kataKunci + "%";

            ps.setString(1, pola);
            ps.setString(2, pola);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    daftar.add(new Barang(
                        rs.getInt("kode"),
                        rs.getString("nama"),
                        rs.getString("kategori"),
                        rs.getInt("jumlah"),
                        rs.getBigDecimal("harga")
                    ));
                }
            }
        }

        return daftar;
    }
}
