package Pertemuan3.Tugas3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangModel extends AbstractTableModel {
    private final String[] headers = {
        "Kode", "Nama", "Kategori", "Jumlah", "Harga", "Nilai Persediaan"
    };
    private final List<Barang> items = new ArrayList<>();

    Barang getAt(int modelRow) {
        return items.get(modelRow);
    }

    void tambah(Barang barang) {
        items.add(barang);
        int row = items.size() - 1;
        fireTableRowsInserted(row, row);
    }

    void ubah(int modelRow, Barang barang) {
        items.set(modelRow, barang);
        fireTableRowsUpdated(modelRow, modelRow);
    }

    void hapus(int modelRow) {
        items.remove(modelRow);
        fireTableRowsDeleted(modelRow, modelRow);
    }

    boolean kodeSudahAda(String kode, int kecualiModelRow) {
        for (int i = 0; i < items.size(); i++) {
            if (i != kecualiModelRow &&
                items.get(i).getKode().equalsIgnoreCase(kode.trim())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getRowCount() {
        return items.size();
    }

    @Override
    public int getColumnCount() {
        return headers.length;
    }

    @Override
    public String getColumnName(int col) {
        return headers[col];
    }

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

    @Override
    public Class<?> getColumnClass(int col) {
        return switch (col) {
            case 0, 1, 2 -> String.class;
            case 3 -> Integer.class;
            case 4, 5 -> BigDecimal.class;
            default -> Object.class;
        };
    }

    @Override
    public Object getValueAt(int row, int col) {
        Barang b = items.get(row);

        return switch (col) {
            case 0 -> b.getKode();
            case 1 -> b.getNama();
            case 2 -> b.getKategori();
            case 3 -> b.getJumlah();
            case 4 -> b.getHarga();
            case 5 -> b.getNilaiPersediaan();
            default -> null;
        };
    }
}
