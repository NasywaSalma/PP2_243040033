
package tugas4;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;

public class DemoBarangTable extends JFrame {

    private final BarangModel model = new BarangModel();
    private final BarangDAO dao = new BarangDAO();

    private final JTable table = new JTable(model);

    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JTextField txtJumlah = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtCari = new JTextField(20);

    private final JComboBox<String> cmbKategori = new JComboBox<>(
        new String[]{"ATK", "Elektronik", "Peralatan", "Lainnya"}
    );

    public DemoBarangTable() {

        setTitle("Aplikasi Inventaris Barang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));
        panelAtas.add(buatPencarian(), BorderLayout.NORTH);
        panelAtas.add(buatForm(), BorderLayout.CENTER);

        add(panelAtas, BorderLayout.NORTH);

        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(24);

        aturRendererHarga();

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buatTombol(), BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                tampilkanPilihan();
            }
        });

        setSize(950, 620);
        setLocationRelativeTo(null);

        muatData();
    }

    // PANEL PENCARIAN
    private JPanel buatPencarian() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel.add(new JLabel("Cari Kode/Nama:"));
        panel.add(txtCari);

        JButton cariBtn = new JButton("Cari");
        JButton resetBtn = new JButton("Tampilkan Semua");

        cariBtn.addActionListener(e -> cariBarang());
        resetBtn.addActionListener(e -> {
            txtCari.setText("");
            muatData();
        });

        panel.add(cariBtn);
        panel.add(resetBtn);

        return panel;
    }

    // FORM INPUT
    private JPanel buatForm() {

        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 6));

        panel.setBorder(
            BorderFactory.createTitledBorder("Form Input Barang")
        );

        panel.add(new JLabel("Kode Barang"));
        panel.add(txtKode);

        panel.add(new JLabel("Nama Barang"));
        panel.add(txtNama);

        panel.add(new JLabel("Kategori"));
        panel.add(cmbKategori);

        panel.add(new JLabel("Jumlah"));
        panel.add(txtJumlah);

        panel.add(new JLabel("Harga (Rp)"));
        panel.add(txtHarga);

        return panel;
    }

    // TOMBOL CRUD
    private JPanel buatTombol() {

        JPanel panel = new JPanel(new FlowLayout());

        JButton tambahBtn = new JButton("Tambah");
        JButton ubahBtn = new JButton("Ubah");
        JButton hapusBtn = new JButton("Hapus");
        JButton bersihkanBtn = new JButton("Bersihkan");

        tambahBtn.addActionListener(e -> tambahBarang());
        ubahBtn.addActionListener(e -> ubahBarang());
        hapusBtn.addActionListener(e -> hapusBarang());
        bersihkanBtn.addActionListener(e -> bersihkanForm());

        panel.add(tambahBtn);
        panel.add(ubahBtn);
        panel.add(hapusBtn);
        panel.add(bersihkanBtn);

        return panel;
    }

    // FORMAT HARGA
    private void aturRendererHarga() {

        DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

                private final NumberFormat format =
                    NumberFormat.getCurrencyInstance(
                        new Locale("id", "ID")
                    );

                @Override
                protected void setValue(Object value) {

                    setText(
                        value instanceof BigDecimal
                        ? format.format(value)
                        : ""
                    );
                }
            };

        table.getColumnModel().getColumn(4)
            .setCellRenderer(renderer);

        table.getColumnModel().getColumn(5)
            .setCellRenderer(renderer);
    }

    // MEMBACA FORM
    private Barang bacaForm() {

        String teksKode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = (String) cmbKategori.getSelectedItem();

        if (teksKode.isEmpty()) {
            throw new IllegalArgumentException(
                "Kode barang wajib diisi."
            );
        }

        int kode;

        try {
            kode = Integer.parseInt(teksKode);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Kode barang harus berupa angka."
            );
        }

        if (nama.isEmpty()) {
            throw new IllegalArgumentException(
                "Nama barang wajib diisi."
            );
        }

        int jumlah;
        BigDecimal harga;

        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Jumlah harus berupa bilangan bulat."
            );
        }

        try {
            harga = new BigDecimal(
                txtHarga.getText().trim().replace(",", ".")
            );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Harga harus berupa angka yang valid."
            );
        }

        if (jumlah < 0) {
            throw new IllegalArgumentException(
                "Jumlah tidak boleh negatif."
            );
        }

        if (harga.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Harga tidak boleh negatif."
            );
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    // MEMUAT DATA DARI DATABASE
    private void muatData() {

        try {
            List<Barang> daftar = dao.semua();
            model.setData(daftar);

        } catch (SQLException e) {
            tampilkanError(
                "Gagal memuat data dari database.\n" + e.getMessage()
            );
        }
    }

    // MENAMBAHKAN BARANG
    private void tambahBarang() {

        try {
            Barang barang = bacaForm();

            dao.tambah(barang);

            muatData();

            JOptionPane.showMessageDialog(
                this,
                "Barang berhasil ditambahkan ke database."
            );

            bersihkanForm();

        } catch (IllegalArgumentException e) {

            tampilkanError(e.getMessage());

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                tampilkanError("Kode barang sudah terdaftar.");
            } else {
                tampilkanError(
                    "Gagal menambahkan barang.\n" + e.getMessage()
                );
            }
        }
    }

    // MENGUBAH BARANG
    private void ubahBarang() {

        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            tampilkanError(
                "Pilih baris yang akan diubah terlebih dahulu."
            );
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);

        try {
            int kodeLama = model.getAt(modelRow).getKode();

            Barang barang = bacaForm();

            dao.ubah(kodeLama, barang);

            muatData();

            JOptionPane.showMessageDialog(
                this,
                "Barang berhasil diubah."
            );

            bersihkanForm();

        } catch (IllegalArgumentException e) {

            tampilkanError(e.getMessage());

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                tampilkanError("Kode barang sudah digunakan.");
            } else {
                tampilkanError(
                    "Gagal mengubah barang.\n" + e.getMessage()
                );
            }
        }
    }

    // MENGHAPUS BARANG
    private void hapusBarang() {

        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            tampilkanError(
                "Pilih baris yang akan dihapus terlebih dahulu."
            );
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus barang ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);

        try {
            int kode = model.getAt(modelRow).getKode();

            dao.hapus(kode);

            muatData();

            JOptionPane.showMessageDialog(
                this,
                "Barang berhasil dihapus dari database."
            );

            bersihkanForm();

        } catch (SQLException e) {

            tampilkanError(
                "Gagal menghapus barang.\n" + e.getMessage()
            );
        }
    }

    // MENCARI BARANG
    private void cariBarang() {

        String kataKunci = txtCari.getText().trim();

        try {
            List<Barang> hasil = dao.cari(kataKunci);

            model.setData(hasil);

            if (hasil.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Data barang tidak ditemukan."
                );
            }

        } catch (SQLException e) {

            tampilkanError(
                "Gagal mencari data.\n" + e.getMessage()
            );
        }
    }

    // MENAMPILKAN DATA TERPILIH KE FORM
    private void tampilkanPilihan() {

        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);

        Barang b = model.getAt(modelRow);

        txtKode.setText(String.valueOf(b.getKode()));
        txtNama.setText(b.getNama());
        cmbKategori.setSelectedItem(b.getKategori());
        txtJumlah.setText(String.valueOf(b.getJumlah()));
        txtHarga.setText(b.getHarga().toPlainString());
    }

    // MEMBERSIHKAN FORM
    private void bersihkanForm() {

        table.clearSelection();

        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");

        txtKode.requestFocus();
    }

    // MENAMPILKAN PESAN ERROR
    private void tampilkanError(String pesan) {

        JOptionPane.showMessageDialog(
            this,
            pesan,
            "Terjadi Kesalahan",
            JOptionPane.WARNING_MESSAGE
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new DemoBarangTable().setVisible(true);
        });
    }
}
