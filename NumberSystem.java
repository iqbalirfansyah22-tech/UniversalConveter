package UniversalConveter;

public enum NumberSystem {

    BINARY(2, "Biner"),
    OCTAL(8, "Oktal"),
    DECIMAL(10, "Desimal"),
    HEXADECIMAL(16, "Heksadesimal");

    private final int radix;
    private final String description;

    // Constructor
    NumberSystem(int radix, String description) {
        this.radix = radix;
        this.description = description;
    }

    // Getter basis
    public int getRadix() {
        return radix;
    }

    // Getter nama sistem bilangan
    public String getDescription() {
        return description;
    }

    // Menampilkan nama dan basis
    public String getInformation() {
        return description + " (Basis " + radix + ")";
    }

    // Mengambil sistem bilangan berdasarkan pilihan
    public static NumberSystem fromChoice(int choice) {
        switch (choice) {
            case 1:
                return DECIMAL;
            case 2:
                return BINARY;
            case 3:
                return OCTAL;
            case 4:
                return HEXADECIMAL;
            default:
                return null;
        }
    }
}
