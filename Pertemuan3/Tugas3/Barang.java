package Pertemuan3.Tugas3;

import java.math.BigDecimal;

public class Barang {
    private final String kode;
    private final String nama;
    private final String kategori;
    private final int jumlah;
    private final BigDecimal harga;

    public Barang(String kode, String nama, String kategori, int jumlah, BigDecimal harga) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang wajib diisi.");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama barang wajib diisi.");
        }
        if (kategori == null || kategori.trim().isEmpty()) {
            throw new IllegalArgumentException("Kategori wajib dipilih.");
        }
        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah tidak boleh negatif.");
        }
        if (harga == null || harga.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif.");
        }

        this.kode = kode.trim();
        this.nama = nama.trim();
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public String getKode() { return kode; }
    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public int getJumlah() { return jumlah; }
    public BigDecimal getHarga() { return harga; }

    public BigDecimal getNilaiPersediaan() {
        return harga.multiply(BigDecimal.valueOf(jumlah));
    }
}
