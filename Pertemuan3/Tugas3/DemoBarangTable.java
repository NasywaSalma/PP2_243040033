package Pertemuan3.Tugas3;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;

public class DemoBarangTable extends JFrame {
    private final BarangModel model = new BarangModel();
    private final JTable table = new JTable(model);
    private final JTextField txtKode = new JTextField();
    private final JTextField txtNama = new JTextField();
    private final JComboBox<String> cmbKategori = new JComboBox<>(
        new String[]{"ATK", "Elektronik", "Peralatan", "Lainnya"}
    );
    private final JTextField txtJumlah = new JTextField();
    private final JTextField txtHarga = new JTextField();

    public DemoBarangTable() {
        setTitle("Aplikasi Inventaris Barang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        add(buatForm(), BorderLayout.NORTH);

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

        isiDataAwal();
        setSize(950, 570);
        setLocationRelativeTo(null);
    }

    private JPanel buatForm() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Form Input Barang"));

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

    private void aturRendererHarga() {
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            private final NumberFormat format =
                NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

            @Override
            protected void setValue(Object value) {
                setText(value instanceof BigDecimal ? format.format(value) : "");
            }
        };
        table.getColumnModel().getColumn(4).setCellRenderer(renderer);
        table.getColumnModel().getColumn(5).setCellRenderer(renderer);
    }

    private Barang bacaForm() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = (String) cmbKategori.getSelectedItem();

        if (kode.isEmpty()) {
            throw new IllegalArgumentException("Kode barang wajib diisi.");
        }
        if (nama.isEmpty()) {
            throw new IllegalArgumentException("Nama barang wajib diisi.");
        }

        int jumlah;
        BigDecimal harga;

        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Jumlah harus berupa bilangan bulat.");
        }

        try {
            harga = new BigDecimal(txtHarga.getText().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Harga harus berupa angka yang valid.");
        }

        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah tidak boleh negatif.");
        }
        if (harga.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Harga tidak boleh negatif.");
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    private void tambahBarang() {
        try {
            Barang barang = bacaForm();

            if (model.kodeSudahAda(barang.getKode(), -1)) {
                throw new IllegalArgumentException("Kode barang sudah terdaftar.");
            }

            model.tambah(barang);
            JOptionPane.showMessageDialog(this, "Barang berhasil ditambahkan.");
            bersihkanForm();
        } catch (IllegalArgumentException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void ubahBarang() {
        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            tampilkanError("Pilih baris yang akan diubah terlebih dahulu.");
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);

        try {
            Barang barang = bacaForm();

            if (model.kodeSudahAda(barang.getKode(), modelRow)) {
                throw new IllegalArgumentException("Kode barang sudah digunakan barang lain.");
            }

            model.ubah(modelRow, barang);
            JOptionPane.showMessageDialog(this, "Barang berhasil diubah.");
            bersihkanForm();
        } catch (IllegalArgumentException e) {
            tampilkanError(e.getMessage());
        }
    }

    private void hapusBarang() {
        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            tampilkanError("Pilih baris yang akan dihapus terlebih dahulu.");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin menghapus barang ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            int modelRow = table.convertRowIndexToModel(viewRow);
            model.hapus(modelRow);
            JOptionPane.showMessageDialog(this, "Barang berhasil dihapus dari tabel.");
            bersihkanForm();
        }
    }

    private void tampilkanPilihan() {
        int viewRow = table.getSelectedRow();

        if (viewRow < 0) {
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);
        Barang b = model.getAt(modelRow);

        txtKode.setText(b.getKode());
        txtNama.setText(b.getNama());
        cmbKategori.setSelectedItem(b.getKategori());
        txtJumlah.setText(String.valueOf(b.getJumlah()));
        txtHarga.setText(b.getHarga().toPlainString());
    }

    private void bersihkanForm() {
        table.clearSelection();
        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");
        txtKode.requestFocus();
    }

    private void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(
            this, pesan, "Validasi", JOptionPane.WARNING_MESSAGE
        );
    }

    private void isiDataAwal() {
        model.tambah(new Barang("BRG001", "Buku Tulis", "ATK", 20, new BigDecimal("5000")));
        model.tambah(new Barang("BRG002", "Pulpen", "ATK", 35, new BigDecimal("3000")));
        model.tambah(new Barang("BRG003", "Pensil", "ATK", 40, new BigDecimal("2500")));
        model.tambah(new Barang("BRG004", "Penghapus", "ATK", 25, new BigDecimal("2000")));
        model.tambah(new Barang("BRG005", "Laptop", "Elektronik", 5, new BigDecimal("7500000")));
        model.tambah(new Barang("BRG006", "Mouse", "Elektronik", 12, new BigDecimal("85000")));
        model.tambah(new Barang("BRG007", "Keyboard", "Elektronik", 8, new BigDecimal("150000")));
        model.tambah(new Barang("BRG008", "Kursi", "Peralatan", 10, new BigDecimal("350000")));
        model.tambah(new Barang("BRG009", "Meja", "Peralatan", 6, new BigDecimal("800000")));
        model.tambah(new Barang("BRG010", "Proyektor", "Elektronik", 3, new BigDecimal("4200000")));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DemoBarangTable().setVisible(true);
        });
    }
}
