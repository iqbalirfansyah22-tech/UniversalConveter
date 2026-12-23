package UniversalConveter;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CSVDatabase {

    private static final String FILE_NAME = "UniversalConveter/history.csv";

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    // Menyimpan seluruh riwayat ke CSV
    public static void save(ArrayList<ConversionRecord> records) {

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(FILE_NAME))) {

            writer.write(
                    "Waktu,Bilangan Asal,Basis Asal," +
                            "Nilai Desimal,Basis Tujuan,Hasil");

            writer.newLine();

            for (ConversionRecord record : records) {

                writer.write(
                        record.getTimestamp() + "," +
                                record.getOriginalNumber() + "," +
                                record.getSource().name() + "," +
                                record.getDecimalValue() + "," +
                                record.getDestination().name() + "," +
                                record.getResult());

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "[ERROR] Gagal menyimpan CSV: " + e.getMessage());
        }
    }

    // Membaca riwayat dari CSV
    public static ArrayList<ConversionRecord> load() {

        ArrayList<ConversionRecord> records = new ArrayList<>();

        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            return records;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            // Melewati judul kolom
            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    continue;
                }

                try {

                    ConversionRecord record = new ConversionRecord(
                            data[1],
                            data[5],
                            NumberSystem.valueOf(data[2]),
                            NumberSystem.valueOf(data[4]),
                            new BigInteger(data[3]),
                            LocalDateTime.parse(data[0], FORMAT));

                    records.add(record);

                } catch (IllegalArgumentException | java.time.DateTimeException e) {

                    System.out.println(
                            "[WARNING] Data CSV tidak valid.");
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "[ERROR] Gagal membaca CSV: " + e.getMessage());
        }

        return records;
    }
}