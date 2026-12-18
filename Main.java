package UniversalConveter;

import java.util.Scanner;
import java.math.BigInteger;

public class Main {

        private static Scanner input;
        private static Menu menu;
        private static Converter converter = new Converter();
        private static ConversionHistory history;

        // Method untuk mengatur seluruh aplikasi
        public static void main(String[] args) {

                input = new Scanner(System.in);

                menu = new Menu(input);
                converter = new Converter();
                history = new ConversionHistory();

                boolean running = true;

                System.out.println("\n");
                System.out.println("========================================");
                System.out.println("   SELAMAT DATANG DI APLIKASI");
                System.out.println("   UNIVERSAL NUMBER CONVERTER");
                System.out.println("========================================");

                // Perulangan menu utama
                while (running) {

                        menu.showMainMenu();

                        int choice = menu.readInteger("Pilih menu: ");

                        switch (choice) {

                                case 1:
                                        startConversion();
                                        break;

                                case 2:
                                        history.showHistory();
                                        break;

                                case 3:
                                        showStatistics();
                                        break;

                                case 4:
                                        clearHistory();
                                        break;

                                case 0:
                                        running = false;
                                        System.out.println(
                                                        "\nTerima kasih telah menggunakan aplikasi!");
                                        break;

                                default:
                                        System.out.println(
                                                        "\nPilihan menu tidak tersedia!");
                        }
                }

                input.close();
        }

        // =====================================
        // METHOD PROSES KONVERSI
        // =====================================

        public static void startConversion() {

                System.out.println("\n========== PROSES KONVERSI ==========");

                // 1. Memilih basis asal
                NumberSystem source = menu.chooseNumberSystem("PILIH BASIS ASAL");

                // 2. Memasukkan bilangan
                String number;

                while (true) {

                        number = menu.readNumber(
                                        "Masukkan bilangan: ");

                        // 3. Validasi bilangan
                        if (Validator.isValid(number, source)) {
                                break;
                        }

                        System.out.println(
                                        "\n[ERROR] Bilangan tidak sesuai dengan basis " +
                                                        source.getRadix());

                        System.out.println(
                                        "Silakan masukkan bilangan kembali!");
                }

                // 4. Konversi ke desimal
                BigInteger decimalValue = converter.getDecimalValue(number, source);

                // 5. Memilih basis tujuan
                NumberSystem destination = menu.chooseNumberSystem("PILIH BASIS TUJUAN");

                // 6. Konversi ke basis tujuan
                String result = converter.convert(
                                number,
                                source,
                                destination);

                // 7. Menampilkan hasil
                displayResult(
                                number,
                                source,
                                destination,
                                decimalValue,
                                result);

                // 8. Menyimpan riwayat
                ConversionRecord record = new ConversionRecord(
                                number,
                                result,
                                source,
                                destination,
                                decimalValue);

                history.addRecord(record);

                System.out.println(
                                "\n[INFO] Riwayat konversi berhasil disimpan!");
        }

        // =====================================
        // METHOD MENAMPILKAN HASIL
        // =====================================

        public static void displayResult(
                        String number,
                        NumberSystem source,
                        NumberSystem destination,
                        BigInteger decimalValue,
                        String result) {

                System.out.println("\n");
                System.out.println("========================================");
                System.out.println("          HASIL KONVERSI");
                System.out.println("========================================");

                System.out.println(
                                "Bilangan Asal    : " + number);

                System.out.println(
                                "Basis Asal       : " + source.getInformation());

                System.out.println("----------------------------------------");

                System.out.println(
                                "Nilai Desimal    : " + decimalValue);

                System.out.println("----------------------------------------");

                System.out.println(
                                "Basis Tujuan     : " + destination.getInformation());

                System.out.println(
                                "Hasil Konversi   : " + result);

                System.out.println("========================================");
        }

        // =====================================
        // METHOD STATISTIK
        // =====================================

        public static void showStatistics() {

                System.out.println("\n========== STATISTIK APLIKASI ==========");

                System.out.println(
                                "Total konversi berhasil : " +
                                                history.getTotalRecords());

                if (history.isEmpty()) {
                        System.out.println(
                                        "Belum terdapat aktivitas konversi.");
                } else {
                        System.out.println(
                                        "Status aplikasi : Sudah melakukan konversi.");
                }

                System.out.println("========================================");
        }

        // =====================================
        // METHOD MENGHAPUS RIWAYAT
        // =====================================

        public static void clearHistory() {

                if (history.isEmpty()) {

                        System.out.println(
                                        "\nRiwayat masih kosong!");

                        return;
                }

                boolean confirmation = menu.confirm(
                                "Apakah Anda yakin ingin menghapus seluruh riwayat?");

                if (confirmation) {

                        history.clearHistory();

                        System.out.println(
                                        "\nRiwayat berhasil dihapus!");

                } else {

                        System.out.println(
                                        "\nPenghapusan riwayat dibatalkan.");
                }
        }

}
