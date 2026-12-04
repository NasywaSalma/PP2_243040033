
package p2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        int ambang = 10;

        String sql = "SELECT nama, stok FROM barang "
                   + "WHERE stok < ? ORDER BY id";

        try (Connection c = Db.buka();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, ambang);

            try (ResultSet rs = ps.executeQuery()) {

                boolean ditemukan = false;

                while (rs.next()) {
                    ditemukan = true;

                    System.out.println(
                        rs.getString("nama") + " | "
                        + rs.getInt("stok")
                    );
                }

                if (!ditemukan) {
                    System.out.println(
                        "Tidak ada barang di bawah ambang."
                    );
                }
            }

                } catch (IllegalStateException e) {
            System.err.println(e.getMessage());
        } catch (SQLException e) {
            System.err.println(
                "Query gagal; SQLState=" + e.getSQLState()
            );
        }
    }
}
