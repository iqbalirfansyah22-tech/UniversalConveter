package UniversalConveter;

import java.util.ArrayList;

public class ConversionHistory {

    private final ArrayList<ConversionRecord> records;

    // Constructor
    public ConversionHistory() {

        // Membaca riwayat dari database CSV
        records = CSVDatabase.load();
    }

    // Menambahkan riwayat
    public void addRecord(ConversionRecord record) {

        records.add(record);

        // Menyimpan ke CSV
        CSVDatabase.save(records);
    }

    // Mengambil jumlah riwayat
    public int getTotalRecords() {

        return records.size();
    }

    // Mengecek apakah riwayat kosong
    public boolean isEmpty() {

        return records.isEmpty();
    }

    // Menampilkan seluruh riwayat
    public void showHistory() {

        if (isEmpty()) {

            System.out.println(
                    "\nBelum ada riwayat konversi.");

            return;
        }

        System.out.println(
                "\n========== RIWAYAT KONVERSI ==========");

        for (int i = 0; i < records.size(); i++) {

            System.out.println(
                    "\nKonversi ke-" + (i + 1));

            System.out.println(records.get(i));

            System.out.println(
                    "--------------------------------------");
        }
    }

    // Menghapus seluruh riwayat
    public void clearHistory() {

        records.clear();

        // Memperbarui database CSV
        CSVDatabase.save(records);
    }
}