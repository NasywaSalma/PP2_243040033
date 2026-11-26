## Deskripsi Program
Program ini merupakan aplikasi Inventaris Barang sederhana yang dibuat menggunakan Java Swing. Aplikasi digunakan untuk memasukkan dan mengelola data barang melalui form dan menampilkannya dalam bentuk tabel (JTable).

Data barang terdiri dari kode, nama, kategori, jumlah, dan harga. Program juga menghitung nilai persediaan secara otomatis dengan rumus:

## Nilai Persediaan = Jumlah × Harga

Data disimpan sementara di dalam koleksi selama aplikasi berjalan. Data yang sudah dimasukkan tidak disimpan secara permanen, sehingga akan hilang ketika aplikasi ditutup.

## Isi Folder Proyek
Source code berada di dalam folder src/Pertemuan3 dan terdiri dari tiga file Java:
# 1. Barang.java
   Berisi class Barang untuk menyimpan data setiap barang, yaitu kode, nama, kategori, jumlah, dan harga. Class ini juga memiliki method untuk menghitung nilai persediaan.
# 2. BarangModel.java
   Berisi class BarangModel yang menggunakan AbstractTableModel. Class ini menghubungkan kumpulan objek Barang dengan komponen JTable, serta menyediakan proses tambah, ubah, dan hapus data.
# 3. DemoBarangTable.java
   Berisi tampilan aplikasi menggunakan Java Swing. Pada class ini terdapat form input, JTable, tombol Tambah, Ubah, Hapus, dan Bersihkan, serta proses validasi masukan.

## Kebutuhan untuk Menjalankan Program
- Java Development Kit (JDK) 17 atau versi yang lebih baru.
- IDE Java, misalnya Apache NetBeans, IntelliJ IDEA, atau Visual Studio Code.
- Jika menggunakan terminal, perintah java dan javac harus sudah dapat dijalankan.

## Cara Menjalankan Program melalui IDE
1. Ekstrak file ZIP proyek.
2. Buka IDE Java yang digunakan.
3. Buka atau buat proyek Java, kemudian masukkan folder src ke dalam proyek.
4. Pastikan ketiga file Java berada di dalam package Pertemuan3.
5. Buka file DemoBarangTable.java.
6. Jalankan file tersebut sebagai program utama (Run File).

## Cara Menjalankan Program melalui Terminal
Buka terminal pada folder utama proyek, kemudian jalankan perintah berikut:
javac -d out src/Pertemuan3/*.java
java -cp out Pertemuan3.DemoBarangTable
Jika proses kompilasi berhasil, jendela aplikasi Inventaris Barang akan tampil.
Fitur yang Tersedia
1. Tambah barang – memasukkan data barang baru ke dalam tabel.
2. Pilih barang – memilih salah satu baris pada JTable. Data barang yang dipilih akan ditampilkan kembali pada form.
3. Ubah barang – memperbarui data barang berdasarkan baris yang dipilih.
4. Hapus barang – menghapus barang yang dipilih setelah pengguna memberikan konfirmasi.
5. Bersihkan form – mengosongkan isian form dan membatalkan pilihan baris.
6. Perhitungan nilai persediaan – menghitung jumlah barang dikalikan harga barang.
7. Pengurutan tabel – mengurutkan data melalui header kolom JTable.
Validasi Masukan
Program melakukan beberapa pemeriksaan sebelum data ditambahkan atau diubah:
- Kode dan nama barang tidak boleh kosong.
- Kode barang tidak boleh sama dengan kode barang lain.
- Jumlah harus berupa bilangan bulat dan tidak boleh negatif.
- Harga harus berupa angka dan tidak boleh negatif.
- Tombol Ubah dan Hapus tidak akan memproses data jika belum ada baris yang dipilih.
Untuk input harga, gunakan angka tanpa pemisah ribuan. Pemisah desimal dapat menggunakan titik atau koma.

## Catatan Penggunaan JTable
JTable menggunakan BarangModel sebagai sumber data dan dapat melakukan pengurutan baris. Ketika pengguna memilih baris, program mengubah indeks baris tampilan (view row) menjadi indeks baris model menggunakan convertRowIndexToModel(). Hal ini dilakukan agar data yang diambil tetap sesuai meskipun urutan tabel sudah berubah karena proses sorting.

Sel pada tabel tidak dapat diedit secara langsung. Perubahan data dilakukan melalui form dengan tombol Tambah atau Ubah.
Data Awal
Saat program dijalankan, tabel langsung menampilkan 10 data barang contoh yang terdiri dari beberapa kategori, yaitu ATK, Elektronik, dan Peralatan. Data tersebut digunakan untuk membantu proses percobaan fitur aplikasi.