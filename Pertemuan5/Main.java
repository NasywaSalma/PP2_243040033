
package Pertemuan5;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        BarangDAO dao = new BarangDAO();

        try {
            String nama = "Barang Uji Modul 12";

            // 1. Tambah barang
            int id = dao.tambah(nama, 4);
            System.out.println("ID Barang Baru: " + id);

            // 2. Baca semua barang
            System.out.println("\n=== DATA BARANG ===");
            tampilkan(dao.semua());

            // 3. Ubah stok menjadi 9
            dao.ubah(id, nama, 9);
            System.out.println("\nStok berhasil diubah menjadi 9");

            // 4. Simulasi rollback
            dao.simulasiRollback(id);
            System.out.println("\n=== SETELAH ROLLBACK ===");
            tampilkan(dao.semua());

            // 5. Hapus barang uji
            dao.hapus(id);
            System.out.println("\nBarang berhasil dihapus");

            // 6. Mencoba menghapus ID yang sama
/*try {
    dao.hapus(id);
    System.out.println("Penghapusan kedua berhasil");
} catch (Exception e) {
    System.out.println("Penghapusan kedua ditolak: " + e.getMessage());
}*/

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }

    private static void tampilkan(List<Object[]> data) {
        for (Object[] barang : data) {
            System.out.println(
                "ID: " + barang[0]
                + " | Nama: " + barang[1]
                + " | Stok: " + barang[2]
            );
        }
    }
}
