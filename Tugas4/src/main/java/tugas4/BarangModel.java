
package tugas4;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangModel extends AbstractTableModel {

    private final String[] namaKolom = {
        "Kode",
        "Nama",
        "Kategori",
        "Jumlah",
        "Harga",
        "Nilai Persediaan"
    };

    private final List<Barang> daftarBarang = new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftarBarang.size();
    }

    @Override
    public int getColumnCount() {
        return namaKolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return namaKolom[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0, 3 -> Integer.class;
            case 1, 2 -> String.class;
            case 4, 5 -> BigDecimal.class;
            default -> Object.class;
        };
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang barang = daftarBarang.get(rowIndex);

        return switch (columnIndex) {
            case 0 -> barang.getKode();
            case 1 -> barang.getNama();
            case 2 -> barang.getKategori();
            case 3 -> barang.getJumlah();
            case 4 -> barang.getHarga();
            case 5 -> barang.getNilaiPersediaan();
            default -> null;
        };
    }

    public Barang getAt(int rowIndex) {
        return daftarBarang.get(rowIndex);
    }

    public void setData(List<Barang> data) {
        daftarBarang.clear();
        daftarBarang.addAll(data);
        fireTableDataChanged();
    }

    public boolean kodeSudahAda(int kode, int kecualiModelRow) {
        for (int i = 0; i < daftarBarang.size(); i++) {
            if (i != kecualiModelRow
                    && daftarBarang.get(i).getKode() == kode) {
                return true;
            }
        }
        return false;
    }
}
