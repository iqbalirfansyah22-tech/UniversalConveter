package UniversalConveter;


import java.util.Scanner;

public class Menu {

    private final Scanner input;

    public Menu(Scanner input) {
        this.input = input;
    }

    // Menu utama
    public void showMainMenu() {

        System.out.println("\n");
        System.out.println("========================================");
        System.out.println("       UNIVERSAL NUMBER CONVERTER");
        System.out.println("========================================");
        System.out.println("1. Mulai Konversi Bilangan");
        System.out.println("2. Lihat Riwayat Konversi");
        System.out.println("3. Statistik Konversi");
        System.out.println("4. Hapus Riwayat");
        System.out.println("0. Keluar");
        System.out.println("========================================");
    }

    // Menu pemilihan sistem bilangan
    public NumberSystem chooseNumberSystem(String message) {

        while (true) {

            System.out.println("\n" + message);
            System.out.println("1. Desimal      (Basis 10)");
            System.out.println("2. Biner        (Basis 2)");
            System.out.println("3. Oktal        (Basis 8)");
            System.out.println("4. Heksadesimal (Basis 16)");

            int choice = readInteger("Pilihan: ");

            NumberSystem system =
                NumberSystem.fromChoice(choice);

            if (system != null) {
                return system;
            }

            System.out.println("Pilihan tidak valid!");
        }
    }

    // Membaca input angka bulat
    public int readInteger(String message) {

        while (true) {

            System.out.print(message);

            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {
                System.out.println(
                    "Masukkan angka yang benar!"
                );
            }
        }
    }

    // Membaca input bilangan
    public String readNumber(String message) {

        System.out.print(message);

        return input.nextLine().trim();
    }

    // Membaca pilihan ya atau tidak
    public boolean confirm(String message) {

        while (true) {

            System.out.print(message + " (Y/N): ");

            String answer =
                input.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println(
                "Masukkan Y untuk Ya atau N untuk Tidak!"
            );
        }
    }

}

